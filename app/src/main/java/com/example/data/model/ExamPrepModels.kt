package com.example.data.model

import androidx.annotation.DrawableRes
import androidx.annotation.Keep
import com.google.firebase.Timestamp
import com.google.firebase.firestore.DocumentId
import com.google.firebase.firestore.IgnoreExtraProperties
import com.google.firebase.firestore.ServerTimestamp

enum class LanguageMode(val label: String) {
    BILINGUAL("EN + हिं"),
    ENGLISH("English"),
    HINDI("हिंदी")
}

enum class ThemeMode(val label: String) {
    LIGHT("Light"),
    DARK("Dark"),
    SYSTEM("System")
}

enum class VerificationStatus(val code: String, val labelEn: String, val labelHi: String) {
    VERIFIED_PYQ("verified_pyq", "Verified Official PYQ", "सत्यापित आधिकारिक PYQ"),
    MEMORY_BASED("memory_based", "Memory-Based / Exam Pattern", "स्मृति-आधारित / परीक्षा पैटर्न"),
    PRACTICE_BANK("practice_bank", "Practice Question Bank", "अभ्यास प्रश्न बैंक");

    companion object {
        fun fromCode(raw: String?): VerificationStatus =
            entries.firstOrNull { it.code.equals(raw, ignoreCase = true) } ?: PRACTICE_BANK
    }
}

enum class DifficultyLevel(val code: String, val labelEn: String, val labelHi: String) {
    EASY("easy", "Easy", "सरल"),
    MODERATE("moderate", "Moderate", "मध्यम"),
    HARD("hard", "Hard", "कठिन"),
    EXAM_LEVEL("exam_level", "Exam Level", "परीक्षा स्तर");

    companion object {
        fun fromCode(raw: String?): DifficultyLevel =
            entries.firstOrNull { it.code.equals(raw, ignoreCase = true) } ?: MODERATE
    }
}

data class ExamProfile(
    val code: String,
    val nameEn: String,
    val nameHi: String,
    val defaultNegativeMarking: Double,
    val totalMarks: Int,
    val durationMinutes: Int,
    val subtitle: String
)

val INDIAN_MLT_EXAMS = listOf(
    ExamProfile("MP_GROUP_5", "MP Group 5 Lab Technician", "MP ग्रुप 5 लैब टेक्नीशियन", 0.0, 100, 120, "MPESB • 75 Tech + 25 Non-Tech • No Negative"),
    ExamProfile("AIIMS_CRE", "AIIMS CRE Lab Technician", "AIIMS CRE लैब टेक्नीशियन", 0.33, 100, 90, "AIIMS • 1/3 Negative Marking • Clinical Focus"),
    ExamProfile("RRB_LAB_TECH", "RRB Lab Technician", "RRB लैब टेक्नीशियन", 0.33, 100, 90, "Railways • 70 Prof + 30 Gen • 1/3 Negative"),
    ExamProfile("ESIC_MLT", "ESIC Lab Technician", "ESIC लैब टेक्नीशियन", 0.25, 125, 120, "ESIC • 0.25 Negative • Diagnostic Heavy"),
    ExamProfile("NHM_STATE", "NHM & State Lab Tech", "NHM एवं राज्य लैब टेक्नीशियन", 0.0, 100, 120, "NHM / State Govt • Practical & Public Health")
)

enum class SyllabusScope(val code: String, val labelEn: String, val labelHi: String) {
    COMMON_MLT("common_mlt", "Common Lab Tech Syllabus", "सामान्य लैब टेक्नीशियन पाठ्यक्रम"),
    EXAM_SPECIFIC("exam_specific", "Exam-Specific Topic", "परीक्षा-विशिष्ट विषय"),
    GENERAL_APTITUDE("general_aptitude", "General Aptitude Section", "सामान्य योग्यता अनुभाग");

    companion object {
        fun fromCode(raw: String?): SyllabusScope =
            entries.firstOrNull { it.code.equals(raw, ignoreCase = true) } ?: COMMON_MLT
    }
}

enum class SyllabusVerificationStatus(val code: String, val labelEn: String, val labelHi: String) {
    OFFICIAL_VERIFIED(
        "official_verified",
        "Verified Official Notification",
        "आधिकारिक अधिसूचना से सत्यापित"
    ),
    UNVERIFIED_STANDARD(
        "unverified_standard",
        "Standard MLT Curriculum (Not Officially Verified)",
        "मानक MLT पाठ्यक्रम (आधिकारिक सत्यापन लंबित)"
    );

    companion object {
        fun fromCode(raw: String?): SyllabusVerificationStatus =
            entries.firstOrNull { it.code.equals(raw, ignoreCase = true) } ?: UNVERIFIED_STANDARD
    }
}

val ALL_MLT_EXAM_CODES: List<String> = INDIAN_MLT_EXAMS.map { it.code }

data class SubjectInfo(
    val id: String,
    val nameEn: String,
    val nameHi: String,
    val category: String, // "Core MLT" or "Non-Technical"
    val weightageHint: String,
    val iconName: String,
    val orderIndex: Int = 0,
    val examCodes: List<String> = ALL_MLT_EXAM_CODES,
    val syllabusScope: SyllabusScope = if (category == "Non-Technical") SyllabusScope.GENERAL_APTITUDE else SyllabusScope.COMMON_MLT,
    val verificationStatus: SyllabusVerificationStatus = SyllabusVerificationStatus.UNVERIFIED_STANDARD,
    val sourceName: String = "Standard Indian DMLT / BMLT Exam Curriculum",
    val examYear: Int = 2025,
    val published: Boolean = true,
    val isFromCloud: Boolean = false
)

data class ReferenceRangeRow(
    val parameter: String,
    val normalRange: String,
    val significance: String
)

data class ComparisonTableRow(
    val col1: String,
    val col2: String,
    val col3: String,
    val extraCols: List<String> = emptyList()
) {
    constructor(cells: List<String>) : this(
        col1 = cells.getOrElse(0) { "" },
        col2 = cells.getOrElse(1) { "" },
        col3 = cells.getOrElse(2) { "" },
        extraCols = if (cells.size > 3) cells.drop(3) else emptyList()
    )

    val allCells: List<String>
        get() = listOf(col1, col2, col3) + extraCols
}

data class SyllabusSubtopic(
    val id: String,
    val titleEn: String,
    val titleHi: String,
    val notesEn: String = "",
    val notesHi: String = ""
)

data class SyllabusTopic(
    val id: String,
    val chapterId: String = "",
    val titleEn: String,
    val titleHi: String,
    val summaryEn: String = "",
    val summaryHi: String = "",
    val subtopics: List<SyllabusSubtopic> = emptyList(),
    val orderIndex: Int = 0,
    val published: Boolean = true,
    val isFromCloud: Boolean = false
)

data class SyllabusChapter(
    val id: String,
    val subjectId: String,
    val titleEn: String,
    val titleHi: String,
    val summaryEn: String,
    val summaryHi: String,
    val principleEn: String = "",
    val principleHi: String = "",
    val procedureEn: String = "",
    val procedureHi: String = "",
    val normalRanges: List<ReferenceRangeRow> = emptyList(),
    val tableHeaders: List<String> = emptyList(),
    val tableRows: List<ComparisonTableRow> = emptyList(),
    val flowchartSteps: List<String> = emptyList(),
    val peripheralSmearEn: String = "",
    val peripheralSmearHi: String = "",
    val highYieldPointsEn: List<String> = emptyList(),
    val highYieldPointsHi: List<String> = emptyList(),
    val unitName: String = "",
    val orderIndex: Int = 0,
    val topics: List<SyllabusTopic> = emptyList(),
    val revisionNotesEn: List<String> = emptyList(),
    val revisionNotesHi: List<String> = emptyList(),
    val examCodes: List<String> = ALL_MLT_EXAM_CODES,
    val syllabusScope: SyllabusScope = SyllabusScope.COMMON_MLT,
    val verificationStatus: SyllabusVerificationStatus = SyllabusVerificationStatus.UNVERIFIED_STANDARD,
    val sourceName: String = "Standard Indian DMLT / BMLT Core Curriculum",
    val sourceYear: Int = 2025,
    val chapterMcqs: List<QuestionItem> = emptyList(),
    val published: Boolean = true,
    val isFromCloud: Boolean = false
) {
    fun matchesExam(examFilter: String): Boolean =
        examFilter.equals("ALL", ignoreCase = true) || examCodes.any { it.equals(examFilter, ignoreCase = true) }

    fun matchesSearch(query: String): Boolean {
        val q = query.trim()
        if (q.isEmpty()) return true
        return titleEn.contains(q, ignoreCase = true) ||
            titleHi.contains(q, ignoreCase = true) ||
            unitName.contains(q, ignoreCase = true) ||
            summaryEn.contains(q, ignoreCase = true) ||
            summaryHi.contains(q, ignoreCase = true) ||
            peripheralSmearEn.contains(q, ignoreCase = true) ||
            peripheralSmearHi.contains(q, ignoreCase = true) ||
            highYieldPointsEn.any { it.contains(q, ignoreCase = true) } ||
            topics.any { t ->
                t.titleEn.contains(q, ignoreCase = true) ||
                    t.titleHi.contains(q, ignoreCase = true) ||
                    t.summaryEn.contains(q, ignoreCase = true) ||
                    t.subtopics.any { st ->
                        st.titleEn.contains(q, ignoreCase = true) ||
                            st.titleHi.contains(q, ignoreCase = true) ||
                            st.notesEn.contains(q, ignoreCase = true)
                    }
            }
    }
}

data class QuestionItem(
    val id: String,
    val subjectId: String,
    val chapterId: String = "",
    val examCode: String = "MP_GROUP_5",
    val examYear: Int = 2024,
    val verificationStatus: VerificationStatus = VerificationStatus.PRACTICE_BANK,
    val sourceLabel: String = "EXAMprep Curated Practice Bank",
    val difficulty: DifficultyLevel = DifficultyLevel.MODERATE,
    val questionEn: String,
    val questionHi: String,
    val optionsEn: List<String>,
    val optionsHi: List<String>,
    val correctIndex: Int,
    val explanationEn: String,
    val explanationHi: String,
    val optionNotesEn: List<String> = emptyList(),
    val published: Boolean = true,
    val isFromCloud: Boolean = false
) {
    fun optionText(index: Int, languageMode: LanguageMode): String {
        val rawEn = optionsEn.getOrNull(index)?.trim().orEmpty()
        val rawHi = optionsHi.getOrNull(index)?.trim().orEmpty()
        val safeEn = rawEn.ifBlank { rawHi }
        val safeHi = rawHi.ifBlank { rawEn }
        val resolved = when (languageMode) {
            LanguageMode.ENGLISH -> safeEn
            LanguageMode.HINDI -> safeHi
            LanguageMode.BILINGUAL -> if (safeHi.isBlank() || safeHi == safeEn) safeEn else "$safeEn\n$safeHi"
        }
        val letter = ('A' + index.coerceIn(0, 3))
        return resolved.ifBlank { "Option $letter" }
    }

    fun hasCompleteOptions(): Boolean =
        optionsEn.size == 4 &&
            (0 until 4).all { idx ->
                optionsEn.getOrNull(idx)?.isNotBlank() == true ||
                    optionsHi.getOrNull(idx)?.isNotBlank() == true
            }
}

data class FlashcardItem(
    val id: String,
    val subjectId: String,
    val category: String,
    val frontEn: String,
    val frontHi: String,
    val backEn: String,
    val backHi: String,
    val clinicalPearl: String = "",
    val published: Boolean = true,
    val isFromCloud: Boolean = false
)

data class DiagramLabel(
    val number: Int,
    val titleEn: String,
    val titleHi: String,
    val detailEn: String,
    val detailHi: String
)

data class FlowchartNode(
    val title: String,
    val subtitle: String = "",
    val accentHex: Long = 0xFF0B57A4
)

data class DiagramItem(
    val id: String,
    val subjectId: String,
    val chapterId: String = "",
    val topicId: String = "",
    val titleEn: String,
    val titleHi: String,
    val category: String,
    val captionEn: String = "",
    val captionHi: String = "",
    @DrawableRes val illustrationRes: Int? = null,
    val visualKey: String = "",
    val explanationEn: String,
    val explanationHi: String,
    val flowNodes: List<FlowchartNode> = emptyList(),
    val labels: List<DiagramLabel> = emptyList(),
    val diagramMcqs: List<QuestionItem> = emptyList(),
    val published: Boolean = true,
    val isFromCloud: Boolean = false
)

// --- FIRESTORE DATA MODELS (All @Keep, @IgnoreExtraProperties, defaults, no is-prefixed Booleans) ---

@Keep
@IgnoreExtraProperties
data class UserProfile(
    @DocumentId val id: String = "",
    val userId: String = "",
    val displayName: String = "",
    val email: String = "",
    val role: String = "student",
    val targetExam: String = "MP_GROUP_5",
    val dailyMcqGoal: Long = 50L,
    val dailyStudyMinutes: Long = 90L,
    val streakDays: Long = 1L,
    val lastStudyDate: String = "",
    val completedChapterIds: List<String> = emptyList(),
    val totalMcqsAnswered: Long = 0L,
    val totalMcqsCorrect: Long = 0L,
    val reminderEnabled: Boolean = true,
    val reminderTime: String = "08:00",
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null
)

@Keep
@IgnoreExtraProperties
data class AdminRecord(
    @DocumentId val id: String = "",
    val uid: String = "",
    val email: String = "",
    val grantedBy: String = "",
    @ServerTimestamp val createdAt: Timestamp? = null
)

@Keep
@IgnoreExtraProperties
data class BookmarkItem(
    @DocumentId val id: String = "",
    val userId: String = "",
    val itemId: String = "",
    val itemType: String = "mcq",
    val subjectId: String = "",
    val titleEn: String = "",
    val titleHi: String = "",
    @ServerTimestamp val createdAt: Timestamp? = null
)

@Keep
@IgnoreExtraProperties
data class WrongAnswerEntry(
    @DocumentId val id: String = "",
    val userId: String = "",
    val questionId: String = "",
    val subjectId: String = "",
    val chapterId: String = "",
    val questionEn: String = "",
    val questionHi: String = "",
    val selectedIndex: Long = 0L,
    val correctIndex: Long = 0L,
    val wrongCount: Long = 1L,
    val mastered: Boolean = false,
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null
)

@Keep
@IgnoreExtraProperties
data class FlashcardProgress(
    @DocumentId val id: String = "",
    val userId: String = "",
    val cardId: String = "",
    val status: String = "need_revision",
    val repetitions: Long = 0L,
    val intervalDays: Long = 1L,
    val easeFactor: Double = 2.5,
    val nextReviewEpochMs: Long = 0L,
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null
)

@Keep
@IgnoreExtraProperties
data class TestAttempt(
    @DocumentId val id: String = "",
    val userId: String = "",
    val examCode: String = "MP_GROUP_5",
    val mode: String = "practice",
    val totalQuestions: Long = 0L,
    val attempted: Long = 0L,
    val correct: Long = 0L,
    val wrong: Long = 0L,
    val score: Double = 0.0,
    val maxScore: Double = 0.0,
    val accuracyPercent: Double = 0.0,
    val negativeMarking: Double = 0.0,
    val durationSec: Long = 0L,
    val subjectAccuracy: Map<String, Double> = emptyMap(),
    @ServerTimestamp val createdAt: Timestamp? = null
)

@Keep
@IgnoreExtraProperties
data class TimetableSlot(
    @DocumentId val id: String = "",
    val userId: String = "",
    val dayOfWeek: String = "Monday",
    val timeSlot: String = "07:00 - 08:30",
    val subjectId: String = "hematology",
    val topicTitle: String = "",
    val completed: Boolean = false,
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null
)

@Keep
@IgnoreExtraProperties
data class ExamScore(
    @DocumentId val id: String = "",
    val userId: String = "",
    val examCode: String = "MP_GROUP_5",
    val score: Double = 0.0,
    val maxScore: Double = 100.0,
    val accuracyPercent: Double = 0.0,
    val published: Boolean = true,
    @ServerTimestamp val createdAt: Timestamp? = null
)

@Keep
@IgnoreExtraProperties
data class FirestoreSubjectDoc(
    @DocumentId val id: String = "",
    val nameEn: String = "",
    val nameHi: String = "",
    val category: String = "Core MLT",
    val weightageHint: String = "",
    val iconName: String = "science",
    val orderIndex: Long = 0L,
    val examCodes: List<String> = emptyList(),
    val syllabusScope: String = "common_mlt",
    val verificationStatus: String = "unverified_standard",
    val sourceName: String = "",
    val examYear: Long = 2025L,
    val published: Boolean = true,
    val createdBy: String = "",
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null
)

@Keep
@IgnoreExtraProperties
data class FirestoreChapterDoc(
    @DocumentId val id: String = "",
    val subjectId: String = "",
    val unitName: String = "",
    val orderIndex: Long = 0L,
    val titleEn: String = "",
    val titleHi: String = "",
    val summaryEn: String = "",
    val summaryHi: String = "",
    val principleEn: String = "",
    val principleHi: String = "",
    val procedureEn: String = "",
    val procedureHi: String = "",
    val normalRanges: List<String> = emptyList(),
    val tableHeaders: List<String> = emptyList(),
    val tableRows: List<String> = emptyList(),
    val flowchartSteps: List<String> = emptyList(),
    val peripheralSmearEn: String = "",
    val peripheralSmearHi: String = "",
    val highYieldPointsEn: List<String> = emptyList(),
    val highYieldPointsHi: List<String> = emptyList(),
    val revisionNotesEn: List<String> = emptyList(),
    val revisionNotesHi: List<String> = emptyList(),
    val examCodes: List<String> = emptyList(),
    val syllabusScope: String = "common_mlt",
    val verificationStatus: String = "unverified_standard",
    val sourceName: String = "",
    val sourceYear: Long = 2025L,
    val pdfNotesUrl: String = "",
    val published: Boolean = true,
    val createdBy: String = "",
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null
)

@Keep
@IgnoreExtraProperties
data class FirestoreTopicDoc(
    @DocumentId val id: String = "",
    val chapterId: String = "",
    val orderIndex: Long = 0L,
    val titleEn: String = "",
    val titleHi: String = "",
    val summaryEn: String = "",
    val summaryHi: String = "",
    val subtopics: List<String> = emptyList(), // Encoded as "titleEn|titleHi|notesEn|notesHi"
    val published: Boolean = true,
    val createdBy: String = "",
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null
)

@Keep
@IgnoreExtraProperties
data class FirestoreQuestionDoc(
    @DocumentId val id: String = "",
    val subjectId: String = "",
    val chapterId: String = "",
    val examCode: String = "MP_GROUP_5",
    val examYear: Long = 2024L,
    val verificationStatus: String = "practice_bank",
    val sourceLabel: String = "",
    val difficulty: String = "moderate",
    val questionEn: String = "",
    val questionHi: String = "",
    val optionsEn: List<String> = emptyList(),
    val optionsHi: List<String> = emptyList(),
    val correctIndex: Long = 0L,
    val explanationEn: String = "",
    val explanationHi: String = "",
    val optionNotesEn: List<String> = emptyList(),
    val published: Boolean = true,
    val createdBy: String = "",
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null
)

@Keep
@IgnoreExtraProperties
data class FirestoreFlashcardDoc(
    @DocumentId val id: String = "",
    val subjectId: String = "",
    val category: String = "",
    val frontEn: String = "",
    val frontHi: String = "",
    val backEn: String = "",
    val backHi: String = "",
    val clinicalPearl: String = "",
    val published: Boolean = true,
    val createdBy: String = "",
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null
)

@Keep
@IgnoreExtraProperties
data class FirestoreDiagramDoc(
    @DocumentId val id: String = "",
    val subjectId: String = "",
    val chapterId: String = "",
    val topicId: String = "",
    val titleEn: String = "",
    val titleHi: String = "",
    val category: String = "",
    val captionEn: String = "",
    val captionHi: String = "",
    val visualKey: String = "",
    val explanationEn: String = "",
    val explanationHi: String = "",
    val labels: List<String> = emptyList(),
    val flowSteps: List<String> = emptyList(),
    val mcqIds: List<String> = emptyList(),
    val published: Boolean = true,
    val createdBy: String = "",
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null
)

sealed interface UiState<out T> {
    data object Loading : UiState<Nothing>
    data class Success<T>(val data: T) : UiState<T>
    data class Error(val message: String) : UiState<Nothing>
}
