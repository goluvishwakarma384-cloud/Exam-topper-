package com.example.ui.screens

import android.widget.Toast
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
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
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.FlashOn
import androidx.compose.material.icons.filled.MenuBook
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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.core.PdfNotesExporter
import com.example.data.curriculum.SyllabusSeedData
import com.example.data.model.FlowchartNode
import com.example.data.model.LanguageMode
import com.example.data.model.QuestionItem
import com.example.data.model.SyllabusTopic
import com.example.ui.components.BilingualHeading
import com.example.ui.components.EmbeddedTopicDiagramSection
import com.example.ui.components.InteractiveFlowchartView
import com.example.ui.components.McqOptionCard
import com.example.ui.components.McqOptionVisualState
import com.example.ui.components.bilingualLabel
import com.example.ui.theme.StatusOnWarningContainer
import com.example.ui.theme.StatusSuccessContainer
import com.example.ui.theme.StatusOnSuccessContainer
import com.example.ui.theme.StatusWarning
import com.example.ui.theme.StatusWarningContainer
import com.example.viewmodel.ExamPrepViewModel

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun ChapterDetailScreen(
    chapterId: String,
    viewModel: ExamPrepViewModel,
    onBack: () -> Unit,
    onAskAiTutor: (String) -> Unit,
    onGenerateAiMcqs: (String, String) -> Unit,
    onOpenTopic: (String, String) -> Unit = { _, _ -> }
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
            Text("Chapter not found")
        }
        return
    }

    val subject = remember(allSubjects, chapter.subjectId) {
        allSubjects.firstOrNull { it.id == chapter.subjectId }
            ?: SyllabusSeedData.subjectById(chapter.subjectId)
    }

    val mergedTopics = remember(chapter.topics, cloudTopics) {
        val byId = LinkedHashMap<String, SyllabusTopic>()
        chapter.topics.forEach { byId[it.id] = it }
        cloudTopics.forEach { byId[it.id] = it }
        byId.values.sortedBy { it.orderIndex }
    }

    val chapterDiagrams = remember(allDiagrams, chapter.id) {
        allDiagrams.filter { it.chapterId == chapter.id }.distinctBy { it.id }
    }

    val chapterPracticeMcqs = remember(chapter.id, chapter.chapterMcqs, chapterDiagrams, allQuestions) {
        val fromBank = allQuestions.filter { it.chapterId == chapter.id }
        val combined = LinkedHashMap<String, QuestionItem>()
        chapterDiagrams.forEach { d -> d.diagramMcqs.forEach { combined[it.id] = it } }
        chapter.chapterMcqs.forEach { combined[it.id] = it }
        fromBank.forEach { combined[it.id] = it }
        combined.values.toList()
    }

    val expandedTopics = remember(chapterId) { mutableStateMapOf<String, Boolean>() }
    val selectedMcqAnswers = remember(chapterId) { mutableStateMapOf<String, Int>() }
    var selectedMcqPage by remember(chapterId) { mutableIntStateOf(0) } // 0..N-1 for 5-item pages, -1 for All

    val isCompleted = chapter.id in profile?.completedChapterIds.orEmpty()
    val isBookmarked = bookmarks.any { it.itemId == chapter.id && it.itemType == "chapter" }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(subject.nameEn, maxLines = 1) },
                navigationIcon = {
                    IconButton(onClick = onBack, modifier = Modifier.testTag("chapter_detail_back_btn")) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                },
                actions = {
                    IconButton(
                        onClick = {
                            viewModel.toggleBookmark(
                                itemId = chapter.id,
                                itemType = "chapter",
                                subjectId = chapter.subjectId,
                                titleEn = chapter.titleEn,
                                titleHi = chapter.titleHi
                            )
                        },
                        modifier = Modifier.testTag("bookmark_chapter_button")
                    ) {
                        Icon(
                            imageVector = if (isBookmarked) Icons.Filled.Bookmark else Icons.Filled.BookmarkBorder,
                            contentDescription = "Bookmark Chapter",
                            tint = MaterialTheme.colorScheme.primary
                        )
                    }
                    IconButton(
                        onClick = {
                            val res = PdfNotesExporter.exportChapterPdf(context, subject, chapter, langMode, false)
                            res.onSuccess { file -> PdfNotesExporter.shareOrOpenPdf(context, file) }
                                .onFailure { Toast.makeText(context, "PDF export failed", Toast.LENGTH_SHORT).show() }
                        },
                        modifier = Modifier.testTag("export_chapter_pdf_button")
                    ) {
                        Icon(Icons.Filled.PictureAsPdf, contentDescription = "Export Chapter PDF")
                    }
                }
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // Header & Actions
            item {
                if (chapter.unitName.isNotBlank()) {
                    Text(
                        text = chapter.unitName,
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.secondary,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(Modifier.height(4.dp))
                }
                BilingualHeading(chapter.titleEn, chapter.titleHi, langMode, maxLines = 4)
                Spacer(Modifier.height(10.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Button(
                        onClick = { viewModel.toggleChapterCompleted(chapter.id) },
                        modifier = Modifier
                            .weight(1f)
                            .testTag("mark_chapter_complete_button")
                    ) {
                        Icon(
                            if (isCompleted) Icons.Filled.CheckCircle else Icons.Filled.RadioButtonUnchecked,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(Modifier.width(6.dp))
                        Text(if (isCompleted) "Completed" else "Mark Complete")
                    }
                    OutlinedButton(
                        onClick = {
                            val res = PdfNotesExporter.exportChapterPdf(context, subject, chapter, langMode, true)
                            res.onSuccess { PdfNotesExporter.shareOrOpenPdf(context, it) }
                        },
                        modifier = Modifier
                            .weight(1f)
                            .testTag("export_one_page_pdf_button")
                    ) {
                        Icon(Icons.Filled.PictureAsPdf, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.width(6.dp))
                        Text("1-Page PDF")
                    }
                }
            }

            // Source, Exam Coverage & Verification Metadata Card
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(14.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f))
                ) {
                    Column(
                        modifier = Modifier.padding(12.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        FlowRow(
                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            SyllabusScopePill(chapter.syllabusScope)
                            SyllabusVerificationPill(chapter.verificationStatus)
                        }
                        Text(
                            text = "Source: ${chapter.sourceName} (${chapter.sourceYear})",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        if (chapter.examCodes.isNotEmpty()) {
                            FlowRow(
                                horizontalArrangement = Arrangement.spacedBy(6.dp),
                                verticalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                chapter.examCodes.forEach { code ->
                                    Surface(
                                        color = MaterialTheme.colorScheme.surface,
                                        shape = RoundedCornerShape(8.dp),
                                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                                    ) {
                                        Text(
                                            text = shortExamLabel(code),
                                            style = MaterialTheme.typography.labelSmall,
                                            color = MaterialTheme.colorScheme.onSurface,
                                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }

            // Detailed Notes & Definitions
            item {
                ChapterSectionCard(
                    title = "Detailed Notes & Definitions",
                    body = bilingualLabel(chapter.summaryEn, chapter.summaryHi, langMode)
                )
            }

            // Expandable Topics & Subtopics Hierarchy
            if (mergedTopics.isNotEmpty()) {
                item {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                    ) {
                        Column(
                            modifier = Modifier.padding(14.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.MenuBook,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.primary
                                )
                                Text(
                                    text = "Topics & Subtopics (${mergedTopics.size})",
                                    style = MaterialTheme.typography.titleMedium,
                                    color = MaterialTheme.colorScheme.primary,
                                    fontWeight = FontWeight.Bold
                                )
                            }

                            mergedTopics.forEachIndexed { idx, topic ->
                                val isExpanded = expandedTopics[topic.id] ?: (idx == 0)
                                val hasTopicDiagram = chapterDiagrams.any { it.topicId == topic.id }
                                TopicAccordionItem(
                                    index = idx + 1,
                                    topic = topic,
                                    hasDiagram = hasTopicDiagram,
                                    expanded = isExpanded,
                                    langMode = langMode,
                                    onToggle = { expandedTopics[topic.id] = !isExpanded },
                                    onOpenTopicPage = { onOpenTopic(chapter.id, topic.id) }
                                )
                            }
                        }
                    }
                }
            }

            // Clinical Principle
            if (chapter.principleEn.isNotBlank()) {
                item {
                    ChapterSectionCard(
                        title = "Clinical Principle",
                        body = bilingualLabel(chapter.principleEn, chapter.principleHi, langMode)
                    )
                }
            }

            // Topic-Integrated Labeled Diagrams & Flowcharts (inline inside chapter)
            if (chapterDiagrams.isNotEmpty()) {
                chapterDiagrams.forEach { diagram ->
                    item(key = "chapter_inline_diagram_${diagram.id}") {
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
                            showSectionHeaders = false
                        )
                    }
                }
            }

            // Laboratory Procedure
            if (chapter.procedureEn.isNotBlank()) {
                item {
                    ChapterSectionCard(
                        title = "Laboratory Procedure & Methods",
                        body = bilingualLabel(chapter.procedureEn, chapter.procedureHi, langMode)
                    )
                }
            }

            // Peripheral Blood Smear Findings
            if (chapter.peripheralSmearEn.isNotBlank()) {
                item {
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("chapter_peripheral_smear_card"),
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.tertiaryContainer),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.tertiary.copy(alpha = 0.4f))
                    ) {
                        Column(modifier = Modifier.padding(14.dp)) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(
                                    imageVector = Icons.Filled.Biotech,
                                    contentDescription = "Peripheral blood smear findings",
                                    tint = MaterialTheme.colorScheme.onTertiaryContainer
                                )
                                Spacer(Modifier.width(8.dp))
                                Text(
                                    text = "Peripheral Blood Smear Findings",
                                    style = MaterialTheme.typography.titleMedium,
                                    color = MaterialTheme.colorScheme.onTertiaryContainer,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                            Spacer(Modifier.height(8.dp))
                            Text(
                                text = bilingualLabel(chapter.peripheralSmearEn, chapter.peripheralSmearHi, langMode),
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onTertiaryContainer
                            )
                        }
                    }
                }
            }

            // Normal Reference Ranges Table
            if (chapter.normalRanges.isNotEmpty()) {
                item {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                    ) {
                        Column(modifier = Modifier.padding(14.dp)) {
                            Text(
                                text = "Normal Reference Ranges",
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

            // Comparison Table (supports 3, 4, or 5 columns cleanly)
            if (chapter.tableRows.isNotEmpty()) {
                item {
                    val colCount = maxOf(
                        chapter.tableHeaders.size,
                        chapter.tableRows.maxOfOrNull { it.allCells.size } ?: 3
                    ).coerceAtLeast(3)
                    val isWideTable = colCount > 3
                    val horizontalScrollState = rememberScrollState()
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                    ) {
                        Column(modifier = Modifier.padding(14.dp)) {
                            Text(
                                text = if (isWideTable) "Comparison & Quick Table (Swipe horizontally)" else "Comparison & Quick Table",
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
                                            modifier = if (isWideTable) {
                                                Modifier.padding(8.dp)
                                            } else {
                                                Modifier.fillMaxWidth().padding(8.dp)
                                            },
                                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                                        ) {
                                            chapter.tableHeaders.forEachIndexed { idx, header ->
                                                val cellModifier = if (isWideTable) {
                                                    Modifier.width(if (idx == 0) 132.dp else 148.dp)
                                                } else {
                                                    Modifier.weight(if (idx == colCount - 1) 1.2f else 1f)
                                                }
                                                Text(
                                                    text = header,
                                                    style = MaterialTheme.typography.labelMedium,
                                                    color = MaterialTheme.colorScheme.onPrimaryContainer,
                                                    fontWeight = FontWeight.Bold,
                                                    modifier = cellModifier
                                                )
                                            }
                                        }
                                    }
                                }
                                chapter.tableRows.forEach { row ->
                                    val cells = row.allCells
                                    Row(
                                        modifier = if (isWideTable) {
                                            Modifier.padding(vertical = 8.dp, horizontal = 4.dp)
                                        } else {
                                            Modifier.fillMaxWidth().padding(vertical = 8.dp, horizontal = 4.dp)
                                        },
                                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                                    ) {
                                        for (cIdx in 0 until colCount) {
                                            val text = cells.getOrElse(cIdx) { "" }
                                            val cellModifier = if (isWideTable) {
                                                Modifier.width(if (cIdx == 0) 132.dp else 148.dp)
                                            } else {
                                                Modifier.weight(if (cIdx == colCount - 1) 1.2f else 1f)
                                            }
                                            Text(
                                                text = text,
                                                style = MaterialTheme.typography.bodySmall,
                                                fontWeight = if (cIdx == 0) FontWeight.SemiBold else FontWeight.Normal,
                                                color = if (cIdx == colCount - 1) MaterialTheme.colorScheme.onSurfaceVariant else MaterialTheme.colorScheme.onSurface,
                                                modifier = cellModifier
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

            // Flowchart Steps
            if (chapter.flowchartSteps.isNotEmpty()) {
                item {
                    Text(
                        text = "Workflow Flowchart",
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.primary,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(Modifier.height(8.dp))
                    InteractiveFlowchartView(
                        nodes = chapter.flowchartSteps.map { FlowchartNode(title = it) }
                    )
                }
            }

            // High-Yield Examiner Points (High-Contrast Safe)
            if (chapter.highYieldPointsEn.isNotEmpty()) {
                item {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = StatusWarningContainer),
                        border = BorderStroke(1.dp, StatusWarning.copy(alpha = 0.5f))
                    ) {
                        Column(modifier = Modifier.padding(14.dp)) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(Icons.Filled.Star, contentDescription = null, tint = StatusOnWarningContainer)
                                Spacer(Modifier.width(6.dp))
                                Text(
                                    text = "High-Yield Examiner Points",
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

            // Quick Revision Notes
            if (chapter.revisionNotesEn.isNotEmpty()) {
                item {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = StatusSuccessContainer),
                        border = BorderStroke(1.dp, StatusOnSuccessContainer.copy(alpha = 0.25f))
                    ) {
                        Column(modifier = Modifier.padding(14.dp)) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(Icons.Filled.FlashOn, contentDescription = null, tint = StatusOnSuccessContainer)
                                Spacer(Modifier.width(6.dp))
                                Text(
                                    text = "Last-Minute Quick Revision",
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

            // Chapter High-Yield Practice MCQs (Light & Dark Contrast Safe via McqOptionCard)
            if (chapterPracticeMcqs.isNotEmpty()) {
                val pageSize = 5
                val totalPages = (chapterPracticeMcqs.size + pageSize - 1) / pageSize
                val answeredCount = chapterPracticeMcqs.count { selectedMcqAnswers.containsKey(it.id) }
                val correctCount = chapterPracticeMcqs.count { selectedMcqAnswers[it.id] == it.correctIndex }
                val visibleMcqSlice = if (chapterPracticeMcqs.size <= pageSize || selectedMcqPage == -1) {
                    chapterPracticeMcqs.mapIndexed { idx, q -> idx to q }
                } else {
                    val safePage = selectedMcqPage.coerceIn(0, totalPages - 1)
                    val start = safePage * pageSize
                    val end = minOf(start + pageSize, chapterPracticeMcqs.size)
                    (start until end).map { idx -> idx to chapterPracticeMcqs[idx] }
                }

                item {
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "Chapter Practice MCQs (${chapterPracticeMcqs.size})",
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.primary,
                                fontWeight = FontWeight.Bold
                            )
                            if (answeredCount > 0) {
                                TextButton(
                                    onClick = { selectedMcqAnswers.clear() },
                                    modifier = Modifier.testTag("chapter_mcq_reset_button")
                                ) {
                                    Icon(Icons.Filled.Refresh, contentDescription = "Reset quiz", modifier = Modifier.size(16.dp))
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
                                text = "Progress: $answeredCount / ${chapterPracticeMcqs.size} answered  •  Score: $correctCount correct",
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.onSecondaryContainer,
                                fontWeight = FontWeight.SemiBold,
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)
                            )
                        }
                        if (chapterPracticeMcqs.size > pageSize) {
                            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                items(totalPages) { pageIdx ->
                                    val startNum = pageIdx * pageSize + 1
                                    val endNum = minOf((pageIdx + 1) * pageSize, chapterPracticeMcqs.size)
                                    FilterChip(
                                        selected = selectedMcqPage == pageIdx,
                                        onClick = { selectedMcqPage = pageIdx },
                                        label = { Text("Q$startNum–$endNum") },
                                        modifier = Modifier.testTag("chapter_mcq_page_$pageIdx")
                                    )
                                }
                                item {
                                    FilterChip(
                                        selected = selectedMcqPage == -1,
                                        onClick = { selectedMcqPage = -1 },
                                        label = { Text("All (${chapterPracticeMcqs.size})") },
                                        modifier = Modifier.testTag("chapter_mcq_page_all")
                                    )
                                }
                            }
                        }
                    }
                }
                visibleMcqSlice.forEach { (qIdx, q) ->
                    item(key = "chapter_mcq_${q.id}") {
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
                                        testTagPrefix = "chapter_mcq_${qIdx}_opt_$optIdx"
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

            // AI Tutor Shortcuts
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Button(
                        onClick = { onAskAiTutor("Explain '${chapter.titleEn}' step by step with clinical lab examples and memory tricks.") },
                        modifier = Modifier
                            .weight(1f)
                            .testTag("chapter_ask_ai_button")
                    ) {
                        Icon(Icons.Filled.AutoAwesome, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.width(6.dp))
                        Text("Ask AI Tutor")
                    }
                    OutlinedButton(
                        onClick = { onGenerateAiMcqs(chapter.subjectId, chapter.titleEn) },
                        modifier = Modifier
                            .weight(1f)
                            .testTag("chapter_ai_mcqs_button")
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
private fun TopicAccordionItem(
    index: Int,
    topic: SyllabusTopic,
    hasDiagram: Boolean,
    expanded: Boolean,
    langMode: LanguageMode,
    onToggle: () -> Unit,
    onOpenTopicPage: () -> Unit
) {
    Surface(
        shape = RoundedCornerShape(12.dp),
        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.45f),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .clickable(onClick = onToggle)
            .testTag("topic_accordion_${topic.id}")
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    color = MaterialTheme.colorScheme.primaryContainer,
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Text(
                        text = "$index",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onPrimaryContainer,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                    )
                }
                Spacer(Modifier.width(10.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = bilingualLabel(topic.titleEn, topic.titleHi, langMode),
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        if (topic.subtopics.isNotEmpty()) {
                            Text(
                                text = "${topic.subtopics.size} subtopics",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        if (hasDiagram) {
                            Surface(
                                color = MaterialTheme.colorScheme.secondaryContainer,
                                shape = RoundedCornerShape(6.dp)
                            ) {
                                Text(
                                    text = "Includes Diagram",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onSecondaryContainer,
                                    fontWeight = FontWeight.Bold,
                                    modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                )
                            }
                        }
                    }
                }
                Icon(
                    imageVector = if (expanded) Icons.Filled.ExpandLess else Icons.Filled.ExpandMore,
                    contentDescription = if (expanded) "Collapse topic" else "Expand topic",
                    tint = MaterialTheme.colorScheme.primary
                )
            }

            AnimatedVisibility(visible = expanded) {
                Column(
                    modifier = Modifier.padding(top = 10.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    if (topic.summaryEn.isNotBlank()) {
                        Text(
                            text = bilingualLabel(topic.summaryEn, topic.summaryHi, langMode),
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                    topic.subtopics.forEach { sub ->
                        Surface(
                            color = MaterialTheme.colorScheme.surface,
                            shape = RoundedCornerShape(10.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.padding(10.dp)) {
                                Text(
                                    text = "• ${bilingualLabel(sub.titleEn, sub.titleHi, langMode)}",
                                    style = MaterialTheme.typography.bodyMedium,
                                    fontWeight = FontWeight.SemiBold,
                                    color = MaterialTheme.colorScheme.primary
                                )
                                if (sub.notesEn.isNotBlank()) {
                                    Spacer(Modifier.height(3.dp))
                                    Text(
                                        text = bilingualLabel(sub.notesEn, sub.notesHi, langMode),
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }
                        }
                    }
                    OutlinedButton(
                        onClick = onOpenTopicPage,
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("open_topic_${topic.id}")
                    ) {
                        Text(
                            text = if (hasDiagram) {
                                "Open Topic Page (Notes, Labeled Diagram & MCQs)"
                            } else {
                                "Open Full Topic Study Page (A–L Format)"
                            }
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun ChapterSectionCard(title: String, body: String) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.primary,
                fontWeight = FontWeight.Bold
            )
            Spacer(Modifier.height(6.dp))
            Text(text = body, style = MaterialTheme.typography.bodyMedium)
        }
    }
}
