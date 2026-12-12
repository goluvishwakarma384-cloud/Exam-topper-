package com.example.data.repository

import android.content.Context
import android.util.Log
import com.example.BuildConfig
import com.example.data.model.DifficultyLevel
import com.example.data.model.QuestionItem
import com.example.data.model.VerificationStatus
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.coroutines.withContext
import org.json.JSONArray
import org.json.JSONObject
import java.io.File
import java.net.HttpURLConnection
import java.net.URI
import java.net.URL
import java.net.URLEncoder
import java.util.UUID

private const val TAG = "SupabaseMcqRepo"
private const val LOCAL_CACHE_FILENAME = "mcqs_local_cache.json"
private const val HTTP_TIMEOUT_MS = 12_000

/**
 * Row model matching the Supabase `mcqs` table schema:
 * id, subject, topic, difficulty, question, options (JSON array), correct_answer, explanation, created_at
 */
data class CachedMcqRecord(
    val id: String,
    val subject: String,
    val topic: String,
    val difficulty: String,
    val question: String,
    val options: List<String>,
    val correctAnswer: String,
    val explanation: String,
    val createdAt: String,
    val questionHi: String = "",
    val optionsHi: List<String> = emptyList(),
    val explanationHi: String = ""
) {
    fun toQuestionItem(): QuestionItem {
        val safeOpts = options.take(4).let { list ->
            if (list.size == 4) list else list + List(4 - list.size) { "Option ${'A' + list.size + it}" }
        }
        val safeOptsHi = if (optionsHi.size == 4) optionsHi else safeOpts
        val resolvedIndex = resolveCorrectIndex(safeOpts, correctAnswer)
        val subjectId = SupabaseMcqRepository.toSubjectId(subject)
        return QuestionItem(
            id = id,
            subjectId = subjectId,
            chapterId = topic,
            examCode = "DB_CACHED",
            examYear = 2026,
            verificationStatus = VerificationStatus.PRACTICE_BANK,
            sourceLabel = if (topic.isNotBlank()) "Cached MCQ Bank • $topic" else "Cached MCQ Bank",
            difficulty = DifficultyLevel.fromCode(difficulty),
            questionEn = question,
            questionHi = questionHi.ifBlank { question },
            optionsEn = safeOpts,
            optionsHi = safeOptsHi,
            correctIndex = resolvedIndex,
            explanationEn = explanation,
            explanationHi = explanationHi.ifBlank { explanation },
            isFromCloud = true
        )
    }

    companion object {
        fun resolveCorrectIndex(options: List<String>, correctAnswer: String): Int {
            val trimmed = correctAnswer.trim()
            val exact = options.indexOfFirst { it.equals(trimmed, ignoreCase = true) }
            if (exact in 0..3) return exact
            trimmed.toIntOrNull()?.let { idx -> if (idx in 0..3) return idx }
            return when (trimmed.uppercase()) {
                "A" -> 0
                "B" -> 1
                "C" -> 2
                "D" -> 3
                else -> 0
            }
        }
    }
}

data class McqFetchOutcome(
    val questions: List<QuestionItem>,
    val source: String, // "Supabase DB", "Local Cache", or "Supabase + Local"
    val fromRemoteSupabase: Boolean
)

class SupabaseMcqRepository(
    private val cacheFile: File,
    private val supabaseUrl: String = BuildConfig.SUPABASE_URL,
    private val supabaseAnonKey: String = BuildConfig.SUPABASE_ANON_KEY
) {
    constructor(context: Context) : this(
        cacheFile = File(context.applicationContext.filesDir, LOCAL_CACHE_FILENAME)
    )

    private val localMutex = Mutex()
    private val _cachedQuestions = MutableStateFlow<List<QuestionItem>>(emptyList())
    val cachedQuestions: StateFlow<List<QuestionItem>> = _cachedQuestions.asStateFlow()

    val isSupabaseConfigured: Boolean
        get() = isSafeRemoteSupabaseUrl(supabaseUrl) &&
            supabaseAnonKey.isNotBlank() &&
            !supabaseAnonKey.contains("DEFAULT_VALUE", ignoreCase = true) &&
            supabaseAnonKey.length >= 16

    init {
        // Load persisted local fallback cache immediately (non-crashing even if missing/empty)
        val initial = readLocalRecordsSync()
        _cachedQuestions.value = initial.map { it.toQuestionItem() }
    }

    /**
     * Fetches saved MCQs matching [subjectIdOrName] and optional [topic] from Supabase `mcqs` table first,
     * falling back gracefully to on-device local JSON cache if Supabase keys are not configured or offline.
     */
    suspend fun fetchMcqs(
        subjectIdOrName: String,
        topic: String? = null,
        limit: Int = 50
    ): McqFetchOutcome = withContext(Dispatchers.IO) {
        val canonicalSubject = toCanonicalSubjectName(subjectIdOrName)
        val normalizedTopic = topic?.trim().orEmpty()

        if (isSupabaseConfigured) {
            val remote = runCatching {
                fetchFromSupabaseRest(canonicalSubject, normalizedTopic, limit)
            }.onFailure { err ->
                Log.w(TAG, "Supabase fetch unavailable; falling back to local cache: ${err.message}")
            }.getOrNull()

            if (remote != null) {
                if (remote.isNotEmpty()) {
                    mergeIntoLocalCache(remote)
                }
                val localMatches = filterRecords(readLocalRecords(), canonicalSubject, normalizedTopic)
                val merged = (remote + localMatches)
                    .distinctBy { it.question.trim().lowercase() }
                    .map { it.toQuestionItem() }
                return@withContext McqFetchOutcome(
                    questions = merged,
                    source = "Supabase DB",
                    fromRemoteSupabase = true
                )
            }
        }

        val localMatches = filterRecords(readLocalRecords(), canonicalSubject, normalizedTopic)
            .map { it.toQuestionItem() }
        McqFetchOutcome(
            questions = localMatches,
            source = if (isSupabaseConfigured) "Local Cache (Offline Fallback)" else "Local Cache",
            fromRemoteSupabase = false
        )
    }

    /**
     * Persists a newly generated batch of MCQs into both Supabase `mcqs` table (when configured)
     * and the on-device local JSON fallback cache so future sessions load them with 0 Gemini calls.
     */
    suspend fun saveMcqs(
        subjectIdOrName: String,
        topic: String,
        items: List<QuestionItem>
    ): Result<Int> = withContext(Dispatchers.IO) {
        if (items.isEmpty()) return@withContext Result.success(0)
        val canonicalSubject = toCanonicalSubjectName(subjectIdOrName)
        val cleanTopic = topic.trim().ifBlank { canonicalSubject }
        val nowIso = java.text.SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'Z'", java.util.Locale.US)
            .apply { timeZone = java.util.TimeZone.getTimeZone("UTC") }
            .format(java.util.Date())

        val records = items.map { item ->
            val opts = item.optionsEn.take(4)
            val correctAns = opts.getOrElse(item.correctIndex) { opts.firstOrNull().orEmpty() }
            CachedMcqRecord(
                id = UUID.randomUUID().toString(),
                subject = canonicalSubject,
                topic = cleanTopic,
                difficulty = item.difficulty.code,
                question = item.questionEn.trim(),
                options = opts,
                correctAnswer = correctAns,
                explanation = item.explanationEn.trim(),
                createdAt = nowIso,
                questionHi = item.questionHi.trim(),
                optionsHi = item.optionsHi.take(4),
                explanationHi = item.explanationHi.trim()
            )
        }

        // Always persist locally so fallback works immediately
        mergeIntoLocalCache(records)

        if (isSupabaseConfigured) {
            val remoteResult = runCatching {
                insertIntoSupabaseRest(records)
            }.onFailure { err ->
                Log.w(TAG, "Supabase insert failed (saved locally instead): ${err.message}")
            }
            if (remoteResult.isFailure) {
                return@withContext Result.success(records.size)
            }
        }
        Result.success(records.size)
    }

    suspend fun getCachedCountsBySubject(): Map<String, Int> = withContext(Dispatchers.IO) {
        val local = readLocalRecords()
        local.groupingBy { toSubjectId(it.subject) }.eachCount()
    }

    private fun fetchFromSupabaseRest(
        canonicalSubject: String,
        topic: String,
        limit: Int
    ): List<CachedMcqRecord> {
        val baseUrl = supabaseUrl.trim().trimEnd('/')
        val encodedSubject = URLEncoder.encode(canonicalSubject, "UTF-8")
        val query = StringBuilder("$baseUrl/rest/v1/mcqs?select=id,subject,topic,difficulty,question,options,correct_answer,explanation,created_at")
        if (canonicalSubject != "All") {
            query.append("&subject=eq.").append(encodedSubject)
        }
        if (topic.isNotBlank() && !topic.equals(canonicalSubject, ignoreCase = true)) {
            val encodedTopic = URLEncoder.encode("*$topic*", "UTF-8")
            query.append("&topic=ilike.").append(encodedTopic)
        }
        query.append("&order=created_at.desc&limit=").append(limit.coerceIn(1, 200))

        val conn = (URL(query.toString()).openConnection() as HttpURLConnection).apply {
            requestMethod = "GET"
            connectTimeout = HTTP_TIMEOUT_MS
            readTimeout = HTTP_TIMEOUT_MS
            setRequestProperty("apikey", supabaseAnonKey.trim())
            setRequestProperty("Authorization", "Bearer ${supabaseAnonKey.trim()}")
            setRequestProperty("Accept", "application/json")
        }
        return try {
            val code = conn.responseCode
            if (code !in 200..299) {
                throw IllegalStateException("Supabase GET returned HTTP $code")
            }
            val body = conn.inputStream.bufferedReader().use { it.readText() }
            parseJsonArray(body)
        } finally {
            conn.disconnect()
        }
    }

    private fun insertIntoSupabaseRest(records: List<CachedMcqRecord>) {
        val baseUrl = supabaseUrl.trim().trimEnd('/')
        val endpoint = "$baseUrl/rest/v1/mcqs"
        val payload = JSONArray()
        records.forEach { rec ->
            payload.put(
                JSONObject().apply {
                    put("id", rec.id)
                    put("subject", rec.subject)
                    put("topic", rec.topic)
                    put("difficulty", rec.difficulty)
                    put("question", rec.question)
                    put("options", JSONArray(rec.options))
                    put("correct_answer", rec.correctAnswer)
                    put("explanation", rec.explanation)
                    put("created_at", rec.createdAt)
                }
            )
        }

        val conn = (URL(endpoint).openConnection() as HttpURLConnection).apply {
            requestMethod = "POST"
            doOutput = true
            connectTimeout = HTTP_TIMEOUT_MS
            readTimeout = HTTP_TIMEOUT_MS
            setRequestProperty("apikey", supabaseAnonKey.trim())
            setRequestProperty("Authorization", "Bearer ${supabaseAnonKey.trim()}")
            setRequestProperty("Content-Type", "application/json")
            setRequestProperty("Prefer", "return=minimal")
        }
        try {
            conn.outputStream.bufferedWriter().use { it.write(payload.toString()) }
            val code = conn.responseCode
            if (code !in 200..299) {
                throw IllegalStateException("Supabase POST returned HTTP $code")
            }
        } finally {
            conn.disconnect()
        }
    }

    private suspend fun mergeIntoLocalCache(newRecords: List<CachedMcqRecord>) {
        localMutex.withLock {
            val existing = readLocalRecordsSync()
            val byKey = LinkedHashMap<String, CachedMcqRecord>()
            existing.forEach { byKey[it.question.trim().lowercase()] = it }
            newRecords.forEach { byKey[it.question.trim().lowercase()] = it }
            val merged = byKey.values.toList()
            writeLocalRecordsSync(merged)
            _cachedQuestions.value = merged.map { it.toQuestionItem() }
        }
    }

    private suspend fun readLocalRecords(): List<CachedMcqRecord> = localMutex.withLock {
        readLocalRecordsSync()
    }

    private fun readLocalRecordsSync(): List<CachedMcqRecord> {
        if (!cacheFile.exists()) return emptyList()
        return runCatching {
            parseJsonArray(cacheFile.readText())
        }.getOrElse { emptyList() }
    }

    private fun writeLocalRecordsSync(records: List<CachedMcqRecord>) {
        runCatching {
            val arr = JSONArray()
            records.forEach { rec ->
                arr.put(
                    JSONObject().apply {
                        put("id", rec.id)
                        put("subject", rec.subject)
                        put("topic", rec.topic)
                        put("difficulty", rec.difficulty)
                        put("question", rec.question)
                        put("options", JSONArray(rec.options))
                        put("correct_answer", rec.correctAnswer)
                        put("explanation", rec.explanation)
                        put("created_at", rec.createdAt)
                        if (rec.questionHi.isNotBlank()) put("question_hi", rec.questionHi)
                        if (rec.optionsHi.isNotEmpty()) put("options_hi", JSONArray(rec.optionsHi))
                        if (rec.explanationHi.isNotBlank()) put("explanation_hi", rec.explanationHi)
                    }
                )
            }
            cacheFile.parentFile?.mkdirs()
            cacheFile.writeText(arr.toString())
        }.onFailure { err ->
            Log.w(TAG, "Failed writing local MCQ cache: ${err.message}")
        }
    }

    private fun parseJsonArray(raw: String): List<CachedMcqRecord> {
        if (raw.isBlank()) return emptyList()
        val arr = JSONArray(raw)
        val out = mutableListOf<CachedMcqRecord>()
        for (i in 0 until arr.length()) {
            val obj = arr.optJSONObject(i) ?: continue
            val optsArr = obj.optJSONArray("options") ?: continue
            val opts = (0 until optsArr.length()).map { optsArr.optString(it).trim() }.filter { it.isNotBlank() }
            if (opts.size < 4) continue
            val optsHiArr = obj.optJSONArray("options_hi")
            val optsHi = if (optsHiArr != null) {
                (0 until optsHiArr.length()).map { optsHiArr.optString(it).trim() }
            } else emptyList()
            val question = obj.optString("question").trim()
            if (question.isBlank()) continue
            out.add(
                CachedMcqRecord(
                    id = obj.optString("id").ifBlank { UUID.randomUUID().toString() },
                    subject = obj.optString("subject").ifBlank { "General" },
                    topic = obj.optString("topic").trim(),
                    difficulty = obj.optString("difficulty").ifBlank { "moderate" },
                    question = question,
                    options = opts.take(4),
                    correctAnswer = obj.optString("correct_answer").trim(),
                    explanation = obj.optString("explanation").trim(),
                    createdAt = obj.optString("created_at"),
                    questionHi = obj.optString("question_hi").trim(),
                    optionsHi = optsHi.take(4),
                    explanationHi = obj.optString("explanation_hi").trim()
                )
            )
        }
        return out
    }

    private fun filterRecords(
        records: List<CachedMcqRecord>,
        canonicalSubject: String,
        topic: String
    ): List<CachedMcqRecord> {
        return records.filter { rec ->
            val subjMatch = canonicalSubject == "All" ||
                rec.subject.equals(canonicalSubject, ignoreCase = true) ||
                toSubjectId(rec.subject) == toSubjectId(canonicalSubject)
            val topicMatch = topic.isBlank() ||
                topic.equals(canonicalSubject, ignoreCase = true) ||
                rec.topic.contains(topic, ignoreCase = true) ||
                topic.contains(rec.topic, ignoreCase = true)
            subjMatch && topicMatch
        }
    }

    companion object {
        const val MIN_DB_MCQS_BEFORE_AI = 10
        const val AI_BATCH_SIZE = 15

        fun isSafeRemoteSupabaseUrl(url: String): Boolean {
            val trimmed = url.trim()
            if (trimmed.isBlank() || trimmed.contains("DEFAULT_VALUE", ignoreCase = true)) return false
            val uri = runCatching { URI(trimmed) }.getOrNull() ?: return false
            if (!uri.scheme.equals("https", ignoreCase = true)) return false
            val host = uri.host?.lowercase().orEmpty()
            if (host.isBlank()) return false
            val blocked = host == "localhost" ||
                host == "127.0.0.1" ||
                host == "::1" ||
                host.startsWith("10.") ||
                host.startsWith("192.168.") ||
                host.startsWith("169.254.") ||
                host.endsWith(".local")
            return !blocked
        }

        fun toCanonicalSubjectName(subjectIdOrName: String): String = when (subjectIdOrName.trim().lowercase()) {
            "", "all" -> "All"
            "hematology" -> "Hematology"
            "medical_microbiology", "microbiology" -> "Microbiology"
            "clinical_biochemistry", "biochemistry" -> "Clinical Biochemistry"
            "histopathology_cytology", "histopathology" -> "Histopathology"
            "blood_banking", "blood banking" -> "Blood Banking"
            "immunology_serology", "immunology" -> "Immunology"
            "clinical_pathology" -> "Clinical Pathology"
            "parasitology" -> "Parasitology"
            "instrumentation_qc" -> "Instrumentation & QC"
            "bmw_safety" -> "Biomedical Waste & Safety"
            "anatomy_physiology" -> "Anatomy & Physiology"
            "general" -> "General"
            else -> subjectIdOrName.trim()
        }

        fun toSubjectId(subjectName: String): String = when (subjectName.trim().lowercase()) {
            "hematology" -> "hematology"
            "microbiology", "medical microbiology", "medical_microbiology" -> "medical_microbiology"
            "clinical biochemistry", "biochemistry", "clinical_biochemistry" -> "clinical_biochemistry"
            "histopathology", "histopathology & cytology", "histopathology_cytology" -> "histopathology_cytology"
            "blood banking", "blood banking & transfusion", "blood_banking" -> "blood_banking"
            "immunology", "immunology & serology", "immunology_serology" -> "immunology_serology"
            "clinical pathology", "clinical_pathology" -> "clinical_pathology"
            "parasitology" -> "parasitology"
            "instrumentation & qc", "instrumentation_qc" -> "instrumentation_qc"
            "biomedical waste & safety", "bmw_safety" -> "bmw_safety"
            "anatomy & physiology", "anatomy_physiology" -> "anatomy_physiology"
            else -> subjectName.trim().lowercase().replace(Regex("[^a-z0-9]+"), "_").trim('_').ifBlank { "hematology" }
        }
    }
}
