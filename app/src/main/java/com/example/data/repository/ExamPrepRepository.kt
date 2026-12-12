package com.example.data.repository

import android.content.Context
import com.example.R
import com.example.core.BOOTSTRAP_ADMIN_EMAIL
import com.example.core.OperationType
import com.example.core.handleFirestoreError
import com.example.data.model.ALL_MLT_EXAM_CODES
import com.example.data.model.AdminRecord
import com.example.data.model.BookmarkItem
import com.example.data.model.ComparisonTableRow
import com.example.data.model.DiagramItem
import com.example.data.model.DiagramLabel
import com.example.data.model.DifficultyLevel
import com.example.data.model.ExamScore
import com.example.data.model.FirestoreChapterDoc
import com.example.data.model.FirestoreDiagramDoc
import com.example.data.model.FirestoreFlashcardDoc
import com.example.data.model.FirestoreQuestionDoc
import com.example.data.model.FirestoreSubjectDoc
import com.example.data.model.FirestoreTopicDoc
import com.example.data.model.FlashcardItem
import com.example.data.model.FlashcardProgress
import com.example.data.model.FlowchartNode
import com.example.data.model.QuestionItem
import com.example.data.model.ReferenceRangeRow
import com.example.data.model.SubjectInfo
import com.example.data.model.SyllabusChapter
import com.example.data.model.SyllabusScope
import com.example.data.model.SyllabusSubtopic
import com.example.data.model.SyllabusTopic
import com.example.data.model.SyllabusVerificationStatus
import com.example.data.model.TestAttempt
import com.example.data.model.TimetableSlot
import com.example.data.model.UserProfile
import com.example.data.model.VerificationStatus
import com.example.data.model.WrongAnswerEntry
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.auth
import com.google.firebase.firestore.DocumentSnapshot
import com.google.firebase.firestore.FieldValue
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.FirebaseFirestoreException
import com.google.firebase.firestore.snapshots
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.emitAll
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.tasks.await
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class ExamPrepRepository(
    private val db: FirebaseFirestore,
    private val auth: FirebaseAuth = Firebase.auth
) {
    constructor(context: Context) : this(
        FirebaseFirestore.getInstance(
            context.applicationContext.getString(R.string.firestore_database_id)
        )
    )

    private fun requireUserId(): String =
        auth.currentUser?.uid
            ?: throw IllegalStateException("User must be signed in with Google before accessing Firestore.")

    fun isBootstrapAdmin(): Boolean {
        val user = auth.currentUser ?: return false
        return user.isEmailVerified && user.email.equals(BOOTSTRAP_ADMIN_EMAIL, ignoreCase = true)
    }

    private fun todayString(): String =
        SimpleDateFormat("yyyy-MM-dd", Locale.US).format(Date())

    private fun <T> Flow<T>.logAndRethrow(uid: String, operation: OperationType, path: String): Flow<T> =
        catch { error ->
            val firestoreError = generateSequence(error) { it.cause }
                .filterIsInstance<FirebaseFirestoreException>()
                .firstOrNull()
            if (firestoreError == null && error is CancellationException) throw error
            val toLog = firestoreError ?: (error as? Exception)
            if (toLog != null && auth.currentUser?.uid == uid) {
                handleFirestoreError(toLog, operation, path)
            }
            throw error
        }

    // --- USER PROFILE & ADMIN STATUS ---

    suspend fun ensureUserProfile(): Result<Unit> {
        val user = auth.currentUser ?: return Result.failure(IllegalStateException("Not signed in"))
        val uid = user.uid
        val path = "users/$uid"
        return try {
            val docRef = db.collection("users").document(uid)
            val snap = docRef.get().await()
            val today = todayString()
            if (!snap.exists()) {
                val role = if (isBootstrapAdmin()) "admin" else "student"
                val payload = mapOf(
                    "userId" to uid,
                    "displayName" to (user.displayName?.take(100)?.ifBlank { "MLT Aspirant" } ?: "MLT Aspirant"),
                    "email" to user.email?.take(160),
                    "role" to role,
                    "targetExam" to "MP_GROUP_5",
                    "dailyMcqGoal" to 50L,
                    "dailyStudyMinutes" to 90L,
                    "streakDays" to 1L,
                    "lastStudyDate" to today,
                    "completedChapterIds" to emptyList<String>(),
                    "totalMcqsAnswered" to 0L,
                    "totalMcqsCorrect" to 0L,
                    "reminderEnabled" to true,
                    "reminderTime" to "08:00",
                    "createdAt" to FieldValue.serverTimestamp(),
                    "updatedAt" to FieldValue.serverTimestamp()
                ).filterValues { it != null }
                docRef.set(payload).await()
            } else {
                val lastDate = snap.getString("lastStudyDate").orEmpty()
                val currentStreak = snap.getLong("streakDays") ?: 1L
                if (lastDate != today) {
                    docRef.update(
                        mapOf(
                            "streakDays" to (currentStreak + 1L),
                            "lastStudyDate" to today,
                            "updatedAt" to FieldValue.serverTimestamp()
                        )
                    ).await()
                }
            }
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.WRITE, path)
            Result.failure(e)
        }
    }

    fun observeUserProfile(userId: String): Flow<UserProfile?> = flow {
        val path = "users/$userId"
        emitAll(
            db.collection("users").document(userId)
                .snapshots()
                .map { snap ->
                    if (snap.exists()) {
                        snap.toObject(UserProfile::class.java, DocumentSnapshot.ServerTimestampBehavior.ESTIMATE)
                    } else null
                }
                .logAndRethrow(userId, OperationType.GET, path)
        )
    }

    fun observeIsAdmin(userId: String): Flow<Boolean> = flow {
        if (isBootstrapAdmin()) {
            emit(true)
            return@flow
        }
        val path = "admins/$userId"
        emitAll(
            db.collection("admins").document(userId)
                .snapshots()
                .map { it.exists() }
                .catch { error ->
                    if (error is CancellationException) {
                        val fs = generateSequence<Throwable>(error) { it.cause }
                            .filterIsInstance<FirebaseFirestoreException>()
                            .firstOrNull()
                        if (fs == null) throw error
                    }
                    emit(false)
                }
        )
    }

    suspend fun updateUserStudySettings(
        targetExam: String? = null,
        dailyMcqGoal: Int? = null,
        dailyStudyMinutes: Int? = null,
        reminderEnabled: Boolean? = null,
        reminderTime: String? = null
    ): Result<Unit> {
        val uid = auth.currentUser?.uid ?: return Result.failure(IllegalStateException("Not signed in"))
        val path = "users/$uid"
        return try {
            val updates = mutableMapOf<String, Any>(
                "updatedAt" to FieldValue.serverTimestamp()
            )
            targetExam?.let { updates["targetExam"] = it.take(40) }
            dailyMcqGoal?.let { updates["dailyMcqGoal"] = it.coerceIn(5, 500).toLong() }
            dailyStudyMinutes?.let { updates["dailyStudyMinutes"] = it.coerceIn(10, 720).toLong() }
            reminderEnabled?.let { updates["reminderEnabled"] = it }
            reminderTime?.let { updates["reminderTime"] = it.take(16) }
            db.collection("users").document(uid).update(updates).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.UPDATE, path)
            Result.failure(e)
        }
    }

    suspend fun toggleChapterCompleted(chapterId: String, currentCompleted: List<String>): Result<Unit> {
        val uid = auth.currentUser?.uid ?: return Result.failure(IllegalStateException("Not signed in"))
        val path = "users/$uid"
        return try {
            val updated = if (chapterId in currentCompleted) {
                currentCompleted - chapterId
            } else {
                (currentCompleted + chapterId).distinct().take(1000)
            }
            db.collection("users").document(uid).update(
                mapOf(
                    "completedChapterIds" to updated,
                    "updatedAt" to FieldValue.serverTimestamp()
                )
            ).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.UPDATE, path)
            Result.failure(e)
        }
    }

    // --- BOOKMARKS ---

    fun observeBookmarks(userId: String): Flow<List<BookmarkItem>> = flow {
        val path = "users/$userId/bookmarks"
        emitAll(
            db.collection("users").document(userId).collection("bookmarks")
                .snapshots()
                .map { snap -> snap.toObjects(BookmarkItem::class.java, DocumentSnapshot.ServerTimestampBehavior.ESTIMATE) }
                .logAndRethrow(userId, OperationType.LIST, path)
        )
    }

    suspend fun toggleBookmark(
        itemId: String,
        itemType: String,
        subjectId: String,
        titleEn: String,
        titleHi: String,
        currentlyBookmarked: Boolean
    ): Result<Unit> {
        val uid = auth.currentUser?.uid ?: return Result.failure(IllegalStateException("Not signed in"))
        val safeDocId = "${itemType}_${itemId}".replace(Regex("[^a-zA-Z0-9_-]"), "_").take(120)
        val path = "users/$uid/bookmarks/$safeDocId"
        return try {
            val docRef = db.collection("users").document(uid).collection("bookmarks").document(safeDocId)
            if (currentlyBookmarked) {
                docRef.delete().await()
            } else {
                val payload = mapOf(
                    "userId" to uid,
                    "itemId" to itemId.take(128),
                    "itemType" to itemType,
                    "subjectId" to subjectId.take(64),
                    "titleEn" to titleEn.take(300).ifBlank { "Saved Item" },
                    "titleHi" to titleHi.take(300),
                    "createdAt" to FieldValue.serverTimestamp()
                )
                docRef.set(payload).await()
            }
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.WRITE, path)
            Result.failure(e)
        }
    }

    // --- WRONG ANSWER NOTEBOOK ---

    fun observeWrongAnswers(userId: String): Flow<List<WrongAnswerEntry>> = flow {
        val path = "users/$userId/wrongAnswers"
        emitAll(
            db.collection("users").document(userId).collection("wrongAnswers")
                .snapshots()
                .map { snap -> snap.toObjects(WrongAnswerEntry::class.java, DocumentSnapshot.ServerTimestampBehavior.ESTIMATE) }
                .logAndRethrow(userId, OperationType.LIST, path)
        )
    }

    suspend fun recordWrongAnswer(question: QuestionItem, selectedIndex: Int): Result<Unit> {
        val uid = auth.currentUser?.uid ?: return Result.failure(IllegalStateException("Not signed in"))
        val safeDocId = question.id.replace(Regex("[^a-zA-Z0-9_-]"), "_").take(120)
        val path = "users/$uid/wrongAnswers/$safeDocId"
        return try {
            val docRef = db.collection("users").document(uid).collection("wrongAnswers").document(safeDocId)
            val snap = docRef.get().await()
            if (snap.exists()) {
                val prevCount = (snap.getLong("wrongCount") ?: 1L).coerceAtMost(999L)
                docRef.update(
                    mapOf(
                        "selectedIndex" to selectedIndex.coerceIn(0, 3).toLong(),
                        "wrongCount" to (prevCount + 1L),
                        "mastered" to false,
                        "updatedAt" to FieldValue.serverTimestamp()
                    )
                ).await()
            } else {
                val payload = mapOf(
                    "userId" to uid,
                    "questionId" to question.id.take(128),
                    "subjectId" to question.subjectId.take(64),
                    "chapterId" to question.chapterId.take(128),
                    "questionEn" to question.questionEn.take(600),
                    "questionHi" to question.questionHi.take(600),
                    "selectedIndex" to selectedIndex.coerceIn(0, 3).toLong(),
                    "correctIndex" to question.correctIndex.coerceIn(0, 3).toLong(),
                    "wrongCount" to 1L,
                    "mastered" to false,
                    "createdAt" to FieldValue.serverTimestamp(),
                    "updatedAt" to FieldValue.serverTimestamp()
                )
                docRef.set(payload).await()
            }
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.WRITE, path)
            Result.failure(e)
        }
    }

    suspend fun markWrongAnswerMastered(docId: String, mastered: Boolean): Result<Unit> {
        val uid = auth.currentUser?.uid ?: return Result.failure(IllegalStateException("Not signed in"))
        val path = "users/$uid/wrongAnswers/$docId"
        return try {
            db.collection("users").document(uid).collection("wrongAnswers").document(docId)
                .update(
                    mapOf(
                        "mastered" to mastered,
                        "updatedAt" to FieldValue.serverTimestamp()
                    )
                ).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.UPDATE, path)
            Result.failure(e)
        }
    }

    // --- FLASHCARD SPACED REPETITION ---

    fun observeFlashcardProgress(userId: String): Flow<List<FlashcardProgress>> = flow {
        val path = "users/$userId/flashcardProgress"
        emitAll(
            db.collection("users").document(userId).collection("flashcardProgress")
                .snapshots()
                .map { snap -> snap.toObjects(FlashcardProgress::class.java, DocumentSnapshot.ServerTimestampBehavior.ESTIMATE) }
                .logAndRethrow(userId, OperationType.LIST, path)
        )
    }

    suspend fun updateFlashcardReview(cardId: String, known: Boolean, existing: FlashcardProgress?): Result<Unit> {
        val uid = auth.currentUser?.uid ?: return Result.failure(IllegalStateException("Not signed in"))
        val safeId = cardId.replace(Regex("[^a-zA-Z0-9_-]"), "_").take(120)
        val path = "users/$uid/flashcardProgress/$safeId"
        return try {
            val prevReps = existing?.repetitions ?: 0L
            val prevInterval = existing?.intervalDays ?: 0L
            val prevEase = existing?.easeFactor ?: 2.5

            val newReps: Long
            val newInterval: Long
            val newEase: Double
            val status: String
            if (known) {
                status = "known"
                newReps = (prevReps + 1L).coerceAtMost(999L)
                newInterval = when (newReps) {
                    1L -> 1L
                    2L -> 3L
                    else -> ((prevInterval.coerceAtLeast(1L)) * prevEase).toLong().coerceIn(3L, 365L)
                }
                newEase = (prevEase + 0.1).coerceIn(1.3, 3.5)
            } else {
                status = "need_revision"
                newReps = 0L
                newInterval = 0L
                newEase = (prevEase - 0.2).coerceIn(1.3, 3.5)
            }
            val nextReviewMs = System.currentTimeMillis() + (newInterval * 86_400_000L)
            val docRef = db.collection("users").document(uid).collection("flashcardProgress").document(safeId)
            val snap = docRef.get().await()
            if (snap.exists()) {
                docRef.update(
                    mapOf(
                        "status" to status,
                        "repetitions" to newReps,
                        "intervalDays" to newInterval,
                        "easeFactor" to newEase,
                        "nextReviewEpochMs" to nextReviewMs,
                        "updatedAt" to FieldValue.serverTimestamp()
                    )
                ).await()
            } else {
                docRef.set(
                    mapOf(
                        "userId" to uid,
                        "cardId" to cardId.take(128),
                        "status" to status,
                        "repetitions" to newReps,
                        "intervalDays" to newInterval,
                        "easeFactor" to newEase,
                        "nextReviewEpochMs" to nextReviewMs,
                        "createdAt" to FieldValue.serverTimestamp(),
                        "updatedAt" to FieldValue.serverTimestamp()
                    )
                ).await()
            }
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.WRITE, path)
            Result.failure(e)
        }
    }

    // --- TEST ATTEMPTS & REAL PEER EXAM SCORES ---

    fun observeTestAttempts(userId: String): Flow<List<TestAttempt>> = flow {
        val path = "users/$userId/testAttempts"
        emitAll(
            db.collection("users").document(userId).collection("testAttempts")
                .snapshots()
                .map { snap ->
                    snap.toObjects(TestAttempt::class.java, DocumentSnapshot.ServerTimestampBehavior.ESTIMATE)
                        .sortedByDescending { it.createdAt?.seconds ?: 0L }
                }
                .logAndRethrow(userId, OperationType.LIST, path)
        )
    }

    suspend fun saveTestAttempt(
        examCode: String,
        mode: String,
        totalQuestions: Int,
        attempted: Int,
        correct: Int,
        wrong: Int,
        score: Double,
        maxScore: Double,
        accuracyPercent: Double,
        negativeMarking: Double,
        durationSec: Int,
        subjectAccuracy: Map<String, Double>,
        currentTotalAnswered: Long,
        currentTotalCorrect: Long
    ): Result<Unit> {
        val uid = auth.currentUser?.uid ?: return Result.failure(IllegalStateException("Not signed in"))
        val attemptRef = db.collection("users").document(uid).collection("testAttempts").document()
        return try {
            val payload = mapOf(
                "userId" to uid,
                "examCode" to examCode.take(40),
                "mode" to mode,
                "totalQuestions" to totalQuestions.coerceIn(1, 500).toLong(),
                "attempted" to attempted.coerceIn(0, totalQuestions).toLong(),
                "correct" to correct.coerceIn(0, attempted).toLong(),
                "wrong" to wrong.coerceIn(0, attempted).toLong(),
                "score" to score.coerceIn(-500.0, 1000.0),
                "maxScore" to maxScore.coerceIn(1.0, 1000.0),
                "accuracyPercent" to accuracyPercent.coerceIn(0.0, 100.0),
                "negativeMarking" to negativeMarking.coerceIn(0.0, 2.0),
                "durationSec" to durationSec.coerceIn(0, 21600).toLong(),
                "subjectAccuracy" to subjectAccuracy,
                "createdAt" to FieldValue.serverTimestamp()
            )
            attemptRef.set(payload).await()

            // Update aggregate MCQ counters on profile
            db.collection("users").document(uid).update(
                mapOf(
                    "totalMcqsAnswered" to (currentTotalAnswered + attempted.toLong()),
                    "totalMcqsCorrect" to (currentTotalCorrect + correct.toLong()),
                    "updatedAt" to FieldValue.serverTimestamp()
                )
            ).await()

            // For Mock Tests, record anonymized score in /examScores for genuine peer rank/percentile
            if (mode == "mock") {
                val scoreDoc = db.collection("examScores").document()
                scoreDoc.set(
                    mapOf(
                        "userId" to uid,
                        "examCode" to examCode.take(40),
                        "score" to score.coerceIn(-500.0, 1000.0),
                        "maxScore" to maxScore.coerceIn(1.0, 1000.0),
                        "accuracyPercent" to accuracyPercent.coerceIn(0.0, 100.0),
                        "published" to true,
                        "createdAt" to FieldValue.serverTimestamp()
                    )
                ).await()
            }
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.CREATE, attemptRef.path)
            Result.failure(e)
        }
    }

    suspend fun fetchPeerScoresForExam(examCode: String): Result<List<ExamScore>> {
        val path = "examScores"
        return try {
            requireUserId()
            val snap = db.collection("examScores")
                .whereEqualTo("published", true)
                .whereEqualTo("examCode", examCode)
                .get()
                .await()
            Result.success(
                snap.toObjects(ExamScore::class.java, DocumentSnapshot.ServerTimestampBehavior.ESTIMATE)
            )
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.LIST, path)
            Result.failure(e)
        }
    }

    // --- PERSONAL TIMETABLE ---

    fun observeTimetable(userId: String): Flow<List<TimetableSlot>> = flow {
        val path = "users/$userId/timetable"
        emitAll(
            db.collection("users").document(userId).collection("timetable")
                .snapshots()
                .map { snap -> snap.toObjects(TimetableSlot::class.java, DocumentSnapshot.ServerTimestampBehavior.ESTIMATE) }
                .logAndRethrow(userId, OperationType.LIST, path)
        )
    }

    suspend fun addTimetableSlot(dayOfWeek: String, timeSlot: String, subjectId: String, topicTitle: String): Result<Unit> {
        val uid = auth.currentUser?.uid ?: return Result.failure(IllegalStateException("Not signed in"))
        val docRef = db.collection("users").document(uid).collection("timetable").document()
        return try {
            docRef.set(
                mapOf(
                    "userId" to uid,
                    "dayOfWeek" to dayOfWeek.trim().take(20),
                    "timeSlot" to timeSlot.trim().take(40),
                    "subjectId" to subjectId.take(64),
                    "topicTitle" to topicTitle.trim().take(160),
                    "completed" to false,
                    "createdAt" to FieldValue.serverTimestamp(),
                    "updatedAt" to FieldValue.serverTimestamp()
                )
            ).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.CREATE, docRef.path)
            Result.failure(e)
        }
    }

    suspend fun toggleTimetableCompleted(slotId: String, completed: Boolean): Result<Unit> {
        val uid = auth.currentUser?.uid ?: return Result.failure(IllegalStateException("Not signed in"))
        val path = "users/$uid/timetable/$slotId"
        return try {
            db.collection("users").document(uid).collection("timetable").document(slotId)
                .update(mapOf("completed" to completed, "updatedAt" to FieldValue.serverTimestamp()))
                .await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.UPDATE, path)
            Result.failure(e)
        }
    }

    suspend fun deleteTimetableSlot(slotId: String): Result<Unit> {
        val uid = auth.currentUser?.uid ?: return Result.failure(IllegalStateException("Not signed in"))
        val path = "users/$uid/timetable/$slotId"
        return try {
            db.collection("users").document(uid).collection("timetable").document(slotId).delete().await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.DELETE, path)
            Result.failure(e)
        }
    }

    // --- SHARED CLOUD CONTENT OBSERVERS (Matches firestore.rules published == true) ---

    fun observeCloudSubjects(userId: String): Flow<List<SubjectInfo>> = flow {
        val query = if (isBootstrapAdmin()) {
            db.collection("subjects")
        } else {
            db.collection("subjects").whereEqualTo("published", true)
        }
        emitAll(
            query.snapshots()
                .map { snap ->
                    snap.toObjects(FirestoreSubjectDoc::class.java, DocumentSnapshot.ServerTimestampBehavior.ESTIMATE)
                        .map { doc ->
                            SubjectInfo(
                                id = doc.id,
                                nameEn = doc.nameEn,
                                nameHi = doc.nameHi.ifBlank { doc.nameEn },
                                category = doc.category.ifBlank { "Core MLT" },
                                weightageHint = doc.weightageHint.ifBlank { "Cloud Curated" },
                                iconName = doc.iconName.ifBlank { "science" },
                                orderIndex = doc.orderIndex.toInt(),
                                examCodes = doc.examCodes.ifEmpty { ALL_MLT_EXAM_CODES },
                                syllabusScope = SyllabusScope.fromCode(doc.syllabusScope),
                                verificationStatus = SyllabusVerificationStatus.fromCode(doc.verificationStatus),
                                sourceName = doc.sourceName.ifBlank { "Admin Curated Syllabus" },
                                examYear = doc.examYear.toInt(),
                                published = doc.published,
                                isFromCloud = true
                            )
                        }
                        .sortedBy { it.orderIndex }
                }
                .logAndRethrow(userId, OperationType.LIST, "subjects")
        )
    }

    fun observeCloudChapters(userId: String): Flow<List<SyllabusChapter>> = flow {
        val query = if (isBootstrapAdmin()) {
            db.collection("chapters")
        } else {
            db.collection("chapters").whereEqualTo("published", true)
        }
        emitAll(
            query.snapshots()
                .map { snap ->
                    snap.toObjects(FirestoreChapterDoc::class.java, DocumentSnapshot.ServerTimestampBehavior.ESTIMATE)
                        .map { doc ->
                            SyllabusChapter(
                                id = doc.id,
                                subjectId = doc.subjectId,
                                unitName = doc.unitName.ifBlank { "Unit 1: Cloud Chapter" },
                                orderIndex = doc.orderIndex.toInt(),
                                titleEn = doc.titleEn,
                                titleHi = doc.titleHi.ifBlank { doc.titleEn },
                                summaryEn = doc.summaryEn,
                                summaryHi = doc.summaryHi.ifBlank { doc.summaryEn },
                                principleEn = doc.principleEn,
                                principleHi = doc.principleHi,
                                procedureEn = doc.procedureEn,
                                procedureHi = doc.procedureHi,
                                normalRanges = doc.normalRanges.mapNotNull { raw ->
                                    val parts = raw.split("|")
                                    val param = parts.getOrNull(0)?.trim().orEmpty()
                                    if (param.isBlank()) null
                                    else ReferenceRangeRow(
                                        parameter = param,
                                        normalRange = parts.getOrNull(1)?.trim().orEmpty(),
                                        significance = parts.getOrNull(2)?.trim().orEmpty()
                                    )
                                },
                                tableHeaders = doc.tableHeaders,
                                tableRows = doc.tableRows.mapNotNull { raw ->
                                    val parts = raw.split("|").map { it.trim() }
                                    val c1 = parts.getOrNull(0).orEmpty()
                                    if (c1.isBlank()) null
                                    else ComparisonTableRow(parts)
                                },
                                flowchartSteps = doc.flowchartSteps,
                                peripheralSmearEn = doc.peripheralSmearEn,
                                peripheralSmearHi = doc.peripheralSmearHi,
                                highYieldPointsEn = doc.highYieldPointsEn,
                                highYieldPointsHi = doc.highYieldPointsHi,
                                revisionNotesEn = doc.revisionNotesEn,
                                revisionNotesHi = doc.revisionNotesHi,
                                examCodes = doc.examCodes.ifEmpty { ALL_MLT_EXAM_CODES },
                                syllabusScope = SyllabusScope.fromCode(doc.syllabusScope),
                                verificationStatus = SyllabusVerificationStatus.fromCode(doc.verificationStatus),
                                sourceName = doc.sourceName.ifBlank { "Admin Curated MLT Syllabus" },
                                sourceYear = doc.sourceYear.toInt(),
                                published = doc.published,
                                isFromCloud = true
                            )
                        }
                        .sortedBy { it.orderIndex }
                }
                .logAndRethrow(userId, OperationType.LIST, "chapters")
        )
    }

    fun observeChapterTopics(userId: String, chapterId: String): Flow<List<SyllabusTopic>> = flow {
        val safeId = chapterId.trim()
        if (safeId.isBlank()) {
            emit(emptyList())
            return@flow
        }
        val base = db.collection("chapters").document(safeId).collection("topics")
        val query = if (isBootstrapAdmin()) base else base.whereEqualTo("published", true)
        emitAll(
            query.snapshots()
                .map { snap ->
                    snap.toObjects(FirestoreTopicDoc::class.java, DocumentSnapshot.ServerTimestampBehavior.ESTIMATE)
                        .map { doc ->
                            SyllabusTopic(
                                id = doc.id,
                                chapterId = doc.chapterId.ifBlank { safeId },
                                orderIndex = doc.orderIndex.toInt(),
                                titleEn = doc.titleEn,
                                titleHi = doc.titleHi.ifBlank { doc.titleEn },
                                summaryEn = doc.summaryEn,
                                summaryHi = doc.summaryHi.ifBlank { doc.summaryEn },
                                subtopics = doc.subtopics.mapIndexedNotNull { idx, line ->
                                    val parts = line.split("|")
                                    val tEn = parts.getOrNull(0)?.trim().orEmpty()
                                    if (tEn.isBlank()) null
                                    else {
                                        val tHi = parts.getOrNull(1)?.trim().orEmpty().ifBlank { tEn }
                                        val nEn = parts.getOrNull(2)?.trim().orEmpty().ifBlank { tEn }
                                        val nHi = parts.getOrNull(3)?.trim().orEmpty().ifBlank { tHi }
                                        SyllabusSubtopic(
                                            id = "${doc.id}_sub_${idx + 1}",
                                            titleEn = tEn,
                                            titleHi = tHi,
                                            notesEn = nEn,
                                            notesHi = nHi
                                        )
                                    }
                                },
                                published = doc.published,
                                isFromCloud = true
                            )
                        }
                        .sortedBy { it.orderIndex }
                }
                .catch { error ->
                    val fs = generateSequence<Throwable>(error) { it.cause }
                        .filterIsInstance<FirebaseFirestoreException>()
                        .firstOrNull()
                    if (fs == null && error is CancellationException) throw error
                    emit(emptyList())
                }
        )
    }

    fun observeCloudQuestions(userId: String): Flow<List<QuestionItem>> = flow {
        val query = if (isBootstrapAdmin()) {
            db.collection("questions")
        } else {
            db.collection("questions").whereEqualTo("published", true)
        }
        emitAll(
            query.snapshots()
                .map { snap ->
                    snap.toObjects(FirestoreQuestionDoc::class.java, DocumentSnapshot.ServerTimestampBehavior.ESTIMATE)
                        .mapNotNull { doc ->
                            if (doc.optionsEn.size != 4) return@mapNotNull null
                            val cleanEn = (0 until 4).map { idx ->
                                doc.optionsEn.getOrNull(idx)?.trim().orEmpty()
                                    .ifBlank { doc.optionsHi.getOrNull(idx)?.trim().orEmpty() }
                            }
                            val cleanHi = (0 until 4).map { idx ->
                                doc.optionsHi.getOrNull(idx)?.trim().orEmpty()
                                    .ifBlank { cleanEn[idx] }
                            }
                            if (cleanEn.any { it.isBlank() }) return@mapNotNull null
                            QuestionItem(
                                id = doc.id,
                                subjectId = doc.subjectId,
                                chapterId = doc.chapterId,
                                examCode = doc.examCode,
                                examYear = doc.examYear.toInt(),
                                verificationStatus = VerificationStatus.fromCode(doc.verificationStatus),
                                sourceLabel = doc.sourceLabel.ifBlank { "Admin Question Bank" },
                                difficulty = DifficultyLevel.fromCode(doc.difficulty),
                                questionEn = doc.questionEn.trim(),
                                questionHi = doc.questionHi.trim().ifBlank { doc.questionEn.trim() },
                                optionsEn = cleanEn,
                                optionsHi = cleanHi,
                                correctIndex = doc.correctIndex.toInt().coerceIn(0, 3),
                                explanationEn = doc.explanationEn.trim(),
                                explanationHi = doc.explanationHi.trim().ifBlank { doc.explanationEn.trim() },
                                optionNotesEn = doc.optionNotesEn,
                                published = doc.published,
                                isFromCloud = true
                            )
                        }
                }
                .logAndRethrow(userId, OperationType.LIST, "questions")
        )
    }

    fun observeCloudFlashcards(userId: String): Flow<List<FlashcardItem>> = flow {
        val query = if (isBootstrapAdmin()) {
            db.collection("flashcards")
        } else {
            db.collection("flashcards").whereEqualTo("published", true)
        }
        emitAll(
            query.snapshots()
                .map { snap ->
                    snap.toObjects(FirestoreFlashcardDoc::class.java, DocumentSnapshot.ServerTimestampBehavior.ESTIMATE)
                        .map { doc ->
                            FlashcardItem(
                                id = doc.id,
                                subjectId = doc.subjectId,
                                category = doc.category,
                                frontEn = doc.frontEn,
                                frontHi = doc.frontHi,
                                backEn = doc.backEn,
                                backHi = doc.backHi,
                                clinicalPearl = doc.clinicalPearl,
                                published = doc.published,
                                isFromCloud = true
                            )
                        }
                }
                .logAndRethrow(userId, OperationType.LIST, "flashcards")
        )
    }

    fun observeCloudDiagrams(userId: String): Flow<List<DiagramItem>> = flow {
        val query = if (isBootstrapAdmin()) {
            db.collection("diagrams")
        } else {
            db.collection("diagrams").whereEqualTo("published", true)
        }
        emitAll(
            query.snapshots()
                .map { snap ->
                    snap.toObjects(FirestoreDiagramDoc::class.java, DocumentSnapshot.ServerTimestampBehavior.ESTIMATE)
                        .map { doc ->
                            DiagramItem(
                                id = doc.id,
                                subjectId = doc.subjectId,
                                chapterId = doc.chapterId,
                                topicId = doc.topicId,
                                titleEn = doc.titleEn,
                                titleHi = doc.titleHi.ifBlank { doc.titleEn },
                                category = doc.category,
                                captionEn = doc.captionEn,
                                captionHi = doc.captionHi,
                                visualKey = doc.visualKey,
                                explanationEn = doc.explanationEn,
                                explanationHi = doc.explanationHi.ifBlank { doc.explanationEn },
                                flowNodes = doc.flowSteps.mapNotNull { step ->
                                    val parts = step.split("|")
                                    val title = parts.getOrNull(0)?.trim().orEmpty()
                                    if (title.isBlank()) null
                                    else FlowchartNode(
                                        title = title,
                                        subtitle = parts.getOrNull(1)?.trim().orEmpty()
                                    )
                                },
                                labels = doc.labels.mapIndexed { idx, line ->
                                    val parts = line.split("|")
                                    DiagramLabel(
                                        number = idx + 1,
                                        titleEn = parts.getOrNull(0)?.trim().orEmpty(),
                                        titleHi = parts.getOrNull(1)?.trim().orEmpty(),
                                        detailEn = parts.getOrNull(2)?.trim().orEmpty(),
                                        detailHi = parts.getOrNull(3)?.trim().orEmpty()
                                    )
                                },
                                published = doc.published,
                                isFromCloud = true
                            )
                        }
                }
                .logAndRethrow(userId, OperationType.LIST, "diagrams")
        )
    }

    // --- ADMIN CRUD OPERATIONS ---

    suspend fun adminCreateSubject(
        nameEn: String,
        nameHi: String,
        category: String,
        weightageHint: String,
        iconName: String = "science",
        orderIndex: Int = 18,
        examCodes: List<String> = ALL_MLT_EXAM_CODES,
        syllabusScope: SyllabusScope = SyllabusScope.COMMON_MLT,
        verificationStatus: SyllabusVerificationStatus = SyllabusVerificationStatus.UNVERIFIED_STANDARD,
        sourceName: String = "Admin Curated Syllabus",
        examYear: Int = 2025,
        published: Boolean = true
    ): Result<Unit> {
        val uid = auth.currentUser?.uid ?: return Result.failure(IllegalStateException("Not signed in"))
        val slug = nameEn.trim().lowercase().replace(Regex("[^a-z0-9]+"), "_").trim('_').take(48)
            .ifBlank { "subj_${System.currentTimeMillis()}" }
        val docRef = db.collection("subjects").document(slug)
        return try {
            docRef.set(
                mapOf(
                    "nameEn" to nameEn.trim().take(160),
                    "nameHi" to nameHi.trim().ifBlank { nameEn.trim() }.take(160),
                    "category" to category.trim().ifBlank { "Core MLT" }.take(40),
                    "weightageHint" to weightageHint.trim().take(100),
                    "iconName" to iconName.trim().ifBlank { "science" }.take(40),
                    "orderIndex" to orderIndex.coerceIn(0, 1000).toLong(),
                    "examCodes" to examCodes.ifEmpty { ALL_MLT_EXAM_CODES }.take(20),
                    "syllabusScope" to syllabusScope.code,
                    "verificationStatus" to verificationStatus.code,
                    "sourceName" to sourceName.trim().take(200),
                    "examYear" to examYear.coerceIn(1990, 2035).toLong(),
                    "published" to published,
                    "createdBy" to uid,
                    "createdAt" to FieldValue.serverTimestamp(),
                    "updatedAt" to FieldValue.serverTimestamp()
                )
            ).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.CREATE, docRef.path)
            Result.failure(e)
        }
    }

    suspend fun adminCreateChapter(
        subjectId: String,
        titleEn: String,
        titleHi: String,
        summaryEn: String,
        summaryHi: String,
        principleEn: String,
        procedureEn: String,
        highYieldEn: List<String>,
        published: Boolean,
        unitName: String = "Unit 1: Core Concepts",
        orderIndex: Int = 100,
        revisionNotesEn: List<String> = emptyList(),
        examCodes: List<String> = ALL_MLT_EXAM_CODES,
        syllabusScope: SyllabusScope = SyllabusScope.COMMON_MLT,
        verificationStatus: SyllabusVerificationStatus = SyllabusVerificationStatus.UNVERIFIED_STANDARD,
        sourceName: String = "Admin Curated Syllabus",
        sourceYear: Int = 2025
    ): Result<Unit> {
        val uid = auth.currentUser?.uid ?: return Result.failure(IllegalStateException("Not signed in"))
        val docRef = db.collection("chapters").document()
        return try {
            docRef.set(
                mapOf(
                    "subjectId" to subjectId.take(64),
                    "unitName" to unitName.trim().ifBlank { "Unit 1: Core Concepts" }.take(120),
                    "orderIndex" to orderIndex.coerceIn(0, 5000).toLong(),
                    "titleEn" to titleEn.trim().take(200),
                    "titleHi" to titleHi.trim().ifBlank { titleEn.trim() }.take(200),
                    "summaryEn" to summaryEn.trim().take(6000),
                    "summaryHi" to summaryHi.trim().ifBlank { summaryEn.trim() }.take(6000),
                    "principleEn" to principleEn.trim().take(3000),
                    "procedureEn" to procedureEn.trim().take(4000),
                    "highYieldPointsEn" to highYieldEn.take(40),
                    "revisionNotesEn" to revisionNotesEn.take(40),
                    "examCodes" to examCodes.ifEmpty { ALL_MLT_EXAM_CODES }.take(20),
                    "syllabusScope" to syllabusScope.code,
                    "verificationStatus" to verificationStatus.code,
                    "sourceName" to sourceName.trim().take(200),
                    "sourceYear" to sourceYear.coerceIn(1990, 2035).toLong(),
                    "published" to published,
                    "createdBy" to uid,
                    "createdAt" to FieldValue.serverTimestamp(),
                    "updatedAt" to FieldValue.serverTimestamp()
                )
            ).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.CREATE, docRef.path)
            Result.failure(e)
        }
    }

    suspend fun adminCreateTopic(
        chapterId: String,
        titleEn: String,
        titleHi: String,
        summaryEn: String,
        summaryHi: String,
        orderIndex: Int,
        subtopics: List<String>,
        published: Boolean = true
    ): Result<Unit> {
        val uid = auth.currentUser?.uid ?: return Result.failure(IllegalStateException("Not signed in"))
        val safeChapterId = chapterId.trim()
        val docRef = db.collection("chapters").document(safeChapterId).collection("topics").document()
        return try {
            docRef.set(
                mapOf(
                    "chapterId" to safeChapterId,
                    "orderIndex" to orderIndex.coerceIn(0, 500).toLong(),
                    "titleEn" to titleEn.trim().take(200),
                    "titleHi" to titleHi.trim().ifBlank { titleEn.trim() }.take(200),
                    "summaryEn" to summaryEn.trim().take(4000),
                    "summaryHi" to summaryHi.trim().ifBlank { summaryEn.trim() }.take(4000),
                    "subtopics" to subtopics.take(40),
                    "published" to published,
                    "createdBy" to uid,
                    "createdAt" to FieldValue.serverTimestamp(),
                    "updatedAt" to FieldValue.serverTimestamp()
                )
            ).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.CREATE, docRef.path)
            Result.failure(e)
        }
    }

    suspend fun adminDeleteTopic(chapterId: String, topicId: String): Result<Unit> {
        val path = "chapters/$chapterId/topics/$topicId"
        return try {
            requireUserId()
            db.collection("chapters").document(chapterId).collection("topics").document(topicId).delete().await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.DELETE, path)
            Result.failure(e)
        }
    }

    suspend fun adminDeleteDocument(collection: String, docId: String): Result<Unit> {
        val path = "$collection/$docId"
        return try {
            requireUserId()
            db.collection(collection).document(docId).delete().await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.DELETE, path)
            Result.failure(e)
        }
    }

    suspend fun adminCreateQuestion(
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
    ): Result<Unit> {
        val uid = auth.currentUser?.uid ?: return Result.failure(IllegalStateException("Not signed in"))
        val docRef = db.collection("questions").document()
        return try {
            require(optionsEn.size == 4 && optionsHi.size == 4) { "Exactly 4 options are required." }
            require(optionsEn.all { it.isNotBlank() }) { "All four options must be non-empty." }
            docRef.set(
                mapOf(
                    "subjectId" to subjectId.take(64),
                    "examCode" to examCode.take(40),
                    "examYear" to examYear.coerceIn(1990, 2035).toLong(),
                    "verificationStatus" to verificationStatus.code,
                    "sourceLabel" to sourceLabel.trim().take(200),
                    "difficulty" to difficulty.code,
                    "questionEn" to questionEn.trim().take(1000),
                    "questionHi" to questionHi.trim().ifBlank { questionEn.trim() }.take(1000),
                    "optionsEn" to optionsEn.map { it.trim() },
                    "optionsHi" to optionsHi.mapIndexed { idx, hi -> hi.trim().ifBlank { optionsEn[idx].trim() } },
                    "correctIndex" to correctIndex.coerceIn(0, 3).toLong(),
                    "explanationEn" to explanationEn.trim().take(2000),
                    "explanationHi" to explanationHi.trim().ifBlank { explanationEn.trim() }.take(2000),
                    "published" to published,
                    "createdBy" to uid,
                    "createdAt" to FieldValue.serverTimestamp(),
                    "updatedAt" to FieldValue.serverTimestamp()
                )
            ).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.CREATE, docRef.path)
            Result.failure(e)
        }
    }

    suspend fun adminCreateFlashcard(
        subjectId: String,
        category: String,
        frontEn: String,
        frontHi: String,
        backEn: String,
        backHi: String,
        clinicalPearl: String
    ): Result<Unit> {
        val uid = auth.currentUser?.uid ?: return Result.failure(IllegalStateException("Not signed in"))
        val docRef = db.collection("flashcards").document()
        return try {
            docRef.set(
                mapOf(
                    "subjectId" to subjectId.take(64),
                    "category" to category.take(60),
                    "frontEn" to frontEn.trim().take(500),
                    "frontHi" to frontHi.trim().ifBlank { frontEn.trim() }.take(500),
                    "backEn" to backEn.trim().take(1000),
                    "backHi" to backHi.trim().ifBlank { backEn.trim() }.take(1000),
                    "clinicalPearl" to clinicalPearl.trim().take(500),
                    "published" to true,
                    "createdBy" to uid,
                    "createdAt" to FieldValue.serverTimestamp(),
                    "updatedAt" to FieldValue.serverTimestamp()
                )
            ).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.CREATE, docRef.path)
            Result.failure(e)
        }
    }

    suspend fun adminCreateDiagram(
        subjectId: String,
        titleEn: String,
        titleHi: String,
        category: String,
        explanationEn: String,
        explanationHi: String,
        labels: List<String>,
        chapterId: String = "",
        topicId: String = "",
        captionEn: String = "",
        captionHi: String = "",
        visualKey: String = "",
        flowSteps: List<String> = emptyList(),
        mcqIds: List<String> = emptyList()
    ): Result<Unit> {
        val uid = auth.currentUser?.uid ?: return Result.failure(IllegalStateException("Not signed in"))
        val docRef = db.collection("diagrams").document()
        return try {
            val payload = mutableMapOf<String, Any>(
                "subjectId" to subjectId.take(64),
                "titleEn" to titleEn.trim().take(200),
                "titleHi" to titleHi.trim().ifBlank { titleEn.trim() }.take(200),
                "category" to category.trim().ifBlank { "Diagram" }.take(64),
                "explanationEn" to explanationEn.trim().take(3000),
                "explanationHi" to explanationHi.trim().ifBlank { explanationEn.trim() }.take(3000),
                "labels" to labels.take(25),
                "published" to true,
                "createdBy" to uid,
                "createdAt" to FieldValue.serverTimestamp(),
                "updatedAt" to FieldValue.serverTimestamp()
            )
            if (chapterId.isNotBlank()) payload["chapterId"] = chapterId.trim().take(128)
            if (topicId.isNotBlank()) payload["topicId"] = topicId.trim().take(128)
            if (captionEn.isNotBlank()) payload["captionEn"] = captionEn.trim().take(400)
            if (captionHi.isNotBlank()) payload["captionHi"] = captionHi.trim().take(400)
            if (visualKey.isNotBlank()) payload["visualKey"] = visualKey.trim().take(80)
            if (flowSteps.isNotEmpty()) payload["flowSteps"] = flowSteps.take(30)
            if (mcqIds.isNotEmpty()) payload["mcqIds"] = mcqIds.take(30)

            docRef.set(payload).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.CREATE, docRef.path)
            Result.failure(e)
        }
    }

    suspend fun adminFetchAllUsers(): Result<List<UserProfile>> {
        return try {
            requireUserId()
            val snap = db.collection("users").get().await()
            Result.success(snap.toObjects(UserProfile::class.java, DocumentSnapshot.ServerTimestampBehavior.ESTIMATE))
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.LIST, "users")
            Result.failure(e)
        }
    }

    suspend fun adminSetUserRole(targetUid: String, targetEmail: String, makeAdmin: Boolean): Result<Unit> {
        val actorUid = auth.currentUser?.uid ?: return Result.failure(IllegalStateException("Not signed in"))
        return try {
            if (makeAdmin) {
                db.collection("admins").document(targetUid).set(
                    mapOf(
                        "uid" to targetUid,
                        "email" to targetEmail.ifBlank { "admin@examprep.app" }.take(160),
                        "grantedBy" to actorUid,
                        "createdAt" to FieldValue.serverTimestamp()
                    )
                ).await()
            } else {
                db.collection("admins").document(targetUid).delete().await()
            }
            db.collection("users").document(targetUid).update(
                mapOf(
                    "role" to if (makeAdmin) "admin" else "student",
                    "updatedAt" to FieldValue.serverTimestamp()
                )
            ).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.WRITE, "admins/$targetUid")
            Result.failure(e)
        }
    }

    /**
     * Upserts the Hematology subject, all 30 Hematology chapters, and their nested topics/subtopics
     * into Firebase Firestore without modifying or deleting Clinical Biochemistry or any other subject.
     * Respects firestore.rules immutability (createdBy/createdAt only on create, omitted on update).
     */
    suspend fun syncHematologyMasterSyllabusToFirestore(
        subject: SubjectInfo,
        chapters: List<SyllabusChapter>,
        forceUpdate: Boolean = false
    ): Result<Int> {
        val uid = auth.currentUser?.uid
            ?: return Result.failure(IllegalStateException("Sign in as admin to sync syllabus to Firestore."))
        return try {
            val subjectRef = db.collection("subjects").document(subject.id)
            val existingSubjectSnap = subjectRef.get().await()
            val lastChapterId = chapters.lastOrNull()?.id
            if (!forceUpdate && existingSubjectSnap.exists() && !lastChapterId.isNullOrBlank()) {
                val sentinelSnap = db.collection("chapters").document(lastChapterId).get().await()
                if (sentinelSnap.exists()) {
                    return Result.success(0)
                }
            }

            // Collect existing Hematology chapter IDs so we choose set() vs update() safely.
            val existingChapterIds = db.collection("chapters")
                .whereEqualTo("subjectId", subject.id)
                .get()
                .await()
                .documents
                .map { it.id }
                .toSet()

            // Collect existing topic IDs per existing chapter.
            val existingTopicIdsByChapter = mutableMapOf<String, Set<String>>()
            for (ch in chapters) {
                if (ch.id in existingChapterIds) {
                    val topicSnap = db.collection("chapters").document(ch.id)
                        .collection("topics").get().await()
                    existingTopicIdsByChapter[ch.id] = topicSnap.documents.map { it.id }.toSet()
                }
            }

            val pendingOps = mutableListOf<(com.google.firebase.firestore.WriteBatch) -> Unit>()

            // 1. Upsert /subjects/hematology
            val subjectMutableFields = mapOf<String, Any>(
                "nameEn" to subject.nameEn.trim().take(120),
                "nameHi" to subject.nameHi.trim().ifBlank { subject.nameEn.trim() }.take(120),
                "category" to subject.category.take(40),
                "weightageHint" to subject.weightageHint.trim().take(80),
                "iconName" to subject.iconName.ifBlank { "bloodtype" }.take(40),
                "orderIndex" to subject.orderIndex.coerceIn(0, 100).toLong(),
                "examCodes" to subject.examCodes.ifEmpty { ALL_MLT_EXAM_CODES }.take(10),
                "syllabusScope" to subject.syllabusScope.code,
                "verificationStatus" to subject.verificationStatus.code,
                "sourceName" to subject.sourceName.trim().take(200),
                "examYear" to subject.examYear.coerceIn(2015, 2035).toLong(),
                "published" to subject.published,
                "updatedAt" to FieldValue.serverTimestamp()
            )
            if (existingSubjectSnap.exists()) {
                pendingOps += { b -> b.update(subjectRef, subjectMutableFields) }
            } else {
                val createMap = subjectMutableFields + mapOf(
                    "createdBy" to uid,
                    "createdAt" to FieldValue.serverTimestamp()
                )
                pendingOps += { b -> b.set(subjectRef, createMap) }
            }

            // 2. Upsert all 30 Hematology chapters & nested topics
            for (ch in chapters) {
                val chRef = db.collection("chapters").document(ch.id)
                val encodedRanges = ch.normalRanges.take(50).map { row ->
                    listOf(row.parameter, row.normalRange, row.significance)
                        .joinToString("|") { it.replace("|", "/") }
                }
                val encodedTableRows = ch.tableRows.take(50).map { row ->
                    row.allCells.joinToString("|") { it.replace("|", "/") }
                }
                val chMutableFields = mapOf<String, Any>(
                    "subjectId" to ch.subjectId.take(64),
                    "unitName" to ch.unitName.trim().take(160),
                    "orderIndex" to ch.orderIndex.coerceIn(0, 500).toLong(),
                    "titleEn" to ch.titleEn.trim().take(200),
                    "titleHi" to ch.titleHi.trim().ifBlank { ch.titleEn.trim() }.take(200),
                    "summaryEn" to ch.summaryEn.trim().take(6000),
                    "summaryHi" to ch.summaryHi.trim().ifBlank { ch.summaryEn.trim() }.take(6000),
                    "principleEn" to ch.principleEn.trim().take(3000),
                    "principleHi" to ch.principleHi.trim().ifBlank { ch.principleEn.trim() }.take(3000),
                    "procedureEn" to ch.procedureEn.trim().take(4000),
                    "procedureHi" to ch.procedureHi.trim().ifBlank { ch.procedureEn.trim() }.take(4000),
                    "peripheralSmearEn" to ch.peripheralSmearEn.trim().take(3000),
                    "peripheralSmearHi" to ch.peripheralSmearHi.trim().ifBlank { ch.peripheralSmearEn.trim() }.take(3000),
                    "normalRanges" to encodedRanges,
                    "tableHeaders" to ch.tableHeaders.take(10),
                    "tableRows" to encodedTableRows,
                    "flowchartSteps" to ch.flowchartSteps.take(30),
                    "highYieldPointsEn" to ch.highYieldPointsEn.take(40),
                    "highYieldPointsHi" to ch.highYieldPointsHi.take(40),
                    "revisionNotesEn" to ch.revisionNotesEn.take(40),
                    "revisionNotesHi" to ch.revisionNotesHi.take(40),
                    "examCodes" to ch.examCodes.ifEmpty { ALL_MLT_EXAM_CODES }.take(10),
                    "syllabusScope" to ch.syllabusScope.code,
                    "verificationStatus" to ch.verificationStatus.code,
                    "sourceName" to ch.sourceName.trim().take(200),
                    "sourceYear" to ch.sourceYear.coerceIn(2015, 2035).toLong(),
                    "published" to ch.published,
                    "updatedAt" to FieldValue.serverTimestamp()
                )
                if (ch.id in existingChapterIds) {
                    pendingOps += { b -> b.update(chRef, chMutableFields) }
                } else {
                    val createChMap = chMutableFields + mapOf(
                        "createdBy" to uid,
                        "createdAt" to FieldValue.serverTimestamp()
                    )
                    pendingOps += { b -> b.set(chRef, createChMap) }
                }

                val existingTopics = existingTopicIdsByChapter[ch.id].orEmpty()
                ch.topics.forEachIndexed { tIdx, topic ->
                    val topicId = topic.id.ifBlank { "${ch.id}_t_${tIdx + 1}" }
                    val topicRef = chRef.collection("topics").document(topicId)
                    val encodedSubtopics = topic.subtopics.take(40).map { sub ->
                        listOf(sub.titleEn, sub.titleHi, sub.notesEn, sub.notesHi)
                            .joinToString("|") { it.replace("|", "/") }
                    }
                    val topicMutableFields = mapOf<String, Any>(
                        "chapterId" to ch.id,
                        "orderIndex" to topic.orderIndex.coerceIn(0, 500).toLong(),
                        "titleEn" to topic.titleEn.trim().take(200),
                        "titleHi" to topic.titleHi.trim().ifBlank { topic.titleEn.trim() }.take(200),
                        "summaryEn" to topic.summaryEn.trim().take(4000),
                        "summaryHi" to topic.summaryHi.trim().ifBlank { topic.summaryEn.trim() }.take(4000),
                        "subtopics" to encodedSubtopics,
                        "published" to topic.published,
                        "updatedAt" to FieldValue.serverTimestamp()
                    )
                    if (topicId in existingTopics) {
                        pendingOps += { b -> b.update(topicRef, topicMutableFields) }
                    } else {
                        val createTopicMap = topicMutableFields + mapOf(
                            "createdBy" to uid,
                            "createdAt" to FieldValue.serverTimestamp()
                        )
                        pendingOps += { b -> b.set(topicRef, createTopicMap) }
                    }
                }
            }

            // Commit in safe chunks <= 350 ops per WriteBatch (Firestore limit is 500)
            for (chunk in pendingOps.chunked(350)) {
                val batch = db.batch()
                chunk.forEach { applyOp -> applyOp(batch) }
                batch.commit().await()
            }

            Result.success(chapters.size)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.WRITE, "subjects/${subject.id}")
            Result.failure(e)
        }
    }

    /**
     * Idempotently syncs all topic-linked medical diagrams into /diagrams/{diagramId} in Firestore
     * so every Subject -> Chapter -> Topic -> Notes -> Diagrams -> MCQs mapping is persisted.
     * Preserves existing documents and respects firestore.rules immutability on createdBy/createdAt.
     */
    suspend fun syncTopicDiagramsToFirestore(
        diagrams: List<DiagramItem>,
        forceUpdate: Boolean = false
    ): Result<Int> {
        val uid = auth.currentUser?.uid
            ?: return Result.failure(IllegalStateException("Sign in as admin to sync topic diagrams to Firestore."))
        return try {
            val existingDocs = db.collection("diagrams").get().await().documents
            val existingIds = existingDocs.map { it.id }.toSet()
            val allHaveTopicLinks = existingDocs.associateBy { it.id }

            val needsSync = if (forceUpdate) {
                diagrams
            } else {
                diagrams.filter { diag ->
                    val existingSnap = allHaveTopicLinks[diag.id]
                    existingSnap == null ||
                        existingSnap.getString("topicId").isNullOrBlank() ||
                        existingSnap.getString("chapterId").isNullOrBlank()
                }
            }
            if (needsSync.isEmpty()) {
                return Result.success(0)
            }

            val pendingOps = mutableListOf<(com.google.firebase.firestore.WriteBatch) -> Unit>()
            for (diag in needsSync) {
                val docRef = db.collection("diagrams").document(diag.id)
                val encodedLabels = diag.labels.take(25).map { lbl ->
                    listOf(lbl.titleEn, lbl.titleHi, lbl.detailEn, lbl.detailHi)
                        .joinToString("|") { it.replace("|", "/") }
                }
                val encodedFlowSteps = diag.flowNodes.take(30).map { node ->
                    listOf(node.title, node.subtitle)
                        .joinToString("|") { it.replace("|", "/") }
                }
                val encodedMcqIds = diag.diagramMcqs.take(30).map { it.id }
                val mutableFields = mutableMapOf<String, Any>(
                    "subjectId" to diag.subjectId.take(64),
                    "chapterId" to diag.chapterId.take(128),
                    "topicId" to diag.topicId.take(128),
                    "titleEn" to diag.titleEn.trim().take(200),
                    "titleHi" to diag.titleHi.trim().ifBlank { diag.titleEn.trim() }.take(200),
                    "category" to diag.category.trim().ifBlank { "Diagram" }.take(64),
                    "captionEn" to diag.captionEn.trim().take(400),
                    "captionHi" to diag.captionHi.trim().take(400),
                    "visualKey" to diag.visualKey.trim().take(80),
                    "explanationEn" to diag.explanationEn.trim().take(3000),
                    "explanationHi" to diag.explanationHi.trim().ifBlank { diag.explanationEn.trim() }.take(3000),
                    "labels" to encodedLabels,
                    "flowSteps" to encodedFlowSteps,
                    "mcqIds" to encodedMcqIds,
                    "published" to diag.published,
                    "updatedAt" to FieldValue.serverTimestamp()
                )
                if (diag.id in existingIds) {
                    pendingOps += { b -> b.update(docRef, mutableFields) }
                } else {
                    val createFields = mutableFields + mapOf(
                        "createdBy" to uid,
                        "createdAt" to FieldValue.serverTimestamp()
                    )
                    pendingOps += { b -> b.set(docRef, createFields) }
                }
            }

            for (chunk in pendingOps.chunked(350)) {
                val batch = db.batch()
                chunk.forEach { applyOp -> applyOp(batch) }
                batch.commit().await()
            }

            Result.success(needsSync.size)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.WRITE, "diagrams")
            Result.failure(e)
        }
    }
}
