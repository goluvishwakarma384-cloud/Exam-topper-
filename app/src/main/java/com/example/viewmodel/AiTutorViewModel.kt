package com.example.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.core.AiDoubtQuotaStatus
import com.example.core.AppPreferences
import com.example.core.FREE_DAILY_AI_DOUBT_LIMIT
import com.example.data.model.DifficultyLevel
import com.example.data.model.LanguageMode
import com.example.data.model.QuestionItem
import com.example.data.repository.AiTutorRepository
import com.example.data.repository.SupabaseMcqRepository
import com.google.firebase.ai.type.Content
import com.google.firebase.ai.type.content
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.TimeoutCancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

private const val TAG = "AiTutorVM"
private const val MAX_CHAT_HISTORY_MESSAGES = 8 // 4 turns max to minimize prompt tokens

data class AiChatMessage(
    val id: String,
    val fromUser: Boolean,
    val text: String,
    val isStreaming: Boolean = false
)

sealed interface AiMcqGenState {
    data object Idle : AiMcqGenState
    data class Loading(val statusLabel: String = "Checking cached MCQ database...") : AiMcqGenState
    data class Success(
        val topic: String,
        val questions: List<QuestionItem>,
        val fromDatabaseCache: Boolean,
        val sourceLabel: String
    ) : AiMcqGenState
    data class Error(val message: String) : AiMcqGenState
}

sealed interface AdminBulkGenState {
    data object Idle : AdminBulkGenState
    data class Generating(val subject: String, val generatedSoFar: Int, val targetCount: Int) : AdminBulkGenState
    data class Success(val subject: String, val savedCount: Int, val storageLabel: String) : AdminBulkGenState
    data class Error(val message: String) : AdminBulkGenState
}

class AiTutorViewModel(
    private val preferences: AppPreferences,
    private val supabaseMcqRepository: SupabaseMcqRepository,
    private val userId: String,
    private val aiRepository: AiTutorRepository = AiTutorRepository()
) : ViewModel() {

    private val chatHistory = mutableListOf<Content>()

    val isSupabaseConnected: Boolean
        get() = supabaseMcqRepository.isSupabaseConfigured

    val cachedQuestions: StateFlow<List<QuestionItem>> = supabaseMcqRepository.cachedQuestions

    val doubtQuota: StateFlow<AiDoubtQuotaStatus> = preferences.aiDoubtQuotaFlow(userId)
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000L),
            initialValue = AiDoubtQuotaStatus(
                usedToday = 0,
                dailyLimit = FREE_DAILY_AI_DOUBT_LIMIT,
                isPro = false,
                windowStartMs = 0L
            )
        )

    private val _messages = MutableStateFlow(
        listOf(
            AiChatMessage(
                id = "welcome",
                fromUser = false,
                text = "Namaste! I am your EXAMprep AI Doubt Tutor (powered by gemini-3.5-flash-lite).\n\nAsk any MLT doubt in Hindi or English for a crisp, exam-focused explanation under 120 words. Saved MCQ explanations never use your daily AI doubt quota!"
            )
        )
    )
    val messages: StateFlow<List<AiChatMessage>> = _messages.asStateFlow()

    private val _isChatBusy = MutableStateFlow(false)
    val isChatBusy: StateFlow<Boolean> = _isChatBusy.asStateFlow()

    private val _chatError = MutableStateFlow<String?>(null)
    val chatError: StateFlow<String?> = _chatError.asStateFlow()

    private val _mcqGenState = MutableStateFlow<AiMcqGenState>(AiMcqGenState.Idle)
    val mcqGenState: StateFlow<AiMcqGenState> = _mcqGenState.asStateFlow()

    private val _adminBulkGenState = MutableStateFlow<AdminBulkGenState>(AdminBulkGenState.Idle)
    val adminBulkGenState: StateFlow<AdminBulkGenState> = _adminBulkGenState.asStateFlow()

    fun clearChatError() {
        _chatError.value = null
    }

    fun resetAdminBulkState() {
        _adminBulkGenState.value = AdminBulkGenState.Idle
    }

    fun setCurrentUserProPlan(isPro: Boolean) {
        viewModelScope.launch {
            preferences.setUserProPlan(userId, isPro)
        }
    }

    suspend fun hasAdminPasscode(): Boolean = preferences.hasConfiguredAdminPasscode()
    suspend fun claimAdminPasscode(passcode: String): Boolean = preferences.claimAdminPasscode(passcode)
    suspend fun verifyAdminPasscode(passcode: String): Boolean = preferences.verifyAdminPasscode(passcode)

    /**
     * Live on-demand Gemini API call strictly restricted to AI Doubts with per-user 24-hour quota:
     * Free = 3 doubts/day, Pro = 25 doubts/day.
     */
    fun sendTutorPrompt(prompt: String, languageMode: LanguageMode) {
        val trimmed = prompt.trim()
        if (trimmed.isBlank() || _isChatBusy.value) return
        _chatError.value = null
        _isChatBusy.value = true

        viewModelScope.launch {
            val (allowed, quotaStatus) = preferences.tryConsumeAiDoubt(userId)
            if (!allowed) {
                _chatError.value =
                    "Daily AI doubt limit reached (${quotaStatus.usedToday}/${quotaStatus.dailyLimit} used on ${quotaStatus.planLabel} plan). " +
                        "Resets automatically in ${quotaStatus.resetTimeLabel()}."
                _isChatBusy.value = false
                return@launch
            }

            val userMsgId = "u_${System.currentTimeMillis()}"
            val botMsgId = "b_${System.currentTimeMillis() + 1}"
            _messages.value = _messages.value +
                AiChatMessage(userMsgId, fromUser = true, text = trimmed) +
                AiChatMessage(botMsgId, fromUser = false, text = "", isStreaming = true)

            try {
                var finalReply = ""
                aiRepository.streamChatReply(
                    history = chatHistory.toList(),
                    userPrompt = trimmed,
                    languageMode = languageMode
                ).collect { accumulated ->
                    finalReply = accumulated
                    _messages.value = _messages.value.map { msg ->
                        if (msg.id == botMsgId) msg.copy(text = accumulated, isStreaming = true) else msg
                    }
                }
                _messages.value = _messages.value.map { msg ->
                    if (msg.id == botMsgId) msg.copy(text = finalReply, isStreaming = false) else msg
                }
                if (finalReply.isNotBlank()) {
                    chatHistory.add(content("user") { text(trimmed) })
                    chatHistory.add(content("model") { text(finalReply) })
                    while (chatHistory.size > MAX_CHAT_HISTORY_MESSAGES) {
                        chatHistory.removeAt(0)
                    }
                }
            } catch (e: TimeoutCancellationException) {
                Log.e(TAG, "AI Doubt streaming timed out", e)
                preferences.refundOneAiDoubt(userId)
                _messages.value = _messages.value.filterNot { it.id == botMsgId && it.text.isBlank() }
                _chatError.value = "AI Doubt request timed out. Your doubt quota was refunded—please try again."
            } catch (e: CancellationException) {
                preferences.refundOneAiDoubt(userId)
                throw e
            } catch (e: Exception) {
                Log.e(TAG, "AI Doubt failed", e)
                preferences.refundOneAiDoubt(userId)
                _messages.value = _messages.value.filterNot { it.id == botMsgId && it.text.isBlank() }
                _chatError.value = e.localizedMessage ?: "AI Doubt request failed."
            } finally {
                _isChatBusy.value = false
            }
        }
    }

    /**
     * Database-First MCQ Loader:
     * 1. First queries the `mcqs` table (Supabase or local fallback cache) for matching subject/topic.
     * 2. If >= 10 cached questions exist, serves them immediately with 0 Gemini API calls.
     * 3. ONLY if < 10 questions exist, calls `gemini-3.5-flash-lite` to generate 15 MCQs at once
     *    and automatically saves all 15 into the `mcqs` database table for all future users.
     */
    fun generateMcqsForTopic(
        subjectId: String,
        topicTitle: String,
        difficulty: DifficultyLevel,
        count: Int = SupabaseMcqRepository.AI_BATCH_SIZE
    ) {
        if (topicTitle.isBlank()) return
        _mcqGenState.value = AiMcqGenState.Loading("Checking saved MCQs in database...")
        viewModelScope.launch {
            try {
                val cachedOutcome = supabaseMcqRepository.fetchMcqs(
                    subjectIdOrName = subjectId,
                    topic = topicTitle,
                    limit = 60
                )
                if (cachedOutcome.questions.size >= SupabaseMcqRepository.MIN_DB_MCQS_BEFORE_AI) {
                    val served = cachedOutcome.questions.shuffled().take(count.coerceAtLeast(10))
                    _mcqGenState.value = AiMcqGenState.Success(
                        topic = topicTitle,
                        questions = served,
                        fromDatabaseCache = true,
                        sourceLabel = "Loaded ${served.size} MCQs from ${cachedOutcome.source} (0 Gemini calls)"
                    )
                    return@launch
                }

                // Fewer than 10 questions in DB -> generate a batch of 15 MCQs & auto-save all 15 to DB
                _mcqGenState.value = AiMcqGenState.Loading(
                    "Found ${cachedOutcome.questions.size} in DB (<10). Generating 15 MCQs via gemini-3.5-flash-lite & saving..."
                )
                val generatedBatch = aiRepository.generateChapterMcqs(
                    subjectId = subjectId,
                    topicTitle = topicTitle,
                    difficulty = difficulty,
                    count = SupabaseMcqRepository.AI_BATCH_SIZE
                )
                if (generatedBatch.isEmpty()) {
                    _mcqGenState.value = AiMcqGenState.Error("No valid MCQs were generated. Please try again.")
                    return@launch
                }
                supabaseMcqRepository.saveMcqs(subjectId, topicTitle, generatedBatch)
                val combined = (generatedBatch + cachedOutcome.questions)
                    .distinctBy { it.questionEn.trim().lowercase() }
                val storageDest = if (isSupabaseConnected) "Supabase DB + Local Cache" else "Local Cache"
                _mcqGenState.value = AiMcqGenState.Success(
                    topic = topicTitle,
                    questions = combined,
                    fromDatabaseCache = false,
                    sourceLabel = "Generated ${generatedBatch.size} MCQs & auto-saved to $storageDest"
                )
            } catch (e: TimeoutCancellationException) {
                Log.e(TAG, "MCQ batch generation timed out", e)
                _mcqGenState.value = AiMcqGenState.Error("MCQ generation timed out. Please try again.")
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(TAG, "MCQ batch generation failed", e)
                _mcqGenState.value = AiMcqGenState.Error(e.localizedMessage ?: "Failed to load or generate MCQs.")
            }
        }
    }

    /**
     * Admin Bulk Question Generator (20–30 MCQs per subject) that pre-populates the `mcqs` table
     * so regular students almost never trigger live Gemini generation calls.
     */
    fun adminBulkGenerateMcqs(
        subjectId: String,
        topicTitle: String,
        difficulty: DifficultyLevel,
        targetCount: Int
    ) {
        if (_adminBulkGenState.value is AdminBulkGenState.Generating) return
        val canonicalSubject = SupabaseMcqRepository.toCanonicalSubjectName(subjectId)
        val cleanTopic = topicTitle.trim().ifBlank { "$canonicalSubject Core Exam Syllabus" }
        val safeTarget = targetCount.coerceIn(20, 30)

        viewModelScope.launch {
            _adminBulkGenState.value = AdminBulkGenState.Generating(canonicalSubject, 0, safeTarget)
            try {
                val generated = aiRepository.generateBulkMcqs(
                    subjectId = subjectId,
                    topicTitle = cleanTopic,
                    difficulty = difficulty,
                    totalCount = safeTarget
                ) { soFar, total ->
                    _adminBulkGenState.value = AdminBulkGenState.Generating(canonicalSubject, soFar, total)
                }
                if (generated.isEmpty()) {
                    _adminBulkGenState.value = AdminBulkGenState.Error("No valid MCQs were generated. Try again.")
                    return@launch
                }
                supabaseMcqRepository.saveMcqs(subjectId, cleanTopic, generated)
                val dest = if (isSupabaseConnected) "Supabase `mcqs` Table + Local Cache" else "Local Cache (Configure Supabase keys in Secrets to sync)"
                _adminBulkGenState.value = AdminBulkGenState.Success(
                    subject = canonicalSubject,
                    savedCount = generated.size,
                    storageLabel = dest
                )
            } catch (e: TimeoutCancellationException) {
                Log.e(TAG, "Admin bulk MCQ generation timed out", e)
                _adminBulkGenState.value = AdminBulkGenState.Error("Bulk generation timed out. Please retry.")
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(TAG, "Admin bulk MCQ generation failed", e)
                _adminBulkGenState.value = AdminBulkGenState.Error(e.localizedMessage ?: "Bulk MCQ generation failed.")
            }
        }
    }
}
