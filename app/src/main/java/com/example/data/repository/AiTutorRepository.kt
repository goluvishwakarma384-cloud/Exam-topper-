package com.example.data.repository

import android.util.Log
import com.example.data.model.DifficultyLevel
import com.example.data.model.LanguageMode
import com.example.data.model.QuestionItem
import com.example.data.model.VerificationStatus
import com.google.firebase.Firebase
import com.google.firebase.ai.GenerativeModel
import com.google.firebase.ai.ai
import com.google.firebase.ai.type.Content
import com.google.firebase.ai.type.Schema
import com.google.firebase.ai.type.ThinkingLevel
import com.google.firebase.ai.type.content
import com.google.firebase.ai.type.generationConfig
import com.google.firebase.ai.type.thinkingConfig
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.TimeoutCancellationException
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.withTimeout
import org.json.JSONObject

private const val TAG = "AiTutorRepo"
private const val DOUBT_TIMEOUT_MS = 30_000L
private const val BATCH_MCQ_TIMEOUT_MS = 45_000L

/**
 * Cost- and speed-optimized Gemini repository using `gemini-3.5-flash-lite` exclusively
 * via Firebase AI Logic (App Check attested — no client Gemini API key required).
 */
class AiTutorRepository {

    companion object {
        const val LIGHTWEIGHT_MODEL_NAME = "gemini-3.5-flash-lite"
        const val DEFAULT_MCQ_BATCH_SIZE = 15
        const val MAX_DOUBT_WORDS = 120
    }

    // Concise, exam-focused system instruction (<120 words per doubt reply) to minimize tokens
    private val doubtSystemInstruction = content {
        text(
            """
            You are EXAMprep MLT Doubt Tutor for Indian Lab Technician exams (MP Group 5, AIIMS CRE, RRB, ESIC, NHM).
            RULES:
            - Keep EVERY answer STRICTLY under 120 words.
            - Be exam-focused: give direct concept, key normal value/reagent, and 1 high-yield pearl in crisp bullets.
            - Match requested language (English, Hindi, or short Bilingual).
            - Never invent fake PYQ years or filler intros.
            """.trimIndent()
        )
    }

    // Concise system instruction for structured batch MCQ generation (15 MCQs per call)
    private val batchMcqSystemInstruction = content {
        text(
            """
            You generate scientifically accurate Indian MLT exam practice MCQs (MP Group 5, AIIMS CRE, RRB, ESIC, NHM).
            Return strict JSON only. Keep each explanation concise (1-2 sentences, exam-focused). Never claim official PYQs.
            """.trimIndent()
        )
    }

    private val doubtModel: GenerativeModel by lazy {
        Firebase.ai.generativeModel(
            modelName = LIGHTWEIGHT_MODEL_NAME,
            systemInstruction = doubtSystemInstruction,
            generationConfig = generationConfig {
                maxOutputTokens = 320
                thinkingConfig = thinkingConfig {
                    thinkingLevel = ThinkingLevel.MINIMAL
                }
            }
        )
    }

    private val mcqSchema = Schema.obj(
        properties = mapOf(
            "questions" to Schema.array(
                items = Schema.obj(
                    properties = mapOf(
                        "questionEn" to Schema.string(description = "Clear MLT exam MCQ in English"),
                        "questionHi" to Schema.string(description = "Short Hindi translation"),
                        "optionsEn" to Schema.array(items = Schema.string(), description = "Exactly 4 concise English options"),
                        "optionsHi" to Schema.array(items = Schema.string(), description = "Exactly 4 concise Hindi options"),
                        "correctIndex" to Schema.integer(description = "0 to 3 index of correct option"),
                        "explanationEn" to Schema.string(description = "Concise 1-2 sentence clinical explanation in English"),
                        "explanationHi" to Schema.string(description = "Concise 1-2 sentence explanation in Hindi")
                    )
                ),
                description = "Generated batch of MLT practice MCQs"
            )
        )
    )

    private val batchMcqModel: GenerativeModel by lazy {
        Firebase.ai.generativeModel(
            modelName = LIGHTWEIGHT_MODEL_NAME,
            systemInstruction = batchMcqSystemInstruction,
            generationConfig = generationConfig {
                responseMimeType = "application/json"
                responseSchema = mcqSchema
                maxOutputTokens = 8192
                thinkingConfig = thinkingConfig {
                    thinkingLevel = ThinkingLevel.MINIMAL
                }
            }
        )
    }

    /**
     * Streams a concise (<120 words) live doubt answer using `gemini-3.5-flash-lite`.
     * Callers MUST verify the user's daily doubt quota before invoking this method.
     */
    fun streamChatReply(
        history: List<Content>,
        userPrompt: String,
        languageMode: LanguageMode
    ): Flow<String> = flow {
        val langDirective = when (languageMode) {
            LanguageMode.ENGLISH -> "Answer in English (<120 words)."
            LanguageMode.HINDI -> "संक्षिप्त हिंदी में उत्तर दें (<120 शब्द)।"
            LanguageMode.BILINGUAL -> "Answer concisely in English + simple Hindi (<120 words total)."
        }
        val fullPrompt = "$langDirective\nDoubt: $userPrompt"

        val finalReply = withTimeout(DOUBT_TIMEOUT_MS) {
            val chat = doubtModel.startChat(history = history)
            val buffer = StringBuilder()
            chat.sendMessageStream(fullPrompt).collect { chunk ->
                val delta = chunk.text
                if (!delta.isNullOrEmpty()) {
                    buffer.append(delta)
                    emit(buffer.toString())
                }
            }
            buffer.toString()
        }

        if (finalReply.isBlank()) {
            throw IllegalStateException("AI Tutor returned an empty response. Please try again.")
        }
    }

    /**
     * Generates a single batch of MCQs (defaults to 15) with concise explanations
     * using `gemini-3.5-flash-lite`, ready to be cached into Supabase / local DB.
     */
    suspend fun generateChapterMcqs(
        subjectId: String,
        topicTitle: String,
        difficulty: DifficultyLevel,
        count: Int = DEFAULT_MCQ_BATCH_SIZE
    ): List<QuestionItem> {
        val safeCount = count.coerceIn(5, 15)
        val canonicalSubject = SupabaseMcqRepository.toCanonicalSubjectName(subjectId)
        val cleanTopic = topicTitle.trim().ifBlank { canonicalSubject }

        val prompt = """
            Generate $safeCount unique, high-yield MLT practice MCQs.
            Subject: $canonicalSubject | Topic: "$cleanTopic" | Difficulty: ${difficulty.labelEn}.
            Each MCQ: 4 distinct options (English + Hindi), correctIndex (0-3), concise 1-2 sentence bilingual explanation.
        """.trimIndent()

        val jsonString = try {
            withTimeout(BATCH_MCQ_TIMEOUT_MS) {
                val buffer = StringBuilder()
                batchMcqModel.generateContentStream(prompt).collect { chunk ->
                    buffer.append(chunk.text.orEmpty())
                }
                buffer.toString()
            }
        } catch (e: TimeoutCancellationException) {
            Log.e(TAG, "Batch MCQ generation timed out", e)
            throw e
        } catch (e: CancellationException) {
            throw e
        }

        if (jsonString.isBlank()) {
            throw IllegalStateException("AI returned empty JSON while generating MCQs.")
        }

        return parseMcqBatchJson(
            jsonString = jsonString,
            subjectId = subjectId,
            topicTitle = cleanTopic,
            difficulty = difficulty
        )
    }

    /**
     * Bulk generator for the Admin Question Generator panel (20-30 MCQs per subject).
     * Splits into clean batches of 15 MCQs to avoid token truncation and ensure reliability.
     */
    suspend fun generateBulkMcqs(
        subjectId: String,
        topicTitle: String,
        difficulty: DifficultyLevel,
        totalCount: Int,
        onBatchCompleted: (generatedSoFar: Int, target: Int) -> Unit = { _, _ -> }
    ): List<QuestionItem> {
        val safeTarget = totalCount.coerceIn(10, 30)
        val collected = mutableListOf<QuestionItem>()
        val seenQuestions = mutableSetOf<String>()
        var remaining = safeTarget
        var batchIndex = 1

        while (remaining > 0) {
            val chunkSize = minOf(remaining, DEFAULT_MCQ_BATCH_SIZE)
            val batchTopic = if (batchIndex == 1) topicTitle else "$topicTitle (Set $batchIndex - distinct exam subtopics)"
            val batch = generateChapterMcqs(
                subjectId = subjectId,
                topicTitle = batchTopic,
                difficulty = difficulty,
                count = chunkSize
            )
            batch.forEach { item ->
                val key = item.questionEn.trim().lowercase()
                if (seenQuestions.add(key)) {
                    collected.add(item)
                }
            }
            onBatchCompleted(collected.size, safeTarget)
            remaining -= chunkSize
            batchIndex++
        }
        return collected
    }

    private fun parseMcqBatchJson(
        jsonString: String,
        subjectId: String,
        topicTitle: String,
        difficulty: DifficultyLevel
    ): List<QuestionItem> {
        val root = JSONObject(jsonString)
        val arr = root.getJSONArray("questions")
        val list = mutableListOf<QuestionItem>()
        val nowTag = System.currentTimeMillis()
        for (i in 0 until arr.length()) {
            val obj = arr.getJSONObject(i)
            val optEnArr = obj.getJSONArray("optionsEn")
            val optHiArr = obj.optJSONArray("optionsHi")
            val optEnRaw = (0 until optEnArr.length()).map { optEnArr.getString(it).trim() }
            val optHiRaw = if (optHiArr != null) {
                (0 until optHiArr.length()).map { optHiArr.optString(it).trim() }
            } else emptyList()

            if (optEnRaw.size == 4) {
                val sanitizedEn = (0 until 4).map { idx ->
                    optEnRaw[idx].ifBlank { optHiRaw.getOrNull(idx).orEmpty() }
                }
                val sanitizedHi = (0 until 4).map { idx ->
                    optHiRaw.getOrNull(idx).orEmpty().ifBlank { sanitizedEn[idx] }
                }
                val qEn = obj.getString("questionEn").trim()
                val qHi = obj.optString("questionHi", "").trim().ifBlank { qEn }
                val expEn = obj.getString("explanationEn").trim()
                val expHi = obj.optString("explanationHi", "").trim().ifBlank { expEn }

                if (qEn.isNotBlank() && sanitizedEn.all { it.isNotBlank() }) {
                    list.add(
                        QuestionItem(
                            id = "ai_${nowTag}_$i",
                            subjectId = subjectId,
                            chapterId = topicTitle,
                            examCode = "AI_CACHED",
                            examYear = 2026,
                            verificationStatus = VerificationStatus.PRACTICE_BANK,
                            sourceLabel = "AI-Generated & Cached • $topicTitle",
                            difficulty = difficulty,
                            questionEn = qEn,
                            questionHi = qHi,
                            optionsEn = sanitizedEn,
                            optionsHi = sanitizedHi,
                            correctIndex = obj.optInt("correctIndex", 0).coerceIn(0, 3),
                            explanationEn = expEn,
                            explanationHi = expHi,
                            isFromCloud = true
                        )
                    )
                }
            }
        }
        return list
    }
}
