package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.RadioButtonUnchecked
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.data.curriculum.SyllabusSeedData
import com.example.data.model.INDIAN_MLT_EXAMS
import com.example.data.model.SyllabusChapter
import com.example.data.model.SyllabusScope
import com.example.data.model.SyllabusVerificationStatus
import com.example.ui.components.BilingualHeading
import com.example.ui.components.bilingualLabel
import com.example.ui.components.subjectIconFor
import com.example.ui.theme.StatusOnSuccessContainer
import com.example.ui.theme.StatusOnWarningContainer
import com.example.ui.theme.StatusReviewContainer
import com.example.ui.theme.StatusReviewPurple
import com.example.ui.theme.StatusSuccess
import com.example.ui.theme.StatusSuccessContainer
import com.example.ui.theme.StatusWarning
import com.example.ui.theme.StatusWarningContainer
import com.example.viewmodel.ExamPrepViewModel

private data class ExamFilterOption(val code: String, val label: String)

private val SYLLABUS_EXAM_FILTERS = listOf(
    ExamFilterOption("ALL", "All Exams"),
    ExamFilterOption("MP_GROUP_5", "MP Group 5"),
    ExamFilterOption("AIIMS_CRE", "AIIMS CRE"),
    ExamFilterOption("RRB_LAB_TECH", "RRB"),
    ExamFilterOption("ESIC_MLT", "ESIC"),
    ExamFilterOption("NHM_STATE", "NHM")
)

fun shortExamLabel(code: String): String = when (code.uppercase()) {
    "MP_GROUP_5" -> "MP Group 5"
    "AIIMS_CRE" -> "AIIMS CRE"
    "RRB_LAB_TECH" -> "RRB"
    "ESIC_MLT" -> "ESIC"
    "NHM_STATE" -> "NHM"
    else -> code
}

@Composable
internal fun SyllabusExamFilterRow(
    selectedExam: String,
    onSelectExam: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    LazyRow(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(SYLLABUS_EXAM_FILTERS, key = { it.code }) { opt ->
            FilterChip(
                selected = selectedExam.equals(opt.code, ignoreCase = true),
                onClick = { onSelectExam(opt.code) },
                label = { Text(opt.label) },
                modifier = Modifier.testTag("exam_filter_${opt.code.lowercase()}")
            )
        }
    }
}

@Composable
internal fun SyllabusScopePill(scope: SyllabusScope, modifier: Modifier = Modifier) {
    val (bg, fg, label) = when (scope) {
        SyllabusScope.COMMON_MLT -> Triple(
            MaterialTheme.colorScheme.primaryContainer,
            MaterialTheme.colorScheme.onPrimaryContainer,
            "Common MLT"
        )
        SyllabusScope.EXAM_SPECIFIC -> Triple(
            StatusReviewContainer,
            StatusReviewPurple,
            "Exam-Specific"
        )
        SyllabusScope.GENERAL_APTITUDE -> Triple(
            MaterialTheme.colorScheme.secondaryContainer,
            MaterialTheme.colorScheme.onSecondaryContainer,
            "General Aptitude"
        )
    }
    Surface(
        color = bg,
        shape = RoundedCornerShape(999.dp),
        modifier = modifier
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            color = fg,
            fontWeight = FontWeight.SemiBold,
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
        )
    }
}

@Composable
internal fun SyllabusVerificationPill(
    status: SyllabusVerificationStatus,
    modifier: Modifier = Modifier
) {
    val isOfficial = status == SyllabusVerificationStatus.OFFICIAL_VERIFIED
    val bg = if (isOfficial) StatusSuccessContainer else StatusWarningContainer
    val fg = if (isOfficial) StatusOnSuccessContainer else StatusOnWarningContainer
    val text = if (isOfficial) "Official Verified" else "Standard Curriculum"

    Surface(
        color = bg,
        shape = RoundedCornerShape(999.dp),
        modifier = modifier
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Icon(
                imageVector = if (isOfficial) Icons.Filled.Verified else Icons.Filled.Info,
                contentDescription = null,
                tint = fg,
                modifier = Modifier.size(12.dp)
            )
            Text(
                text = text,
                style = MaterialTheme.typography.labelSmall,
                color = fg,
                fontWeight = FontWeight.SemiBold
            )
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun SyllabusSubjectsScreen(
    viewModel: ExamPrepViewModel,
    onOpenSubject: (String) -> Unit,
    onOpenChapter: (String) -> Unit = {},
    onOpenTopic: (String, String) -> Unit = { _, _ -> }
) {
    val langMode by viewModel.languageMode.collectAsStateWithLifecycle()
    val subjects by viewModel.allSubjects.collectAsStateWithLifecycle()
    val chapters by viewModel.allChapters.collectAsStateWithLifecycle()
    val allDiagrams by viewModel.allDiagrams.collectAsStateWithLifecycle()
    val profile by viewModel.userProfile.collectAsStateWithLifecycle()
    val selectedExam by viewModel.selectedSyllabusExamFilter.collectAsStateWithLifecycle()
    val completedIds = profile?.completedChapterIds.orEmpty().toSet()

    var searchQuery by remember { mutableStateOf("") }
    var selectedCategory by remember { mutableStateOf("All") }

    val examFilteredChapters = remember(chapters, selectedExam) {
        chapters.filter { it.matchesExam(selectedExam) }
    }

    val totalTopicsCount = remember(examFilteredChapters) {
        examFilteredChapters.sumOf { it.topics.size }
    }

    val completedInExam = remember(examFilteredChapters, completedIds) {
        examFilteredChapters.count { it.id in completedIds }
    }

    val overallProgress = if (examFilteredChapters.isEmpty()) 0f
    else completedInExam.toFloat() / examFilteredChapters.size

    val matchingChapters = remember(searchQuery, examFilteredChapters, allDiagrams) {
        val q = searchQuery.trim()
        if (q.length < 2) emptyList()
        else examFilteredChapters.filter { ch ->
            ch.matchesSearch(q) || allDiagrams.any { d ->
                d.chapterId == ch.id && (d.titleEn.contains(q, ignoreCase = true) || d.titleHi.contains(q, ignoreCase = true))
            }
        }.take(25)
    }

    val filteredSubjects = remember(searchQuery, selectedCategory, selectedExam, subjects, examFilteredChapters) {
        val q = searchQuery.trim()
        subjects.filter { subj ->
            val matchesCat = when (selectedCategory) {
                "All" -> true
                "Core MLT" -> subj.category == "Core MLT"
                "Non-Technical" -> subj.category == "Non-Technical"
                "Exam-Specific" -> examFilteredChapters.any {
                    it.subjectId == subj.id && it.syllabusScope == SyllabusScope.EXAM_SPECIFIC
                }
                else -> true
            }
            val hasChaptersForExam = selectedExam == "ALL" ||
                examFilteredChapters.any { it.subjectId == subj.id } ||
                subj.examCodes.any { it.equals(selectedExam, ignoreCase = true) }
            val matchesSearch = q.isEmpty() ||
                subj.nameEn.contains(q, ignoreCase = true) ||
                subj.nameHi.contains(q, ignoreCase = true) ||
                examFilteredChapters.any { it.subjectId == subj.id && it.matchesSearch(q) }
            matchesCat && hasChaptersForExam && matchesSearch
        }
    }

    val activeExamProfile = remember(selectedExam) {
        INDIAN_MLT_EXAMS.firstOrNull { it.code.equals(selectedExam, ignoreCase = true) }
    }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Text(
                    text = "Master MLT Syllabus (${subjects.size} Subjects)",
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "${examFilteredChapters.size} Chapters • $totalTopicsCount Topics • $completedInExam Completed",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.secondary,
                    fontWeight = FontWeight.Medium
                )
                LinearProgressIndicator(
                    progress = { overallProgress },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(7.dp)
                        .clip(RoundedCornerShape(999.dp)),
                    color = MaterialTheme.colorScheme.primary,
                    trackColor = MaterialTheme.colorScheme.surfaceVariant
                )
            }
        }

        // Honest Verification Disclaimer Banner
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(14.dp),
                colors = CardDefaults.cardColors(containerColor = StatusWarningContainer),
                border = BorderStroke(1.dp, StatusWarning.copy(alpha = 0.45f))
            ) {
                Row(
                    modifier = Modifier.padding(12.dp),
                    verticalAlignment = Alignment.Top,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Icon(
                        imageVector = Icons.Filled.Info,
                        contentDescription = "Curriculum source disclaimer",
                        tint = StatusOnWarningContainer,
                        modifier = Modifier
                            .padding(top = 2.dp)
                            .size(18.dp)
                    )
                    Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                        Text(
                            text = "Curriculum Verification Notice",
                            style = MaterialTheme.typography.labelLarge,
                            color = StatusOnWarningContainer,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "Topics are structured from standard Indian DMLT/BMLT curricula & exam patterns and labeled as Standard Curriculum unless backed by an official notification citation.",
                            style = MaterialTheme.typography.bodySmall,
                            color = StatusOnWarningContainer
                        )
                    }
                }
            }
        }

        // Exam Filter Bar
        item {
            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Text(
                    text = "Filter by Exam / परीक्षा चुनें",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    fontWeight = FontWeight.SemiBold
                )
                SyllabusExamFilterRow(
                    selectedExam = selectedExam,
                    onSelectExam = { viewModel.setSyllabusExamFilter(it) }
                )
                activeExamProfile?.let { exam ->
                    Surface(
                        color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.65f),
                        shape = RoundedCornerShape(10.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = "${exam.nameEn}: ${exam.subtitle}",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onPrimaryContainer,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                        )
                    }
                }
            }
        }

        // Deep Global Search Bar
        item {
            OutlinedTextField(
                value = searchQuery,
                onValueChange = { searchQuery = it },
                placeholder = { Text("Search subject, chapter, topic or subtopic...") },
                leadingIcon = { Icon(Icons.Filled.Search, contentDescription = null) },
                trailingIcon = {
                    if (searchQuery.isNotEmpty()) {
                        IconButton(onClick = { searchQuery = "" }) {
                            Icon(Icons.Filled.Clear, contentDescription = "Clear search")
                        }
                    }
                },
                singleLine = true,
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("syllabus_search_input")
            )
        }

        // Category Filter Row
        item {
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(listOf("All", "Core MLT", "Non-Technical", "Exam-Specific")) { cat ->
                    FilterChip(
                        selected = selectedCategory == cat,
                        onClick = { selectedCategory = cat },
                        label = { Text(cat) },
                        modifier = Modifier.testTag("category_chip_${cat.lowercase().replace(" ", "_")}")
                    )
                }
            }
        }

        // Direct Chapter & Topic Search Results when typing
        if (matchingChapters.isNotEmpty()) {
            item {
                Text(
                    text = "Matching Chapters & Topics (${matchingChapters.size})",
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.primary,
                    fontWeight = FontWeight.Bold
                )
            }
            items(matchingChapters, key = { "search_${it.id}" }) { ch ->
                val subj = subjects.firstOrNull { it.id == ch.subjectId }
                val isDone = ch.id in completedIds
                val chDiagrams = allDiagrams.filter { it.chapterId == ch.id }
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(14.dp))
                        .clickable {
                            val directDiag = chDiagrams.firstOrNull()
                            if (directDiag != null && directDiag.topicId.isNotBlank()) {
                                onOpenTopic(ch.id, directDiag.topicId)
                            } else {
                                onOpenChapter(ch.id)
                            }
                        }
                        .testTag("search_chapter_${ch.id}"),
                    shape = RoundedCornerShape(14.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f))
                ) {
                    Row(
                        modifier = Modifier.padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = if (isDone) Icons.Filled.CheckCircle else Icons.Filled.RadioButtonUnchecked,
                            contentDescription = if (isDone) "Completed" else "Incomplete",
                            tint = if (isDone) StatusSuccess else MaterialTheme.colorScheme.outline,
                            modifier = Modifier.size(20.dp)
                        )
                        Spacer(Modifier.width(10.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = subj?.nameEn ?: ch.subjectId,
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.secondary,
                                fontWeight = FontWeight.SemiBold
                            )
                            Text(
                                text = bilingualLabel(ch.titleEn, ch.titleHi, langMode).lines().first(),
                                style = MaterialTheme.typography.bodyMedium,
                                fontWeight = FontWeight.SemiBold,
                                maxLines = 2,
                                overflow = TextOverflow.Ellipsis
                            )
                            val diagSuffix = if (chDiagrams.isNotEmpty()) " • ${chDiagrams.size} Diagram" else ""
                            Text(
                                text = "${ch.unitName.ifBlank { "Chapter" }} • ${ch.topics.size} Topics$diagSuffix",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        SyllabusScopePill(ch.syllabusScope)
                    }
                }
            }
        }

        // Subject Cards
        item {
            Text(
                text = "Subjects (${filteredSubjects.size})",
                style = MaterialTheme.typography.titleSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                fontWeight = FontWeight.Bold
            )
        }

        items(filteredSubjects, key = { it.id }) { subject ->
            val subjChapters = examFilteredChapters.filter { it.subjectId == subject.id }
            val doneCount = subjChapters.count { it.id in completedIds }
            val topicCount = subjChapters.sumOf { it.topics.size }
            val progress = if (subjChapters.isEmpty()) 0f else doneCount.toFloat() / subjChapters.size

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(16.dp))
                    .clickable { onOpenSubject(subject.id) }
                    .testTag("subject_card_${subject.id}"),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            modifier = Modifier
                                .size(46.dp)
                                .clip(RoundedCornerShape(12.dp))
                                .background(MaterialTheme.colorScheme.primaryContainer),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = subjectIconFor(subject.iconName),
                                contentDescription = subject.nameEn,
                                tint = MaterialTheme.colorScheme.primary
                            )
                        }
                        Spacer(Modifier.width(12.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            BilingualHeading(subject.nameEn, subject.nameHi, langMode, maxLines = 2)
                            Spacer(Modifier.height(2.dp))
                            Text(
                                text = "${subject.category} • ${subject.weightageHint}",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.secondary
                            )
                        }
                        Column(horizontalAlignment = Alignment.End) {
                            Text(
                                text = "$doneCount/${subjChapters.size}",
                                style = MaterialTheme.typography.labelLarge,
                                color = MaterialTheme.colorScheme.primary,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = "$topicCount topics",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                    Spacer(Modifier.height(8.dp))
                    val subjectDiagCount = allDiagrams.count { it.subjectId == subject.id }
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        SyllabusScopePill(subject.syllabusScope)
                        SyllabusVerificationPill(subject.verificationStatus)
                        if (subjectDiagCount > 0) {
                            Surface(
                                color = MaterialTheme.colorScheme.tertiaryContainer,
                                shape = RoundedCornerShape(999.dp)
                            ) {
                                Text(
                                    text = "$subjectDiagCount Diagrams",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onTertiaryContainer,
                                    fontWeight = FontWeight.SemiBold,
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                                )
                            }
                        }
                    }
                    Spacer(Modifier.height(10.dp))
                    LinearProgressIndicator(
                        progress = { progress },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(6.dp)
                            .clip(RoundedCornerShape(999.dp)),
                        color = MaterialTheme.colorScheme.secondary,
                        trackColor = MaterialTheme.colorScheme.surfaceVariant
                    )
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun SubjectChaptersScreen(
    subjectId: String,
    viewModel: ExamPrepViewModel,
    onBack: () -> Unit,
    onOpenChapter: (String) -> Unit
) {
    val allSubjects by viewModel.allSubjects.collectAsStateWithLifecycle()
    val subject = remember(allSubjects, subjectId) {
        allSubjects.firstOrNull { it.id == subjectId } ?: SyllabusSeedData.subjectById(subjectId)
    }
    val langMode by viewModel.languageMode.collectAsStateWithLifecycle()
    val allChapters by viewModel.allChapters.collectAsStateWithLifecycle()
    val allDiagrams by viewModel.allDiagrams.collectAsStateWithLifecycle()
    val profile by viewModel.userProfile.collectAsStateWithLifecycle()
    val selectedExam by viewModel.selectedSyllabusExamFilter.collectAsStateWithLifecycle()
    val completedIds = profile?.completedChapterIds.orEmpty().toSet()

    var searchQuery by remember { mutableStateOf("") }

    val subjectChapters = remember(allChapters, subjectId, selectedExam, searchQuery) {
        allChapters
            .filter { it.subjectId == subjectId && it.matchesExam(selectedExam) && it.matchesSearch(searchQuery) }
            .sortedBy { it.orderIndex }
    }

    val groupedByUnit = remember(subjectChapters) {
        subjectChapters.groupBy { it.unitName.ifBlank { "Core Chapters" } }
    }

    val completedCount = remember(subjectChapters, completedIds) {
        subjectChapters.count { it.id in completedIds }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(
                            text = bilingualLabel(subject.nameEn, subject.nameHi, langMode).lines().first(),
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        Text(
                            text = "${subjectChapters.size} Chapters • $completedCount Completed",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onBack, modifier = Modifier.testTag("subject_chapters_back_btn")) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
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
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                SyllabusExamFilterRow(
                    selectedExam = selectedExam,
                    onSelectExam = { viewModel.setSyllabusExamFilter(it) }
                )
            }

            item {
                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = { searchQuery = it },
                    placeholder = { Text("Filter chapters & topics in ${subject.nameEn}...") },
                    leadingIcon = { Icon(Icons.Filled.Search, contentDescription = null) },
                    trailingIcon = {
                        if (searchQuery.isNotEmpty()) {
                            IconButton(onClick = { searchQuery = "" }) {
                                Icon(Icons.Filled.Clear, contentDescription = "Clear filter")
                            }
                        }
                    },
                    singleLine = true,
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("subject_chapter_search")
                )
            }

            if (subjectChapters.isEmpty()) {
                item {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(14.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Text(
                                text = "No chapters match the current filter",
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = "Try switching the exam filter back to All Exams or clearing the search box.",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            } else {
                var runningNumber = 0
                groupedByUnit.forEach { (unitTitle, unitChapters) ->
                    item(key = "unit_$unitTitle") {
                        Surface(
                            color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.7f),
                            shape = RoundedCornerShape(10.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = unitTitle,
                                    style = MaterialTheme.typography.labelLarge,
                                    color = MaterialTheme.colorScheme.onSecondaryContainer,
                                    fontWeight = FontWeight.Bold,
                                    modifier = Modifier.weight(1f)
                                )
                                Text(
                                    text = "${unitChapters.size} Ch",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onSecondaryContainer
                                )
                            }
                        }
                    }

                    items(unitChapters, key = { it.id }) { chapter ->
                        runningNumber += 1
                        val chNum = if (chapter.orderIndex > 0) chapter.orderIndex else runningNumber
                        val isDone = chapter.id in completedIds
                        val diagCount = allDiagrams.count { it.chapterId == chapter.id }
                        ChapterListCard(
                            chapter = chapter,
                            chapterNumber = chNum,
                            isDone = isDone,
                            diagramCount = diagCount,
                            langMode = langMode,
                            onClick = { onOpenChapter(chapter.id) }
                        )
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun ChapterListCard(
    chapter: SyllabusChapter,
    chapterNumber: Int,
    isDone: Boolean,
    diagramCount: Int,
    langMode: com.example.data.model.LanguageMode,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .clickable(onClick = onClick)
            .testTag("chapter_card_${chapter.id}"),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Row(
            modifier = Modifier.padding(14.dp),
            verticalAlignment = Alignment.Top
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Icon(
                    imageVector = if (isDone) Icons.Filled.CheckCircle else Icons.Filled.RadioButtonUnchecked,
                    contentDescription = if (isDone) "Completed" else "Incomplete",
                    tint = if (isDone) StatusSuccess else MaterialTheme.colorScheme.outline,
                    modifier = Modifier.padding(top = 2.dp)
                )
                Spacer(Modifier.height(4.dp))
                Text(
                    text = "Ch $chapterNumber",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.primary,
                    fontWeight = FontWeight.Bold
                )
            }
            Spacer(Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                BilingualHeading(chapter.titleEn, chapter.titleHi, langMode)
                Spacer(Modifier.height(6.dp))
                Text(
                    text = bilingualLabel(chapter.summaryEn, chapter.summaryHi, langMode),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 3,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(Modifier.height(8.dp))
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    if (chapter.topics.isNotEmpty()) {
                        Surface(
                            color = MaterialTheme.colorScheme.primaryContainer,
                            shape = RoundedCornerShape(8.dp)
                        ) {
                            Text(
                                text = "${chapter.topics.size} Topics",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onPrimaryContainer,
                                fontWeight = FontWeight.SemiBold,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                            )
                        }
                    }
                    if (diagramCount > 0) {
                        Surface(
                            color = MaterialTheme.colorScheme.tertiaryContainer,
                            shape = RoundedCornerShape(8.dp)
                        ) {
                            Text(
                                text = if (diagramCount == 1) "1 Diagram" else "$diagramCount Diagrams",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onTertiaryContainer,
                                fontWeight = FontWeight.SemiBold,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                            )
                        }
                    }
                    if (chapter.normalRanges.isNotEmpty()) {
                        Surface(
                            color = MaterialTheme.colorScheme.secondaryContainer,
                            shape = RoundedCornerShape(8.dp)
                        ) {
                            Text(
                                text = "${chapter.normalRanges.size} Ranges",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSecondaryContainer,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                            )
                        }
                    }
                    if (chapter.highYieldPointsEn.isNotEmpty()) {
                        Surface(
                            color = StatusWarningContainer,
                            shape = RoundedCornerShape(8.dp)
                        ) {
                            Text(
                                text = "${chapter.highYieldPointsEn.size} Examiner Pts",
                                style = MaterialTheme.typography.labelSmall,
                                color = StatusOnWarningContainer,
                                fontWeight = FontWeight.SemiBold,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                            )
                        }
                    }
                    SyllabusScopePill(chapter.syllabusScope)
                    SyllabusVerificationPill(chapter.verificationStatus)
                }
            }
        }
    }
}
