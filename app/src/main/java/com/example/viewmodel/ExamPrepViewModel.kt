package com.example.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.core.AppPreferences
import com.example.data.curriculum.FlashcardsAndDiagramsSeedData
import com.example.data.curriculum.HematologyMasterData
import com.example.data.curriculum.QuestionBankSeedData
import com.example.data.curriculum.SyllabusSeedData
import com.example.data.curriculum.TopicDiagramsData
import com.example.data.model.ALL_MLT_EXAM_CODES
import com.example.data.model.BookmarkItem
import com.example.data.model.DiagramItem
import com.example.data.model.DifficultyLevel
import com.example.data.model.FlashcardItem
import com.example.data.model.FlashcardProgress
import com.example.data.model.LanguageMode
import com.example.data.model.QuestionItem
import com.example.data.model.SubjectInfo
import com.example.data.model.SyllabusChapter
import com.example.data.model.SyllabusScope
import com.example.data.model.SyllabusTopic
import com.example.data.model.SyllabusVerificationStatus
import com.example.data.model.TestAttempt
import com.example.data.model.ThemeMode
import com.example.data.model.TimetableSlot
import com.example.data.model.UserProfile
import com.example.data.model.VerificationStatus
import com.example.data.model.WrongAnswerEntry
import com.example.data.repository.AiTutorRepository
import com.example.data.repository.ExamPrepRepository
import com.example.data.repository.SupabaseMcqRepository
import com.google.firebase.firestore.FirebaseFirestoreException
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.filter
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.util.concurrent.atomic.AtomicBoolean
import kotlin.math.roundToInt

private const val TAG = "ExamPrepVM"
private const val STOP_TIMEOUT_MS = 5000L

data class PeerRankSummary(
    val totalParticipants: Int,
    val rank: Int?,
    val percentile: Double?
)

data class MockResultSummary(
    val examCode: String,
    val mode: String,
    val totalQuestions: Int,
    val attempted: Int,
    val correct: Int,
    val wrong: Int,
    val score: Double,
    val maxScore: Double,
    val accuracyPercent: Double,
    val negativeMarking: Double,
    val durationSec: Int,
    val subjectAccuracy: Map<String, Double>,
    val questions: List<QuestionItem>,
    val selectedAnswers: Map<Int, Int>,
    val peerRank: PeerRankSummary? = null
)

data class ActiveSessionConfig(
    val title: String,
    val examCode: String,
    val mode: String, // "practice", "mock", "pyq"
    val negativeMarking: Double,
    val durationSeconds: Int,
    val questions: List<QuestionItem>
)

class ExamPrepViewModel(
    private val repository: ExamPrepRepository,
    private val preferences: AppPreferences,
    val currentUserId: String,
    private val supabaseMcqRepository: SupabaseMcqRepository,
    private val aiTutorRepository: AiTutorRepository = AiTutorRepository()
) : ViewModel() {

    private fun <T> Flow<T>.safeStateIn(initialValue: T, label: String): StateFlow<T> =
        this.catch { error ->
            val firestoreError = generateSequence(error) { it.cause }
                .filterIsInstance<FirebaseFirestoreException>()
                .firstOrNull()
            if (firestoreError == null && error is CancellationException) throw error
            val rootError = firestoreError ?: error
            Log.w(TAG, "Error observing $label", rootError)
            _statusMessage.value = rootError.message ?: "Failed to sync $label"
        }.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(STOP_TIMEOUT_MS),
            initialValue = initialValue
        )

    private val _statusMessage = MutableStateFlow<String?>(null)
    val statusMessage: StateFlow<String?> = _statusMessage.asStateFlow()

    val languageMode: StateFlow<LanguageMode> = preferences.languageModeFlow
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(STOP_TIMEOUT_MS), LanguageMode.BILINGUAL)

    val themeMode: StateFlow<ThemeMode> = preferences.themeModeFlow
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(STOP_TIMEOUT_MS), ThemeMode.LIGHT)

    val userProfile: StateFlow<UserProfile?> = repository.observeUserProfile(currentUserId)
        .safeStateIn(null, "profile")

    val isAdmin: StateFlow<Boolean> = repository.observeIsAdmin(currentUserId)
        .safeStateIn(repository.isBootstrapAdmin(), "admin")

    val bookmarks: StateFlow<List<BookmarkItem>> = repository.observeBookmarks(currentUserId)
        .safeStateIn(emptyList(), "bookmarks")

    val wrongAnswers: StateFlow<List<WrongAnswerEntry>> = repository.observeWrongAnswers(currentUserId)
        .safeStateIn(emptyList(), "wrongAnswers")

    val flashcardProgress: StateFlow<List<FlashcardProgress>> = repository.observeFlashcardProgress(currentUserId)
        .safeStateIn(emptyList(), "flashcardProgress")

    val testAttempts: StateFlow<List<TestAttempt>> = repository.observeTestAttempts(currentUserId)
        .safeStateIn(emptyList(), "testAttempts")

    val timetableSlots: StateFlow<List<TimetableSlot>> = repository.observeTimetable(currentUserId)
        .safeStateIn(emptyList(), "timetable")

    private val cloudSubjects: StateFlow<List<SubjectInfo>> = repository.observeCloudSubjects(currentUserId)
        .safeStateIn(emptyList(), "subjects")

    private val cloudChapters: StateFlow<List<SyllabusChapter>> = repository.observeCloudChapters(currentUserId)
        .safeStateIn(emptyList(), "chapters")

    private val cloudQuestions: StateFlow<List<QuestionItem>> = repository.observeCloudQuestions(currentUserId)
        .safeStateIn(emptyList(), "questions")

    private val cloudFlashcards: StateFlow<List<FlashcardItem>> = repository.observeCloudFlashcards(currentUserId)
        .safeStateIn(emptyList(), "flashcards")

    private val cloudDiagrams: StateFlow<List<DiagramItem>> = repository.observeCloudDiagrams(currentUserId)
        .safeStateIn(emptyList(), "diagrams")

    val subjects: List<SubjectInfo> = SyllabusSeedData.allSubjects

    val allSubjects: StateFlow<List<SubjectInfo>> = combine(cloudSubjects, isAdmin) { cloud, _ ->
        val byId = LinkedHashMap<String, SubjectInfo>()
        SyllabusSeedData.allSubjects.forEach { byId[it.id] = it }
        cloud.forEach { byId[it.id] = it }
        byId.values.sortedBy { it.orderIndex }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(STOP_TIMEOUT_MS), SyllabusSeedData.allSubjects)

    val allChapters: StateFlow<List<SyllabusChapter>> = combine(cloudChapters, isAdmin) { cloud, _ ->
        val byId = LinkedHashMap<String, SyllabusChapter>()
        SyllabusSeedData.chapters.forEach { byId[it.id] = it }
        cloud.forEach { cloudCh ->
            val bundled = byId[cloudCh.id]
            byId[cloudCh.id] = if (bundled == null) {
                cloudCh
            } else {
                cloudCh.copy(
                    principleEn = cloudCh.principleEn.ifBlank { bundled.principleEn },
                    principleHi = cloudCh.principleHi.ifBlank { bundled.principleHi },
                    procedureEn = cloudCh.procedureEn.ifBlank { bundled.procedureEn },
                    procedureHi = cloudCh.procedureHi.ifBlank { bundled.procedureHi },
                    peripheralSmearEn = cloudCh.peripheralSmearEn.ifBlank { bundled.peripheralSmearEn },
                    peripheralSmearHi = cloudCh.peripheralSmearHi.ifBlank { bundled.peripheralSmearHi },
                    normalRanges = cloudCh.normalRanges.ifEmpty { bundled.normalRanges },
                    tableHeaders = cloudCh.tableHeaders.ifEmpty { bundled.tableHeaders },
                    tableRows = cloudCh.tableRows.ifEmpty { bundled.tableRows },
                    flowchartSteps = cloudCh.flowchartSteps.ifEmpty { bundled.flowchartSteps },
                    highYieldPointsEn = cloudCh.highYieldPointsEn.ifEmpty { bundled.highYieldPointsEn },
                    highYieldPointsHi = cloudCh.highYieldPointsHi.ifEmpty { bundled.highYieldPointsHi },
                    revisionNotesEn = cloudCh.revisionNotesEn.ifEmpty { bundled.revisionNotesEn },
                    revisionNotesHi = cloudCh.revisionNotesHi.ifEmpty { bundled.revisionNotesHi },
                    topics = cloudCh.topics.ifEmpty { bundled.topics },
                    chapterMcqs = cloudCh.chapterMcqs.ifEmpty { bundled.chapterMcqs }
                )
            }
        }
        byId.values.sortedWith(compareBy<SyllabusChapter> { it.subjectId }.thenBy { it.orderIndex })
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(STOP_TIMEOUT_MS), SyllabusSeedData.chapters)

    private val _selectedSyllabusExamFilter = MutableStateFlow("ALL")
    val selectedSyllabusExamFilter: StateFlow<String> = _selectedSyllabusExamFilter.asStateFlow()

    fun setSyllabusExamFilter(examCode: String) {
        _selectedSyllabusExamFilter.value = examCode
    }

    fun observeCloudTopicsForChapter(chapterId: String): Flow<List<SyllabusTopic>> =
        repository.observeChapterTopics(currentUserId, chapterId)

    private val bundledQuestionBank: List<QuestionItem> =
        (QuestionBankSeedData.questions +
            HematologyMasterData.allMcqs +
            TopicDiagramsData.diagrams.flatMap { it.diagramMcqs }).distinctBy { it.id }

    val allQuestions: StateFlow<List<QuestionItem>> = combine(
        cloudQuestions,
        supabaseMcqRepository.cachedQuestions,
        isAdmin
    ) { cloud, dbCached, _ ->
        (dbCached + cloud + bundledQuestionBank).distinctBy { it.questionEn.trim().lowercase() }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(STOP_TIMEOUT_MS), bundledQuestionBank)

    val allFlashcards: StateFlow<List<FlashcardItem>> = combine(cloudFlashcards, isAdmin) { cloud, _ ->
        cloud + FlashcardsAndDiagramsSeedData.flashcards
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(STOP_TIMEOUT_MS), FlashcardsAndDiagramsSeedData.flashcards)

    val allDiagrams: StateFlow<List<DiagramItem>> = combine(cloudDiagrams, isAdmin) { cloud, _ ->
        val byId = LinkedHashMap<String, DiagramItem>()
        TopicDiagramsData.diagrams.forEach { byId[it.id] = it }
        cloud.forEach { cloudDiag ->
            val bundled = byId[cloudDiag.id]
            byId[cloudDiag.id] = if (bundled == null) {
                cloudDiag
            } else {
                cloudDiag.copy(
                    chapterId = cloudDiag.chapterId.ifBlank { bundled.chapterId },
                    topicId = cloudDiag.topicId.ifBlank { bundled.topicId },
                    captionEn = cloudDiag.captionEn.ifBlank { bundled.captionEn },
                    captionHi = cloudDiag.captionHi.ifBlank { bundled.captionHi },
                    illustrationRes = bundled.illustrationRes,
                    visualKey = cloudDiag.visualKey.ifBlank { bundled.visualKey },
                    explanationEn = cloudDiag.explanationEn.ifBlank { bundled.explanationEn },
                    explanationHi = cloudDiag.explanationHi.ifBlank { bundled.explanationHi },
                    flowNodes = cloudDiag.flowNodes.ifEmpty { bundled.flowNodes },
                    labels = cloudDiag.labels.ifEmpty { bundled.labels },
                    diagramMcqs = bundled.diagramMcqs
                )
            }
        }
        byId.values.toList()
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(STOP_TIMEOUT_MS), TopicDiagramsData.diagrams)

    private val _activeSession = MutableStateFlow<ActiveSessionConfig?>(null)
    val activeSession: StateFlow<ActiveSessionConfig?> = _activeSession.asStateFlow()

    private val _lastMockResult = MutableStateFlow<MockResultSummary?>(null)
    val lastMockResult: StateFlow<MockResultSummary?> = _lastMockResult.asStateFlow()

    private val _adminUsers = MutableStateFlow<List<UserProfile>>(emptyList())
    val adminUsers: StateFlow<List<UserProfile>> = _adminUsers.asStateFlow()

    private val _isSyncingHematology = MutableStateFlow(false)
    val isSyncingHematology: StateFlow<Boolean> = _isSyncingHematology.asStateFlow()

    private val _isSyncingDiagrams = MutableStateFlow(false)
    val isSyncingDiagrams: StateFlow<Boolean> = _isSyncingDiagrams.asStateFlow()

    private val _isPreparingSession = MutableStateFlow(false)
    val isPreparingSession: StateFlow<Boolean> = _isPreparingSession.asStateFlow()

    private val autoHematologySynced = AtomicBoolean(false)
    private val autoDiagramsSynced = AtomicBoolean(false)

    init {
        viewModelScope.launch {
            val res = repository.ensureUserProfile()
            res.exceptionOrNull()?.let { e ->
                _statusMessage.value = e.localizedMessage ?: "Profile sync warning"
            }
        }
        viewModelScope.launch {
            isAdmin.filter { it }.first()
            if (autoHematologySynced.compareAndSet(false, true)) {
                val hemeSubject = SyllabusSeedData.subjectById("hematology")
                repository.syncHematologyMasterSyllabusToFirestore(
                    subject = hemeSubject,
                    chapters = HematologyMasterData.chapters,
                    forceUpdate = false
                )
            }
            if (autoDiagramsSynced.compareAndSet(false, true)) {
                repository.syncTopicDiagramsToFirestore(
                    diagrams = TopicDiagramsData.diagrams,
                    forceUpdate = false
                )
            }
        }
    }

    fun adminSyncHematologyToFirestore(forceUpdate: Boolean = true) {
        if (_isSyncingHematology.value) return
        viewModelScope.launch {
            _isSyncingHematology.value = true
            try {
                val hemeSubject = SyllabusSeedData.subjectById("hematology")
                val res = repository.syncHematologyMasterSyllabusToFirestore(
                    subject = hemeSubject,
                    chapters = HematologyMasterData.chapters,
                    forceUpdate = forceUpdate
                )
                _statusMessage.value = res.fold(
                    onSuccess = { count ->
                        if (count == 0) "Hematology 30-chapter syllabus is already synced in Firestore"
                        else "Synced $count Hematology chapters & topics to Firestore (Clinical Biochemistry preserved)"
                    },
                    onFailure = { e -> e.localizedMessage ?: "Failed to sync Hematology syllabus" }
                )
            } finally {
                _isSyncingHematology.value = false
            }
        }
    }

    fun adminSyncDiagramsToFirestore(forceUpdate: Boolean = true) {
        if (_isSyncingDiagrams.value) return
        viewModelScope.launch {
            _isSyncingDiagrams.value = true
            try {
                val res = repository.syncTopicDiagramsToFirestore(
                    diagrams = TopicDiagramsData.diagrams,
                    forceUpdate = forceUpdate
                )
                _statusMessage.value = res.fold(
                    onSuccess = { count ->
                        if (count == 0) "All ${TopicDiagramsData.diagrams.size} topic-linked diagrams are already synced in Firestore"
                        else "Synced $count topic-linked diagrams to Firestore"
                    },
                    onFailure = { e -> e.localizedMessage ?: "Failed to sync topic diagrams" }
                )
            } finally {
                _isSyncingDiagrams.value = false
            }
        }
    }

    fun clearStatusMessage() {
        _statusMessage.value = null
    }

    fun setLanguageMode(mode: LanguageMode) {
        viewModelScope.launch { preferences.setLanguageMode(mode) }
    }

    fun setThemeMode(mode: ThemeMode) {
        viewModelScope.launch { preferences.setThemeMode(mode) }
    }

    fun updateStudySettings(
        targetExam: String? = null,
        dailyMcqGoal: Int? = null,
        dailyStudyMinutes: Int? = null,
        reminderEnabled: Boolean? = null,
        reminderTime: String? = null
    ) {
        viewModelScope.launch {
            val result = repository.updateUserStudySettings(
                targetExam, dailyMcqGoal, dailyStudyMinutes, reminderEnabled, reminderTime
            )
            if (result.isFailure) {
                _statusMessage.value = result.exceptionOrNull()?.localizedMessage ?: "Failed to update settings"
            } else {
                _statusMessage.value = "Study settings saved to cloud"
            }
        }
    }

    fun toggleChapterCompleted(chapterId: String) {
        val current = userProfile.value?.completedChapterIds.orEmpty()
        viewModelScope.launch {
            val res = repository.toggleChapterCompleted(chapterId, current)
            if (res.isFailure) {
                _statusMessage.value = res.exceptionOrNull()?.localizedMessage ?: "Could not save completion"
            }
        }
    }

    fun toggleBookmark(itemId: String, itemType: String, subjectId: String, titleEn: String, titleHi: String) {
        val already = bookmarks.value.any { it.itemId == itemId && it.itemType == itemType }
        viewModelScope.launch {
            val res = repository.toggleBookmark(itemId, itemType, subjectId, titleEn, titleHi, already)
            if (res.isFailure) {
                _statusMessage.value = res.exceptionOrNull()?.localizedMessage ?: "Bookmark update failed"
            }
        }
    }

    fun recordWrongAnswer(question: QuestionItem, selectedIndex: Int) {
        viewModelScope.launch {
            repository.recordWrongAnswer(question, selectedIndex)
        }
    }

    fun markWrongAnswerMastered(docId: String, mastered: Boolean) {
        viewModelScope.launch {
            repository.markWrongAnswerMastered(docId, mastered)
        }
    }

    fun recordFlashcardReview(cardId: String, known: Boolean) {
        val existing = flashcardProgress.value.firstOrNull { it.cardId == cardId }
        viewModelScope.launch {
            val res = repository.updateFlashcardReview(cardId, known, existing)
            if (res.isFailure) {
                _statusMessage.value = res.exceptionOrNull()?.localizedMessage ?: "Could not save flashcard progress"
            }
        }
    }

    fun startPracticeOrMockSession(
        title: String,
        examCode: String,
        mode: String,
        subjectFilter: String?,
        difficultyFilter: DifficultyLevel?,
        requestedCount: Int,
        negativeMarking: Double,
        durationMinutes: Int,
        verificationFilter: VerificationStatus? = null,
        customQuestions: List<QuestionItem>? = null
    ) {
        val pool = customQuestions ?: allQuestions.value.filter { q ->
            (subjectFilter == null || subjectFilter == "all" || q.subjectId == subjectFilter) &&
                (difficultyFilter == null || q.difficulty == difficultyFilter) &&
                (verificationFilter == null || q.verificationStatus == verificationFilter)
        }.ifEmpty { allQuestions.value }

        val shuffled = pool.shuffled()
        val chosen = shuffled.take(requestedCount.coerceAtMost(shuffled.size))
        _lastMockResult.value = null
        _activeSession.value = ActiveSessionConfig(
            title = title,
            examCode = examCode,
            mode = mode,
            negativeMarking = negativeMarking,
            durationSeconds = (durationMinutes * 60).coerceAtLeast(60),
            questions = chosen
        )
    }

    /**
     * Database-First Quiz / Mock Test starter:
     * 1. First queries the `mcqs` table (Supabase or local fallback cache) for the requested subject/topic.
     * 2. Combines cached MCQs with existing matching bank questions.
     * 3. ONLY calls Gemini (`gemini-3.5-flash-lite`) if fewer than 10 matching MCQs exist in the database,
     *    generating a batch of 15 MCQs with concise explanations and automatically saving all 15 to `mcqs`.
     */
    fun startDatabaseFirstSession(
        title: String,
        examCode: String,
        mode: String,
        subjectFilter: String?,
        topicFilter: String? = null,
        difficultyFilter: DifficultyLevel?,
        requestedCount: Int,
        negativeMarking: Double,
        durationMinutes: Int,
        onReady: () -> Unit
    ) {
        if (_isPreparingSession.value) return
        viewModelScope.launch {
            _isPreparingSession.value = true
            try {
                val targetSubject = subjectFilter?.takeIf { it.isNotBlank() && it != "all" } ?: "all"
                val dbOutcome = supabaseMcqRepository.fetchMcqs(
                    subjectIdOrName = targetSubject,
                    topic = topicFilter,
                    limit = requestedCount.coerceAtLeast(30)
                )

                val existingMatching = allQuestions.value.filter { q ->
                    (targetSubject == "all" || q.subjectId == targetSubject) &&
                        (difficultyFilter == null || q.difficulty == difficultyFilter) &&
                        (topicFilter.isNullOrBlank() ||
                            q.chapterId.contains(topicFilter, ignoreCase = true) ||
                            q.sourceLabel.contains(topicFilter, ignoreCase = true))
                }

                var combinedPool = (dbOutcome.questions + existingMatching)
                    .distinctBy { it.questionEn.trim().lowercase() }

                // ONLY call Gemini if fewer than 10 questions exist for the requested subject/topic
                if (combinedPool.size < SupabaseMcqRepository.MIN_DB_MCQS_BEFORE_AI) {
                    val subjectForGen = if (targetSubject == "all") "hematology" else targetSubject
                    val topicForGen = topicFilter?.takeIf { it.isNotBlank() }
                        ?: SyllabusSeedData.subjectById(subjectForGen).nameEn
                    _statusMessage.value = "Less than 10 cached MCQs found — generating 15 MCQs & saving to DB..."
                    runCatching {
                        val generated = aiTutorRepository.generateChapterMcqs(
                            subjectId = subjectForGen,
                            topicTitle = topicForGen,
                            difficulty = difficultyFilter ?: DifficultyLevel.EXAM_LEVEL,
                            count = SupabaseMcqRepository.AI_BATCH_SIZE
                        )
                        if (generated.isNotEmpty()) {
                            supabaseMcqRepository.saveMcqs(subjectForGen, topicForGen, generated)
                            combinedPool = (generated + combinedPool)
                                .distinctBy { it.questionEn.trim().lowercase() }
                        }
                    }.onFailure { err ->
                        Log.w(TAG, "Auto-batch MCQ generation skipped due to error: ${err.message}")
                        _statusMessage.value = "Loaded available offline MCQs (AI batch unavailable)"
                    }
                }

                val finalPool = combinedPool.ifEmpty { allQuestions.value }
                val chosen = finalPool.shuffled().take(requestedCount.coerceAtMost(finalPool.size))
                _lastMockResult.value = null
                _activeSession.value = ActiveSessionConfig(
                    title = title,
                    examCode = examCode,
                    mode = mode,
                    negativeMarking = negativeMarking,
                    durationSeconds = (durationMinutes * 60).coerceAtLeast(60),
                    questions = chosen
                )
                onReady()
            } finally {
                _isPreparingSession.value = false
            }
        }
    }

    fun submitTestSession(
        config: ActiveSessionConfig,
        selectedAnswers: Map<Int, Int>,
        durationSecUsed: Int
    ) {
        val total = config.questions.size
        var attempted = 0
        var correct = 0
        var wrong = 0
        val subjCorrect = mutableMapOf<String, Int>()
        val subjTotal = mutableMapOf<String, Int>()

        config.questions.forEachIndexed { idx, q ->
            subjTotal[q.subjectId] = (subjTotal[q.subjectId] ?: 0) + 1
            val picked = selectedAnswers[idx]
            if (picked != null) {
                attempted++
                if (picked == q.correctIndex) {
                    correct++
                    subjCorrect[q.subjectId] = (subjCorrect[q.subjectId] ?: 0) + 1
                } else {
                    wrong++
                    recordWrongAnswer(q, picked)
                }
            }
        }

        val score = (correct.toDouble() - (wrong * config.negativeMarking))
        val maxScore = total.toDouble().coerceAtLeast(1.0)
        val accuracy = if (attempted == 0) 0.0 else (correct.toDouble() / attempted.toDouble()) * 100.0
        val subjAccMap = subjTotal.mapValues { (subjId, count) ->
            val c = subjCorrect[subjId] ?: 0
            ((c.toDouble() / count.toDouble()) * 100.0 * 10).roundToInt() / 10.0
        }

        val initialSummary = MockResultSummary(
            examCode = config.examCode,
            mode = config.mode,
            totalQuestions = total,
            attempted = attempted,
            correct = correct,
            wrong = wrong,
            score = ((score * 100).roundToInt() / 100.0),
            maxScore = maxScore,
            accuracyPercent = ((accuracy * 10).roundToInt() / 10.0),
            negativeMarking = config.negativeMarking,
            durationSec = durationSecUsed,
            subjectAccuracy = subjAccMap,
            questions = config.questions,
            selectedAnswers = selectedAnswers,
            peerRank = null
        )
        _lastMockResult.value = initialSummary

        viewModelScope.launch {
            val prof = userProfile.value
            repository.saveTestAttempt(
                examCode = config.examCode,
                mode = config.mode,
                totalQuestions = total,
                attempted = attempted,
                correct = correct,
                wrong = wrong,
                score = initialSummary.score,
                maxScore = maxScore,
                accuracyPercent = initialSummary.accuracyPercent,
                negativeMarking = config.negativeMarking,
                durationSec = durationSecUsed,
                subjectAccuracy = subjAccMap,
                currentTotalAnswered = prof?.totalMcqsAnswered ?: 0L,
                currentTotalCorrect = prof?.totalMcqsCorrect ?: 0L
            )

            // Compute genuine Rank/Percentile ONLY when >= 2 actual peer scores exist
            if (config.mode == "mock") {
                val peerRes = repository.fetchPeerScoresForExam(config.examCode)
                peerRes.getOrNull()?.let { scores ->
                    if (scores.size >= 2) {
                        val sorted = scores.sortedByDescending { it.score }
                        val betterCount = sorted.count { it.score > initialSummary.score }
                        val rank = betterCount + 1
                        val belowOrEqual = sorted.count { it.score <= initialSummary.score }
                        val percentile = ((belowOrEqual.toDouble() / sorted.size.toDouble()) * 1000.0).roundToInt() / 10.0
                        _lastMockResult.value = _lastMockResult.value?.copy(
                            peerRank = PeerRankSummary(
                                totalParticipants = sorted.size,
                                rank = rank,
                                percentile = percentile
                            )
                        )
                    } else {
                        _lastMockResult.value = _lastMockResult.value?.copy(
                            peerRank = PeerRankSummary(
                                totalParticipants = scores.size,
                                rank = null,
                                percentile = null
                            )
                        )
                    }
                }
            }
        }
    }

    // --- TIMETABLE ---

    fun addTimetableSlot(dayOfWeek: String, timeSlot: String, subjectId: String, topicTitle: String) {
        if (topicTitle.isBlank()) return
        viewModelScope.launch {
            val res = repository.addTimetableSlot(dayOfWeek, timeSlot, subjectId, topicTitle)
            if (res.isFailure) {
                _statusMessage.value = res.exceptionOrNull()?.localizedMessage ?: "Failed to add slot"
            }
        }
    }

    fun toggleTimetableCompleted(slotId: String, completed: Boolean) {
        viewModelScope.launch { repository.toggleTimetableCompleted(slotId, completed) }
    }

    fun deleteTimetableSlot(slotId: String) {
        viewModelScope.launch { repository.deleteTimetableSlot(slotId) }
    }

    // --- ADMIN ACTIONS ---

    fun loadAdminUsers() {
        viewModelScope.launch {
            val res = repository.adminFetchAllUsers()
            res.onSuccess { _adminUsers.value = it }
                .onFailure { _statusMessage.value = it.localizedMessage ?: "Could not load users" }
        }
    }

    fun adminToggleUserRole(user: UserProfile, makeAdmin: Boolean) {
        viewModelScope.launch {
            val res = repository.adminSetUserRole(user.userId, user.email, makeAdmin)
            if (res.isSuccess) {
                _statusMessage.value = "Updated ${user.displayName}'s role"
                loadAdminUsers()
            } else {
                _statusMessage.value = res.exceptionOrNull()?.localizedMessage ?: "Role update failed"
            }
        }
    }

    fun adminAddSubject(
        nameEn: String,
        nameHi: String,
        category: String,
        weightageHint: String,
        examCodes: List<String> = ALL_MLT_EXAM_CODES,
        syllabusScope: SyllabusScope = SyllabusScope.COMMON_MLT,
        verificationStatus: SyllabusVerificationStatus = SyllabusVerificationStatus.UNVERIFIED_STANDARD,
        sourceName: String = "Admin Curated Syllabus",
        examYear: Int = 2025,
        published: Boolean = true
    ) {
        viewModelScope.launch {
            val nextOrder = (allSubjects.value.maxOfOrNull { it.orderIndex } ?: 17) + 1
            val res = repository.adminCreateSubject(
                nameEn = nameEn,
                nameHi = nameHi,
                category = category,
                weightageHint = weightageHint,
                orderIndex = nextOrder,
                examCodes = examCodes,
                syllabusScope = syllabusScope,
                verificationStatus = verificationStatus,
                sourceName = sourceName,
                examYear = examYear,
                published = published
            )
            _statusMessage.value = if (res.isSuccess) "Subject saved to Firestore"
            else res.exceptionOrNull()?.localizedMessage ?: "Failed to save subject"
        }
    }

    fun adminAddChapter(
        subjectId: String,
        titleEn: String,
        titleHi: String,
        summaryEn: String,
        summaryHi: String,
        principleEn: String,
        procedureEn: String,
        highYieldRaw: String,
        published: Boolean,
        unitName: String = "Unit 1: Core Concepts",
        revisionNotesRaw: String = "",
        examCodes: List<String> = ALL_MLT_EXAM_CODES,
        syllabusScope: SyllabusScope = SyllabusScope.COMMON_MLT,
        verificationStatus: SyllabusVerificationStatus = SyllabusVerificationStatus.UNVERIFIED_STANDARD,
        sourceName: String = "Admin Curated Syllabus",
        sourceYear: Int = 2025
    ) {
        viewModelScope.launch {
            val points = highYieldRaw.lines().map { it.trim() }.filter { it.isNotBlank() }
            val revNotes = revisionNotesRaw.lines().map { it.trim() }.filter { it.isNotBlank() }
            val nextOrder = (allChapters.value.filter { it.subjectId == subjectId }.maxOfOrNull { it.orderIndex } ?: 0) + 1
            val res = repository.adminCreateChapter(
                subjectId = subjectId,
                titleEn = titleEn,
                titleHi = titleHi,
                summaryEn = summaryEn,
                summaryHi = summaryHi,
                principleEn = principleEn,
                procedureEn = procedureEn,
                highYieldEn = points,
                published = published,
                unitName = unitName,
                orderIndex = nextOrder,
                revisionNotesEn = revNotes,
                examCodes = examCodes,
                syllabusScope = syllabusScope,
                verificationStatus = verificationStatus,
                sourceName = sourceName,
                sourceYear = sourceYear
            )
            _statusMessage.value = if (res.isSuccess) "Chapter saved to Firestore"
            else res.exceptionOrNull()?.localizedMessage ?: "Failed to save chapter"
        }
    }

    fun adminAddTopic(
        chapterId: String,
        titleEn: String,
        titleHi: String,
        summaryEn: String,
        summaryHi: String,
        subtopicsRaw: String,
        published: Boolean = true
    ) {
        viewModelScope.launch {
            val subtopics = subtopicsRaw.lines().map { it.trim() }.filter { it.isNotBlank() }
            val res = repository.adminCreateTopic(
                chapterId = chapterId,
                titleEn = titleEn,
                titleHi = titleHi,
                summaryEn = summaryEn,
                summaryHi = summaryHi,
                orderIndex = 10,
                subtopics = subtopics,
                published = published
            )
            _statusMessage.value = if (res.isSuccess) "Topic & subtopics added to chapter"
            else res.exceptionOrNull()?.localizedMessage ?: "Failed to save topic"
        }
    }

    fun adminDeleteTopic(chapterId: String, topicId: String) {
        viewModelScope.launch {
            val res = repository.adminDeleteTopic(chapterId, topicId)
            _statusMessage.value = if (res.isSuccess) "Topic deleted"
            else res.exceptionOrNull()?.localizedMessage ?: "Failed to delete topic"
        }
    }

    fun adminAddQuestion(
        subjectId: String,
        examCode: String,
        examYear: Int,
        verificationStatus: VerificationStatus,
        sourceLabel: String,
        difficulty: DifficultyLevel,
        questionEn: String,
        questionHi: String,
        optionsEn: List<String>,
        optionsHi: List<String>,
        correctIndex: Int,
        explanationEn: String,
        explanationHi: String,
        published: Boolean
    ) {
        viewModelScope.launch {
            val res = repository.adminCreateQuestion(
                subjectId, examCode, examYear, verificationStatus, sourceLabel,
                difficulty, questionEn, questionHi, optionsEn, optionsHi,
                correctIndex, explanationEn, explanationHi, published
            )
            _statusMessage.value = if (res.isSuccess) "Question published to Question Bank"
            else res.exceptionOrNull()?.localizedMessage ?: "Failed to save question"
        }
    }

    /**
     * CSV Format per row:
     * subjectId,examCode,examYear,verificationStatus,difficulty,questionEn,questionHi,optA,optB,optC,optD,correctIndex(0-3),explanationEn,sourceLabel
     */
    fun adminImportQuestionsFromCsv(csvText: String) {
        viewModelScope.launch {
            val lines = csvText.lines().map { it.trim() }.filter { it.isNotBlank() }
            var imported = 0
            var failed = 0
            for (line in lines) {
                if (line.lowercase().startsWith("subjectid,")) continue
                val cols = parseCsvLine(line)
                if (cols.size < 13) {
                    failed++
                    continue
                }
                val res = repository.adminCreateQuestion(
                    subjectId = cols[0].ifBlank { "hematology" },
                    examCode = cols[1].ifBlank { "MP_GROUP_5" },
                    examYear = cols[2].toIntOrNull() ?: 2024,
                    verificationStatus = VerificationStatus.fromCode(cols[3]),
                    sourceLabel = cols.getOrElse(13) { "CSV Imported Bank" }.ifBlank { "CSV Imported Bank" },
                    difficulty = DifficultyLevel.fromCode(cols[4]),
                    questionEn = cols[5],
                    questionHi = cols[6].ifBlank { cols[5] },
                    optionsEn = listOf(cols[7], cols[8], cols[9], cols[10]),
                    optionsHi = listOf(cols[7], cols[8], cols[9], cols[10]),
                    correctIndex = cols[11].toIntOrNull()?.coerceIn(0, 3) ?: 0,
                    explanationEn = cols[12],
                    explanationHi = cols[12],
                    published = true
                )
                if (res.isSuccess) imported++ else failed++
            }
            _statusMessage.value = "CSV Import complete: $imported added, $failed skipped"
        }
    }

    private fun parseCsvLine(line: String): List<String> {
        val result = mutableListOf<String>()
        val current = StringBuilder()
        var inQuotes = false
        for (ch in line) {
            when {
                ch == '"' -> inQuotes = !inQuotes
                ch == ',' && !inQuotes -> {
                    result.add(current.toString().trim())
                    current.clear()
                }
                else -> current.append(ch)
            }
        }
        result.add(current.toString().trim())
        return result
    }

    fun adminAddFlashcard(
        subjectId: String,
        category: String,
        frontEn: String,
        frontHi: String,
        backEn: String,
        backHi: String,
        clinicalPearl: String
    ) {
        viewModelScope.launch {
            val res = repository.adminCreateFlashcard(
                subjectId, category, frontEn, frontHi, backEn, backHi, clinicalPearl
            )
            _statusMessage.value = if (res.isSuccess) "Flashcard added to cloud deck"
            else res.exceptionOrNull()?.localizedMessage ?: "Failed to add flashcard"
        }
    }

    fun adminAddDiagram(
        subjectId: String,
        titleEn: String,
        titleHi: String,
        category: String,
        explanationEn: String,
        explanationHi: String,
        labelsRaw: String,
        chapterId: String = "",
        topicId: String = "",
        captionEn: String = "",
        captionHi: String = ""
    ) {
        viewModelScope.launch {
            val labels = labelsRaw.lines().map { it.trim() }.filter { it.isNotBlank() }
            val res = repository.adminCreateDiagram(
                subjectId = subjectId,
                titleEn = titleEn,
                titleHi = titleHi,
                category = category,
                explanationEn = explanationEn,
                explanationHi = explanationHi,
                labels = labels,
                chapterId = chapterId,
                topicId = topicId,
                captionEn = captionEn,
                captionHi = captionHi
            )
            _statusMessage.value = if (res.isSuccess) "Topic diagram saved to Firestore"
            else res.exceptionOrNull()?.localizedMessage ?: "Failed to add diagram"
        }
    }

    fun adminDeleteItem(collection: String, docId: String) {
        viewModelScope.launch {
            val res = repository.adminDeleteDocument(collection, docId)
            _statusMessage.value = if (res.isSuccess) "Deleted successfully"
            else res.exceptionOrNull()?.localizedMessage ?: "Delete failed"
        }
    }
}
