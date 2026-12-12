package com.example.ui.screens

import android.widget.Toast
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Biotech
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.BookmarkBorder
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.FlashOn
import androidx.compose.material.icons.filled.PictureAsPdf
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material.icons.filled.RadioButtonUnchecked
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.core.PdfNotesExporter
import com.example.data.curriculum.SyllabusSeedData
import com.example.data.model.FlowchartNode
import com.example.data.model.QuestionItem
import com.example.data.model.SyllabusTopic
import com.example.ui.components.BilingualHeading
import com.example.ui.components.EmbeddedTopicDiagramSection
import com.example.ui.components.InteractiveFlowchartView
import com.example.ui.components.McqOptionCard
import com.example.ui.components.McqOptionVisualState
import com.example.ui.components.bilingualLabel
import com.example.ui.theme.StatusOnSuccessContainer
import com.example.ui.theme.StatusOnWarningContainer
import com.example.ui.theme.StatusSuccessContainer
import com.example.ui.theme.StatusWarning
import com.example.ui.theme.StatusWarningContainer
import com.example.viewmodel.ExamPrepViewModel

/**
 * Dedicated Topic Detail Screen implementing the structured A–L Medical Exam Study Layout:
 * A. Topic Introduction
 * B. Definition
 * C. Principle
 * D. Detailed Notes in Hindi and English
 * E. Relevant Labeled Diagram (with zoom, full-screen viewer, caption & flowchart)
 * F. Diagram Explanation & Numbered Labels
 * G. Important Tables
 * H. Laboratory Procedure (& Peripheral Smear Findings where applicable)
 * I. Normal Reference Values (where applicable)
 * J. High-Yield Examiner Points
 * K. Topic-wise MCQs (Diagram-based MCQs + Chapter/Topic MCQs)
 * L. Quick Revision Notes
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TopicDetailScreen(
    chapterId: String,
    topicId: String,
    viewModel: ExamPrepViewModel,
    onBack: () -> Unit,
    onAskAiTutor: (String) -> Unit,
    onGenerateAiMcqs: (String, String) -> Unit
) {
    val context = LocalContext.current
    val langMode by viewModel.languageMode.collectAsStateWithLifecycle()
    val allSubjects by viewModel.allSubjects.collectAsStateWithLifecycle()
    val allChapters by viewModel.allChapters.collectAsStateWithLifecycle()
    val allDiagrams by viewModel.allDiagrams.collectAsStateWithLifecycle()
    val allQuestions by viewModel.allQuestions.collectAsStateWithLifecycle()
    val profile by viewModel.userProfile.collectAsStateWithLifecycle()
    val bookmarks by viewModel.bookmarks.collectAsStateWithLifecycle()
    val cloudTopics by remember(chapterId) {
        viewModel.observeCloudTopicsForChapter(chapterId)
    }.collectAsStateWithLifecycle(initialValue = emptyList())

    val chapter = allChapters.firstOrNull { it.id == chapterId }
    if (chapter == null) {
        Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Text("Topic chapter not found")
        }
        return
    }

    val mergedTopics = remember(chapter.topics, cloudTopics) {
        val byId = LinkedHashMap<String, SyllabusTopic>()
        chapter.topics.forEach { byId[it.id] = it }
        cloudTopics.forEach { byId[it.id] = it }
        byId.values.sortedBy { it.orderIndex }
    }
    val topic = mergedTopics.firstOrNull { it.id == topicId } ?: mergedTopics.firstOrNull()
    val subject = remember(allSubjects, chapter.subjectId) {
        allSubjects.firstOrNull { it.id == chapter.subjectId }
            ?: SyllabusSeedData.subjectById(chapter.subjectId)
    }

    // Strict 1-to-1 topic-linked diagrams (no unrelated diagrams, zero duplicates)
    val topicDiagrams = remember(allDiagrams, chapter.id, topic?.id) {
        val resolvedTopicId = topic?.id.orEmpty()
        allDiagrams
            .filter { it.chapterId == chapter.id && it.topicId == resolvedTopicId }
            .distinctBy { it.id }
    }

    // Combine diagram-based MCQs first + chapter/topic MCQs (deduplicated)
    val topicMcqs = remember(topicDiagrams, chapter.id, chapter.chapterMcqs, allQuestions) {
        val map = LinkedHashMap<String, QuestionItem>()
        topicDiagrams.forEach { diag ->
            diag.diagramMcqs.forEach { q -> map[q.id] = q }
        }
        chapter.chapterMcqs.forEach { q -> map[q.id] = q }
        allQuestions.filter { it.chapterId == chapter.id }.forEach { q -> map[q.id] = q }
        map.values.toList()
    }

    val selectedMcqAnswers = remember(chapterId, topicId) { mutableStateMapOf<String, Int>() }
    var selectedMcqPage by remember(chapterId, topicId) { mutableIntStateOf(0) }

    val isCompleted = chapter.id in profile?.completedChapterIds.orEmpty()
    val topicBookmarkKey = "${chapter.id}::${topic?.id.orEmpty()}"
    val isTopicBookmarked = bookmarks.any { it.itemId == topicBookmarkKey && it.itemType == "topic" }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(subject.nameEn, style = MaterialTheme.typography.titleSmall, maxLines = 1)
                        Text(
                            chapter.titleEn,
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            maxLines = 1
                        )
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onBack, modifier = Modifier.testTag("topic_detail_back_btn")) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                },
                actions = {
                    IconButton(
                        onClick = {
                            if (topic != null) {
                                viewModel.toggleBookmark(
                                    itemId = topicBookmarkKey,
                                    itemType = "topic",
                                    subjectId = chapter.subjectId,
                                    titleEn = topic.titleEn,
                                    titleHi = topic.titleHi
                                )
                            }
                        },
                        modifier = Modifier.testTag("topic_bookmark_btn")
                    ) {
                        Icon(
                            imageVector = if (isTopicBookmarked) Icons.Filled.Bookmark else Icons.Filled.BookmarkBorder,
                            contentDescription = "Bookmark Topic",
                            tint = MaterialTheme.colorScheme.primary
                        )
                    }
                }
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .testTag("topic_detail_list"),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // ===== A. TOPIC INTRODUCTION =====
            item {
                Card(
                    modifier = Modifier.fillMaxWidth().testTag("topic_section_a_intro"),
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.45f)),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.25f))
                ) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text(
                            text = "A. Topic Introduction • विषय परिचय",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.primary,
                            fontWeight = FontWeight.Bold
                        )
                        BilingualHeading(
                            en = topic?.titleEn ?: chapter.titleEn,
                            hi = topic?.titleHi ?: chapter.titleHi,
                            mode = langMode,
                            maxLines = 4
                        )
                        Text(
                            text = "${subject.nameEn} › ${chapter.titleEn}",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.secondary,
                            fontWeight = FontWeight.SemiBold
                        )
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            Button(
                                onClick = { viewModel.toggleChapterCompleted(chapter.id) },
                                modifier = Modifier.weight(1f)
                            ) {
                                Icon(
                                    if (isCompleted) Icons.Filled.CheckCircle else Icons.Filled.RadioButtonUnchecked,
                                    contentDescription = null,
                                    modifier = Modifier.size(18.dp)
                                )
                                Spacer(Modifier.width(6.dp))
                                Text(if (isCompleted) "Chapter Done" else "Mark Complete")
                            }
                            OutlinedButton(
                                onClick = {
                                    val res = PdfNotesExporter.exportChapterPdf(context, subject, chapter, langMode, true)
                                    res.onSuccess { PdfNotesExporter.shareOrOpenPdf(context, it) }
                                        .onFailure { Toast.makeText(context, "PDF export failed", Toast.LENGTH_SHORT).show() }
                                },
                                modifier = Modifier.weight(1f)
                            ) {
                                Icon(Icons.Filled.PictureAsPdf, contentDescription = null, modifier = Modifier.size(18.dp))
                                Spacer(Modifier.width(6.dp))
                                Text("1-Page PDF")
                            }
                        }
                    }
                }
            }

            // ===== B. DEFINITION =====
            item {
                val defEn = topic?.summaryEn?.ifBlank { chapter.summaryEn } ?: chapter.summaryEn
                val defHi = topic?.summaryHi?.ifBlank { chapter.summaryHi } ?: chapter.summaryHi
                TopicSectionCard(
                    heading = "B. Definition • परिभाषा",
                    body = bilingualLabel(defEn, defHi, langMode),
                    modifier = Modifier.testTag("topic_section_b_definition")
                )
            }

            // ===== C. PRINCIPLE =====
            if (chapter.principleEn.isNotBlank()) {
                item {
                    TopicSectionCard(
                        heading = "C. Principle • सिद्धांत",
                        body = bilingualLabel(chapter.principleEn, chapter.principleHi, langMode),
                        modifier = Modifier.testTag("topic_section_c_principle")
                    )
                }
            }

            // ===== D. DETAILED NOTES IN HINDI AND ENGLISH =====
            item {
                Card(
                    modifier = Modifier.fillMaxWidth().testTag("topic_section_d_notes"),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Text(
                            text = "D. Detailed Notes (Hindi & English) • विस्तृत नोट्स",
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.primary,
                            fontWeight = FontWeight.Bold
                        )
                        if (chapter.summaryEn.isNotBlank() && chapter.summaryEn != topic?.summaryEn) {
                            Text(
                                text = bilingualLabel(chapter.summaryEn, chapter.summaryHi, langMode),
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                        val subtopics = topic?.subtopics.orEmpty()
                        subtopics.forEachIndexed { idx, sub ->
                            Surface(
                                color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f),
                                shape = RoundedCornerShape(12.dp),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Column(modifier = Modifier.padding(12.dp)) {
                                    Text(
                                        text = "${idx + 1}. ${bilingualLabel(sub.titleEn, sub.titleHi, langMode)}",
                                        style = MaterialTheme.typography.bodyMedium,
                                        fontWeight = FontWeight.Bold,
                                        color = MaterialTheme.colorScheme.primary
                                    )
                                    if (sub.notesEn.isNotBlank()) {
                                        Spacer(Modifier.height(4.dp))
                                        Text(
                                            text = bilingualLabel(sub.notesEn, sub.notesHi, langMode),
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.onSurface
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }

            // ===== E. RELEVANT LABELED DIAGRAM & F. DIAGRAM EXPLANATION =====
            if (topicDiagrams.isNotEmpty()) {
                topicDiagrams.forEach { diagram ->
                    item(key = "topic_diag_${diagram.id}") {
                        val isDiagBookmarked = bookmarks.any { it.itemId == diagram.id && it.itemType == "diagram" }
                        EmbeddedTopicDiagramSection(
                            diagram = diagram,
                            languageMode = langMode,
                            isBookmarked = isDiagBookmarked,
                            onToggleBookmark = {
                                viewModel.toggleBookmark(
                                    itemId = diagram.id,
                                    itemType = "diagram",
                                    subjectId = diagram.subjectId,
                                    titleEn = diagram.titleEn,
                                    titleHi = diagram.titleHi
                                )
                            },
                            showSectionHeaders = true
                        )
                    }
                }
            } else if (chapter.flowchartSteps.isNotEmpty()) {
                item {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                    ) {
                        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Text(
                                text = "E. Process Flowchart • प्रक्रिया फ्लोचार्ट",
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.primary,
                                fontWeight = FontWeight.Bold
                            )
                            InteractiveFlowchartView(nodes = chapter.flowchartSteps.map { FlowchartNode(title = it) })
                        }
                    }
                }
            }

            // ===== G. IMPORTANT TABLES =====
            if (chapter.tableRows.isNotEmpty()) {
                item {
                    val colCount = maxOf(
                        chapter.tableHeaders.size,
                        chapter.tableRows.maxOfOrNull { it.allCells.size } ?: 3
                    ).coerceAtLeast(3)
                    val isWideTable = colCount > 3
                    val horizontalScrollState = rememberScrollState()
                    Card(
                        modifier = Modifier.fillMaxWidth().testTag("topic_section_g_tables"),
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                    ) {
                        Column(modifier = Modifier.padding(14.dp)) {
                            Text(
                                text = "G. Important Tables • महत्वपूर्ण तालिकाएं",
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.primary,
                                fontWeight = FontWeight.Bold
                            )
                            Spacer(Modifier.height(8.dp))
                            Column(
                                modifier = if (isWideTable) {
                                    Modifier.horizontalScroll(horizontalScrollState)
                                } else {
                                    Modifier.fillMaxWidth()
                                }
                            ) {
                                if (chapter.tableHeaders.isNotEmpty()) {
                                    Surface(
                                        color = MaterialTheme.colorScheme.primaryContainer,
                                        shape = RoundedCornerShape(8.dp)
                                    ) {
                                        Row(
                                            modifier = if (isWideTable) Modifier.padding(8.dp) else Modifier.fillMaxWidth().padding(8.dp),
                                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                                        ) {
                                            chapter.tableHeaders.forEachIndexed { idx, header ->
                                                val cellMod = if (isWideTable) Modifier.width(if (idx == 0) 132.dp else 148.dp)
                                                else Modifier.weight(if (idx == colCount - 1) 1.2f else 1f)
                                                Text(
                                                    text = header,
                                                    style = MaterialTheme.typography.labelMedium,
                                                    color = MaterialTheme.colorScheme.onPrimaryContainer,
                                                    fontWeight = FontWeight.Bold,
                                                    modifier = cellMod
                                                )
                                            }
                                        }
                                    }
                                }
                                chapter.tableRows.forEach { row ->
                                    val cells = row.allCells
                                    Row(
                                        modifier = if (isWideTable) Modifier.padding(vertical = 8.dp, horizontal = 4.dp)
                                        else Modifier.fillMaxWidth().padding(vertical = 8.dp, horizontal = 4.dp),
                                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                                    ) {
                                        for (cIdx in 0 until colCount) {
                                            val cellMod = if (isWideTable) Modifier.width(if (cIdx == 0) 132.dp else 148.dp)
                                            else Modifier.weight(if (cIdx == colCount - 1) 1.2f else 1f)
                                            Text(
                                                text = cells.getOrElse(cIdx) { "" },
                                                style = MaterialTheme.typography.bodySmall,
                                                fontWeight = if (cIdx == 0) FontWeight.SemiBold else FontWeight.Normal,
                                                color = if (cIdx == colCount - 1) MaterialTheme.colorScheme.onSurfaceVariant else MaterialTheme.colorScheme.onSurface,
                                                modifier = cellMod
                                            )
                                        }
                                    }
                                    HorizontalDivider()
                                }
                            }
                        }
                    }
                }
            }

            // ===== H. LABORATORY PROCEDURE (& Peripheral Smear Findings) =====
            if (chapter.procedureEn.isNotBlank()) {
                item {
                    TopicSectionCard(
                        heading = "H. Laboratory Procedure • प्रयोगशाला विधि",
                        body = bilingualLabel(chapter.procedureEn, chapter.procedureHi, langMode),
                        modifier = Modifier.testTag("topic_section_h_procedure")
                    )
                }
            }
            if (chapter.peripheralSmearEn.isNotBlank()) {
                item {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.tertiaryContainer),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.tertiary.copy(alpha = 0.4f))
                    ) {
                        Column(modifier = Modifier.padding(14.dp)) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(Icons.Filled.Biotech, contentDescription = null, tint = MaterialTheme.colorScheme.onTertiaryContainer)
                                Spacer(Modifier.width(8.dp))
                                Text(
                                    text = "Peripheral Blood Smear Findings",
                                    style = MaterialTheme.typography.titleSmall,
                                    color = MaterialTheme.colorScheme.onTertiaryContainer,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                            Spacer(Modifier.height(6.dp))
                            Text(
                                text = bilingualLabel(chapter.peripheralSmearEn, chapter.peripheralSmearHi, langMode),
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onTertiaryContainer
                            )
                        }
                    }
                }
            }

            // ===== I. NORMAL REFERENCE VALUES =====
            if (chapter.normalRanges.isNotEmpty()) {
                item {
                    Card(
                        modifier = Modifier.fillMaxWidth().testTag("topic_section_i_ranges"),
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                    ) {
                        Column(modifier = Modifier.padding(14.dp)) {
                            Text(
                                text = "I. Normal Reference Values • सामान्य मान",
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.primary,
                                fontWeight = FontWeight.Bold
                            )
                            Spacer(Modifier.height(10.dp))
                            chapter.normalRanges.forEachIndexed { idx, row ->
                                if (idx > 0) HorizontalDivider(Modifier.padding(vertical = 8.dp))
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Text(
                                        text = row.parameter,
                                        fontWeight = FontWeight.SemiBold,
                                        style = MaterialTheme.typography.bodyMedium,
                                        modifier = Modifier.weight(1f)
                                    )
                                    Text(
                                        text = row.normalRange,
                                        fontWeight = FontWeight.Bold,
                                        color = MaterialTheme.colorScheme.secondary,
                                        style = MaterialTheme.typography.bodyMedium
                                    )
                                }
                                if (row.significance.isNotBlank()) {
                                    Text(
                                        text = row.significance,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // ===== J. HIGH-YIELD EXAMINER POINTS =====
            if (chapter.highYieldPointsEn.isNotEmpty()) {
                item {
                    Card(
                        modifier = Modifier.fillMaxWidth().testTag("topic_section_j_high_yield"),
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = StatusWarningContainer),
                        border = BorderStroke(1.dp, StatusWarning.copy(alpha = 0.5f))
                    ) {
                        Column(modifier = Modifier.padding(14.dp)) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(Icons.Filled.Star, contentDescription = null, tint = StatusOnWarningContainer)
                                Spacer(Modifier.width(6.dp))
                                Text(
                                    text = "J. High-Yield Examiner Points • परीक्षा उपयोगी बिंदु",
                                    style = MaterialTheme.typography.titleMedium,
                                    color = StatusOnWarningContainer,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                            Spacer(Modifier.height(8.dp))
                            chapter.highYieldPointsEn.forEachIndexed { idx, en ->
                                val hi = chapter.highYieldPointsHi.getOrNull(idx).orEmpty()
                                Text(
                                    text = "• ${bilingualLabel(en, hi, langMode)}",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = StatusOnWarningContainer,
                                    modifier = Modifier.padding(vertical = 4.dp)
                                )
                            }
                        }
                    }
                }
            }

            // ===== K. TOPIC-WISE MCQs =====
            if (topicMcqs.isNotEmpty()) {
                val pageSize = 5
                val totalPages = (topicMcqs.size + pageSize - 1) / pageSize
                val answeredCount = topicMcqs.count { selectedMcqAnswers.containsKey(it.id) }
                val correctCount = topicMcqs.count { selectedMcqAnswers[it.id] == it.correctIndex }
                val visibleMcqSlice = if (topicMcqs.size <= pageSize || selectedMcqPage == -1) {
                    topicMcqs.mapIndexed { idx, q -> idx to q }
                } else {
                    val safePage = selectedMcqPage.coerceIn(0, totalPages - 1)
                    val start = safePage * pageSize
                    val end = minOf(start + pageSize, topicMcqs.size)
                    (start until end).map { idx -> idx to topicMcqs[idx] }
                }

                item {
                    Column(
                        modifier = Modifier.testTag("topic_section_k_mcqs"),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "K. Topic-wise MCQs (${topicMcqs.size})",
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.primary,
                                fontWeight = FontWeight.Bold
                            )
                            if (answeredCount > 0) {
                                TextButton(onClick = { selectedMcqAnswers.clear() }) {
                                    Icon(Icons.Filled.Refresh, contentDescription = "Reset MCQs", modifier = Modifier.size(16.dp))
                                    Spacer(Modifier.width(4.dp))
                                    Text("Reset")
                                }
                            }
                        }
                        Surface(
                            color = MaterialTheme.colorScheme.secondaryContainer,
                            shape = RoundedCornerShape(10.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                text = "Progress: $answeredCount / ${topicMcqs.size} answered  •  Score: $correctCount correct",
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.onSecondaryContainer,
                                fontWeight = FontWeight.SemiBold,
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)
                            )
                        }
                        if (topicMcqs.size > pageSize) {
                            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                items(totalPages) { pageIdx ->
                                    val startNum = pageIdx * pageSize + 1
                                    val endNum = minOf((pageIdx + 1) * pageSize, topicMcqs.size)
                                    FilterChip(
                                        selected = selectedMcqPage == pageIdx,
                                        onClick = { selectedMcqPage = pageIdx },
                                        label = { Text("Q$startNum–$endNum") }
                                    )
                                }
                                item {
                                    FilterChip(
                                        selected = selectedMcqPage == -1,
                                        onClick = { selectedMcqPage = -1 },
                                        label = { Text("All (${topicMcqs.size})") }
                                    )
                                }
                            }
                        }
                    }
                }

                visibleMcqSlice.forEach { (qIdx, q) ->
                    item(key = "topic_mcq_${q.id}") {
                        val chosen = selectedMcqAnswers[q.id]
                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(16.dp),
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                        ) {
                            Column(
                                modifier = Modifier.padding(14.dp),
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Text(
                                    text = "Q${qIdx + 1}. ${bilingualLabel(q.questionEn, q.questionHi, langMode)}",
                                    style = MaterialTheme.typography.titleSmall,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                for (optIdx in 0..3) {
                                    val optState = when {
                                        chosen == null -> McqOptionVisualState.UNSELECTED
                                        optIdx == q.correctIndex -> McqOptionVisualState.CORRECT
                                        optIdx == chosen -> McqOptionVisualState.INCORRECT
                                        else -> McqOptionVisualState.UNSELECTED
                                    }
                                    McqOptionCard(
                                        optionIndex = optIdx,
                                        optionText = q.optionText(optIdx, langMode),
                                        state = optState,
                                        enabled = chosen == null,
                                        onClick = { selectedMcqAnswers[q.id] = optIdx },
                                        testTagPrefix = "topic_mcq_${qIdx}_opt_$optIdx"
                                    )
                                }
                                if (chosen != null) {
                                    Surface(
                                        color = MaterialTheme.colorScheme.secondaryContainer,
                                        shape = RoundedCornerShape(10.dp),
                                        modifier = Modifier.fillMaxWidth()
                                    ) {
                                        Text(
                                            text = "Explanation: ${bilingualLabel(q.explanationEn, q.explanationHi, langMode)}",
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.onSecondaryContainer,
                                            modifier = Modifier.padding(10.dp)
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }

            // ===== L. QUICK REVISION NOTES =====
            if (chapter.revisionNotesEn.isNotEmpty()) {
                item {
                    Card(
                        modifier = Modifier.fillMaxWidth().testTag("topic_section_l_revision"),
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = StatusSuccessContainer),
                        border = BorderStroke(1.dp, StatusOnSuccessContainer.copy(alpha = 0.25f))
                    ) {
                        Column(modifier = Modifier.padding(14.dp)) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(Icons.Filled.FlashOn, contentDescription = null, tint = StatusOnSuccessContainer)
                                Spacer(Modifier.width(6.dp))
                                Text(
                                    text = "L. Quick Revision Notes • त्वरित पुनरावृत्ति",
                                    style = MaterialTheme.typography.titleMedium,
                                    color = StatusOnSuccessContainer,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                            Spacer(Modifier.height(8.dp))
                            chapter.revisionNotesEn.forEachIndexed { idx, en ->
                                val hi = chapter.revisionNotesHi.getOrNull(idx).orEmpty()
                                Text(
                                    text = "✓ ${bilingualLabel(en, hi, langMode)}",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = StatusOnSuccessContainer,
                                    modifier = Modifier.padding(vertical = 3.dp)
                                )
                            }
                        }
                    }
                }
            }

            // AI Tutor Actions
            item {
                val aiTopicName = topic?.titleEn ?: chapter.titleEn
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Button(
                        onClick = {
                            onAskAiTutor("Explain '$aiTopicName' (${chapter.titleEn}) in clear Hindi and English with diagram tips and high-yield MLT exam points.")
                        },
                        modifier = Modifier.weight(1f)
                    ) {
                        Icon(Icons.Filled.AutoAwesome, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.width(6.dp))
                        Text("Ask AI Tutor")
                    }
                    OutlinedButton(
                        onClick = { onGenerateAiMcqs(chapter.subjectId, aiTopicName) },
                        modifier = Modifier.weight(1f)
                    ) {
                        Icon(Icons.Filled.Quiz, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.width(6.dp))
                        Text("AI MCQs")
                    }
                }
            }
        }
    }
}

@Composable
private fun TopicSectionCard(
    heading: String,
    body: String,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
            Text(
                text = heading,
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.primary,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = body,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurface
            )
        }
    }
}
