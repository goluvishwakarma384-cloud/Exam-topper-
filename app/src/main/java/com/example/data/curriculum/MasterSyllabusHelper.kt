package com.example.data.curriculum

import com.example.data.model.ALL_MLT_EXAM_CODES
import com.example.data.model.ComparisonTableRow
import com.example.data.model.DifficultyLevel
import com.example.data.model.QuestionItem
import com.example.data.model.ReferenceRangeRow
import com.example.data.model.SyllabusChapter
import com.example.data.model.SyllabusScope
import com.example.data.model.SyllabusSubtopic
import com.example.data.model.SyllabusTopic
import com.example.data.model.SyllabusVerificationStatus
import com.example.data.model.VerificationStatus

/**
 * Concise, strongly-typed helper for constructing rich, bilingual, exam-accurate
 * MLT syllabus chapters with nested Topics -> Subtopics -> Notes, Reference Ranges,
 * Comparison Tables, Flowcharts, Examiner Points, Revision Notes, and High-Yield MCQs.
 */
internal fun masterChapter(
    id: String,
    subjectId: String,
    unitName: String,
    orderIndex: Int,
    titleEn: String,
    titleHi: String,
    summaryEn: String,
    summaryHi: String,
    principleEn: String,
    principleHi: String,
    procedureEn: String,
    procedureHi: String,
    topics: List<SyllabusTopic>,
    normalRanges: List<ReferenceRangeRow> = emptyList(),
    tableHeaders: List<String> = emptyList(),
    tableRows: List<ComparisonTableRow> = emptyList(),
    flowchartSteps: List<String> = emptyList(),
    peripheralSmearEn: String = "",
    peripheralSmearHi: String = "",
    highYieldPointsEn: List<String>,
    highYieldPointsHi: List<String>,
    revisionNotesEn: List<String>,
    revisionNotesHi: List<String>,
    examCodes: List<String> = ALL_MLT_EXAM_CODES,
    syllabusScope: SyllabusScope = SyllabusScope.COMMON_MLT,
    verificationStatus: SyllabusVerificationStatus = SyllabusVerificationStatus.UNVERIFIED_STANDARD,
    sourceName: String = "Standard Indian DMLT / BMLT Core Curriculum",
    sourceYear: Int = 2025,
    chapterMcqs: List<QuestionItem> = emptyList()
): SyllabusChapter = SyllabusChapter(
    id = id,
    subjectId = subjectId,
    unitName = unitName,
    orderIndex = orderIndex,
    titleEn = titleEn,
    titleHi = titleHi,
    summaryEn = summaryEn,
    summaryHi = summaryHi,
    principleEn = principleEn,
    principleHi = principleHi,
    procedureEn = procedureEn,
    procedureHi = procedureHi,
    normalRanges = normalRanges,
    tableHeaders = tableHeaders,
    tableRows = tableRows,
    flowchartSteps = flowchartSteps,
    peripheralSmearEn = peripheralSmearEn,
    peripheralSmearHi = peripheralSmearHi,
    highYieldPointsEn = highYieldPointsEn,
    highYieldPointsHi = highYieldPointsHi,
    topics = topics.mapIndexed { idx, t -> t.copy(chapterId = id, orderIndex = idx + 1) },
    revisionNotesEn = revisionNotesEn,
    revisionNotesHi = revisionNotesHi,
    examCodes = examCodes,
    syllabusScope = syllabusScope,
    verificationStatus = verificationStatus,
    sourceName = sourceName,
    sourceYear = sourceYear,
    chapterMcqs = chapterMcqs,
    published = true,
    isFromCloud = false
)

internal fun topicNode(
    id: String,
    titleEn: String,
    titleHi: String,
    summaryEn: String,
    summaryHi: String,
    subtopics: List<Pair<String, String>> = emptyList()
): SyllabusTopic = SyllabusTopic(
    id = id,
    titleEn = titleEn,
    titleHi = titleHi,
    summaryEn = summaryEn,
    summaryHi = summaryHi,
    subtopics = subtopics.mapIndexed { idx, (en, hi) ->
        SyllabusSubtopic(
            id = "${id}_sub_${idx + 1}",
            titleEn = en,
            titleHi = hi,
            notesEn = en,
            notesHi = hi
        )
    }
)

internal fun chapterMcq(
    id: String,
    subjectId: String,
    chapterId: String,
    qEn: String,
    qHi: String,
    optsEn: List<String>,
    optsHi: List<String> = optsEn,
    correctIndex: Int,
    expEn: String,
    expHi: String = expEn,
    examCode: String = "MP_GROUP_5"
): QuestionItem = QuestionItem(
    id = id,
    subjectId = subjectId,
    chapterId = chapterId,
    examCode = examCode,
    examYear = 2025,
    verificationStatus = VerificationStatus.PRACTICE_BANK,
    sourceLabel = "Chapter High-Yield Practice MCQ",
    difficulty = DifficultyLevel.EXAM_LEVEL,
    questionEn = qEn,
    questionHi = qHi,
    optionsEn = optsEn,
    optionsHi = optsHi,
    correctIndex = correctIndex,
    explanationEn = expEn,
    explanationHi = expHi
)
