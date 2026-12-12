package com.example.data.curriculum

import com.example.data.model.QuestionItem
import com.example.data.model.SyllabusChapter

/**
 * Unified Master Hematology Syllabus Aggregator:
 * Combines all 30 comprehensive chapters (Parts 1–3) with all 600 bilingual
 * exam-oriented practice MCQs (Parts 1–6; 20 MCQs attached to each chapter).
 *
 * Legacy chapter IDs `heme_anemias_coagulation` (Chapter 7) and
 * `heme_cbc_anticoagulants` (Chapter 25) are preserved so existing user
 * bookmarks, completion records, and PYQ links stay intact.
 */
object HematologyMasterData {

    val allMcqs: List<QuestionItem> by lazy {
        HematologyMcqPart1Data.mcqs +
            HematologyMcqPart2Data.mcqs +
            HematologyMcqPart3Data.mcqs +
            HematologyMcqPart4Data.mcqs +
            HematologyMcqPart5Data.mcqs +
            HematologyMcqPart6Data.mcqs
    }

    val mcqsByChapterId: Map<String, List<QuestionItem>> by lazy {
        allMcqs.groupBy { it.chapterId }
    }

    val chapters: List<SyllabusChapter> by lazy {
        val rawChapters = SyllabusHematologyPart1Data.chapters +
            SyllabusHematologyPart2Data.chapters +
            SyllabusHematologyPart3Data.chapters
        rawChapters.map { ch ->
            ch.copy(chapterMcqs = mcqsByChapterId[ch.id].orEmpty())
        }
    }
}
