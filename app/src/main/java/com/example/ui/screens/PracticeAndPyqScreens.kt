package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.BookmarkBorder
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableDoubleStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.data.curriculum.SyllabusSeedData
import com.example.data.model.DifficultyLevel
import com.example.data.model.INDIAN_MLT_EXAMS
import com.example.data.model.VerificationStatus
import com.example.ui.components.DifficultyBadge
import com.example.ui.components.McqOptionCard
import com.example.ui.components.McqOptionVisualState
import com.example.ui.components.VerificationBadge
import com.example.ui.components.bilingualLabel
import com.example.ui.theme.LocalIsDarkTheme
import com.example.ui.theme.StatusError
import com.example.ui.theme.StatusErrorOnDark
import com.example.ui.theme.StatusOnWarningContainer
import com.example.ui.theme.StatusSuccess
import com.example.ui.theme.StatusSuccessOnDark
import com.example.ui.theme.StatusWarning
import com.example.ui.theme.StatusWarningContainer
import com.example.viewmodel.ExamPrepViewModel

@Composable
fun PracticeHubScreen(
    viewModel: ExamPrepViewModel,
    onStartPracticeRunner: () -> Unit,
    onOpenMockSetup: () -> Unit,
    onOpenPyqs: () -> Unit,
    onOpenWrongNotebook: () -> Unit
) {
    val allQuestions by viewModel.allQuestions.collectAsStateWithLifecycle()
    val wrongAnswers by viewModel.wrongAnswers.collectAsStateWithLifecycle()
    val langMode by viewModel.languageMode.collectAsStateWithLifecycle()
    val isPreparingSession by viewModel.isPreparingSession.collectAsStateWithLifecycle()

    var selectedSubject by remember { mutableStateOf("all") }
    var selectedDifficulty by remember { mutableStateOf<DifficultyLevel?>(null) }
    var selectedCount by remember { mutableIntStateOf(20) }
    var negativeMarking by remember { mutableDoubleStateOf(0.25) }

    val matchingCount = remember(allQuestions, selectedSubject, selectedDifficulty) {
        allQuestions.count { q ->
            (selectedSubject == "all" || q.subjectId == selectedSubject) &&
                (selectedDifficulty == null || q.difficulty == selectedDifficulty)
        }
    }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            Text(
                text = "MCQ Practice & Exam Bank",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = "Instant option-by-option explanations in Hindi & English",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

        // Quick Action Row: Mock Test, PYQs, Wrong Notebook
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Button(onClick = onOpenMockSetup, modifier = Modifier.weight(1f).testTag("open_mock_setup_btn")) {
                    Text("Mock Test", maxLines = 1)
                }
                OutlinedButton(onClick = onOpenPyqs, modifier = Modifier.weight(1f).testTag("open_pyqs_btn")) {
                    Text("PYQ Papers", maxLines = 1)
                }
                OutlinedButton(onClick = onOpenWrongNotebook, modifier = Modifier.weight(1f)) {
                    Text("Wrong (${wrongAnswers.count { !it.mastered }})", maxLines = 1)
                }
            }
        }

        // Daily Test Size (20, 50, 100, 200)
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
            ) {
                Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text("1. Daily Test Length (MCQs)", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        listOf(20, 50, 100, 200).forEach { count ->
                            FilterChip(
                                selected = selectedCount == count,
                                onClick = { selectedCount = count },
                                label = { Text("$count Qs") }
                            )
                        }
                    }

                    Text("2. Difficulty Level", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        item {
                            FilterChip(
                                selected = selectedDifficulty == null,
                                onClick = { selectedDifficulty = null },
                                label = { Text("All Levels") }
                            )
                        }
                        items(DifficultyLevel.entries) { diff ->
                            FilterChip(
                                selected = selectedDifficulty == diff,
                                onClick = { selectedDifficulty = diff },
                                label = { Text(if (langMode == com.example.data.model.LanguageMode.HINDI) diff.labelHi else diff.labelEn) }
                            )
                        }
                    }

                    Text("3. Negative Marking Preset", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        items(
                            listOf(
                                0.0 to "No Negative (MP5/NHM)",
                                0.25 to "-0.25 (ESIC)",
                                0.33 to "-0.33 (AIIMS/RRB)"
                            )
                        ) { (valNeg, lbl) ->
                            FilterChip(
                                selected = negativeMarking == valNeg,
                                onClick = { negativeMarking = valNeg },
                                label = { Text(lbl) }
                            )
                        }
                    }

                    Text("4. Filter by Subject", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        item {
                            FilterChip(
                                selected = selectedSubject == "all",
                                onClick = { selectedSubject = "all" },
                                label = { Text("All Subjects (${allQuestions.size})") }
                            )
                        }
                        items(viewModel.subjects) { subj ->
                            FilterChip(
                                selected = selectedSubject == subj.id,
                                onClick = { selectedSubject = subj.id },
                                label = { Text(subj.nameEn) }
                            )
                        }
                    }

                    Button(
                        onClick = {
                            viewModel.startDatabaseFirstSession(
                                title = "MCQ Practice ($selectedCount Qs)",
                                examCode = "PRACTICE",
                                mode = "practice",
                                subjectFilter = selectedSubject,
                                difficultyFilter = selectedDifficulty,
                                requestedCount = selectedCount,
                                negativeMarking = negativeMarking,
                                durationMinutes = 30,
                                onReady = onStartPracticeRunner
                            )
                        },
                        enabled = !isPreparingSession,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(50.dp)
                            .testTag("start_practice_button")
                    ) {
                        if (isPreparingSession) {
                            CircularProgressIndicator(modifier = Modifier.size(18.dp), strokeWidth = 2.dp)
                            Spacer(Modifier.width(8.dp))
                            Text("Loading Cached MCQs...")
                        } else {
                            Icon(Icons.Filled.PlayArrow, contentDescription = null)
                            Spacer(Modifier.width(6.dp))
                            Text("Start Practice (${minOf(selectedCount, matchingCount.coerceAtLeast(1))} Available Now)")
                        }
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PyqPapersScreen(
    viewModel: ExamPrepViewModel,
    onBack: () -> Unit,
    onStartRunner: () -> Unit
) {
    val allQuestions by viewModel.allQuestions.collectAsStateWithLifecycle()
    val langMode by viewModel.languageMode.collectAsStateWithLifecycle()

    var selectedExam by remember { mutableStateOf("ALL") }
    var selectedStatus by remember { mutableStateOf<VerificationStatus?>(null) }
    var selectedYear by remember { mutableStateOf<Int?>(null) }

    val availableYears = remember(allQuestions) {
        allQuestions.map { it.examYear }.distinct().sortedDescending()
    }

    val filtered = remember(allQuestions, selectedExam, selectedStatus, selectedYear) {
        allQuestions.filter { q ->
            (selectedExam == "ALL" || q.examCode == selectedExam) &&
                (selectedStatus == null || q.verificationStatus == selectedStatus) &&
                (selectedYear == null || q.examYear == selectedYear)
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Previous Year & Exam Papers") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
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
            // Honest Integrity Banner
            item {
                Card(
                    colors = CardDefaults.cardColors(
                        containerColor = StatusWarningContainer,
                        contentColor = StatusOnWarningContainer
                    ),
                    shape = RoundedCornerShape(14.dp)
                ) {
                    Row(Modifier.padding(12.dp), verticalAlignment = Alignment.Top) {
                        Icon(Icons.Filled.Info, contentDescription = null, tint = StatusWarning, modifier = Modifier.size(20.dp))
                        Spacer(Modifier.width(8.dp))
                        Text(
                            text = "Authenticity Policy: Verified Official PYQs and Memory-Based / Exam Pattern questions are strictly separated. Admins can upload verified official papers with exact source citations in the Admin Panel.",
                            style = MaterialTheme.typography.bodySmall,
                            color = StatusOnWarningContainer
                        )
                    }
                }
            }

            // Exam Filter
            item {
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    item {
                        FilterChip(
                            selected = selectedExam == "ALL",
                            onClick = { selectedExam = "ALL" },
                            label = { Text("All Exams") }
                        )
                    }
                    items(INDIAN_MLT_EXAMS) { exam ->
                        FilterChip(
                            selected = selectedExam == exam.code,
                            onClick = { selectedExam = exam.code },
                            label = { Text(exam.nameEn.substringBefore(" Lab")) }
                        )
                    }
                }
            }

            // Verification Status Filter
            item {
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    item {
                        FilterChip(
                            selected = selectedStatus == null,
                            onClick = { selectedStatus = null },
                            label = { Text("All Types") }
                        )
                    }
                    items(VerificationStatus.entries) { st ->
                        FilterChip(
                            selected = selectedStatus == st,
                            onClick = { selectedStatus = st },
                            label = { Text(st.labelEn) }
                        )
                    }
                }
            }

            // Year Filter
            item {
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    item {
                        FilterChip(
                            selected = selectedYear == null,
                            onClick = { selectedYear = null },
                            label = { Text("All Years") }
                        )
                    }
                    items(availableYears) { yr ->
                        FilterChip(
                            selected = selectedYear == yr,
                            onClick = { selectedYear = yr },
                            label = { Text("$yr") }
                        )
                    }
                }
            }

            if (filtered.isNotEmpty()) {
                item {
                    Button(
                        onClick = {
                            viewModel.startPracticeOrMockSession(
                                title = "PYQ Paper (${filtered.size} Qs)",
                                examCode = if (selectedExam == "ALL") "MP_GROUP_5" else selectedExam,
                                mode = "pyq",
                                subjectFilter = null,
                                difficultyFilter = null,
                                requestedCount = filtered.size,
                                negativeMarking = 0.0,
                                durationMinutes = 30,
                                customQuestions = filtered
                            )
                            onStartRunner()
                        },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Icon(Icons.Filled.PlayArrow, contentDescription = null)
                        Spacer(Modifier.width(6.dp))
                        Text("Attempt Filtered Set (${filtered.size} Questions)")
                    }
                }
            } else {
                item {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                    ) {
                        Text(
                            text = "No questions match this exact filter yet. Verified Official PYQs appear here as admins upload verified papers via the Admin Panel.",
                            style = MaterialTheme.typography.bodyMedium,
                            modifier = Modifier.padding(16.dp)
                        )
                    }
                }
            }

            items(filtered, key = { it.id }) { q ->
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(14.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                ) {
                    Column(Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            VerificationBadge(q.verificationStatus)
                            Text(
                                text = "${q.examCode.replace('_', ' ')} • ${q.examYear}",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.secondary
                            )
                        }
                        Text(
                            text = bilingualLabel(q.questionEn, q.questionHi, langMode),
                            style = MaterialTheme.typography.bodyMedium,
                            fontWeight = FontWeight.SemiBold
                        )
                        val answerColor = if (LocalIsDarkTheme.current) StatusSuccessOnDark else StatusSuccess
                        Text(
                            text = "Answer: ${q.optionText(q.correctIndex, langMode)}",
                            style = MaterialTheme.typography.bodySmall,
                            color = answerColor,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = bilingualLabel(q.explanationEn, q.explanationHi, langMode),
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun InteractivePracticeRunnerScreen(
    viewModel: ExamPrepViewModel,
    onBack: () -> Unit,
    onAskAiExplain: (String) -> Unit
) {
    val session by viewModel.activeSession.collectAsStateWithLifecycle()
    val langMode by viewModel.languageMode.collectAsStateWithLifecycle()
    val bookmarks by viewModel.bookmarks.collectAsStateWithLifecycle()

    val config = session
    if (config == null || config.questions.isEmpty()) {
        Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Text("No active practice session")
        }
        return
    }

    var currentIndex by remember { mutableIntStateOf(0) }
    val selectedMap = remember { mutableStateMapOf<Int, Int>() }
    var finished by remember { mutableStateOf(false) }

    val question = config.questions[currentIndex]
    val picked = selectedMap[currentIndex]
    val isBookmarked = bookmarks.any { it.itemId == question.id && it.itemType == "mcq" }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("${config.title} (${currentIndex + 1}/${config.questions.size})") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                },
                actions = {
                    IconButton(onClick = {
                        viewModel.toggleBookmark(question.id, "mcq", question.subjectId, question.questionEn, question.questionHi)
                    }) {
                        Icon(
                            if (isBookmarked) Icons.Filled.Bookmark else Icons.Filled.BookmarkBorder,
                            contentDescription = "Bookmark Question"
                        )
                    }
                }
            )
        }
    ) { padding ->
        if (finished) {
            val correct = selectedMap.count { (i, ans) -> config.questions[i].correctIndex == ans }
            val wrong = selectedMap.size - correct
            val score = correct - (wrong * config.negativeMarking)
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Icon(Icons.Filled.CheckCircle, contentDescription = null, tint = StatusSuccess, modifier = Modifier.size(64.dp))
                Spacer(Modifier.height(12.dp))
                Text("Practice Completed!", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
                Spacer(Modifier.height(8.dp))
                Text("Score: ${"%.2f".format(score)} / ${config.questions.size}", style = MaterialTheme.typography.titleLarge, color = MaterialTheme.colorScheme.primary)
                Text("Correct: $correct  |  Wrong: $wrong  |  Skipped: ${config.questions.size - selectedMap.size}")
                Spacer(Modifier.height(20.dp))
                Button(onClick = onBack, modifier = Modifier.fillMaxWidth()) {
                    Text("Done & Back to Practice Hub")
                }
            }
        } else {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                item {
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        VerificationBadge(question.verificationStatus)
                        DifficultyBadge(question.difficulty)
                    }
                    Spacer(Modifier.height(10.dp))
                    Text(
                        text = "Q${currentIndex + 1}. ${bilingualLabel(question.questionEn, question.questionHi, langMode)}",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.SemiBold
                    )
                }

                items(4) { optIdx ->
                    val isSelected = picked == optIdx
                    val isCorrectOpt = optIdx == question.correctIndex
                    val showFeedback = picked != null

                    val optionState = when {
                        showFeedback && isCorrectOpt -> McqOptionVisualState.CORRECT
                        showFeedback && isSelected && !isCorrectOpt -> McqOptionVisualState.INCORRECT
                        else -> McqOptionVisualState.UNSELECTED
                    }

                    McqOptionCard(
                        optionIndex = optIdx,
                        optionText = question.optionText(optIdx, langMode),
                        state = optionState,
                        enabled = picked == null,
                        onClick = {
                            if (picked == null) {
                                selectedMap[currentIndex] = optIdx
                                if (optIdx != question.correctIndex) {
                                    viewModel.recordWrongAnswer(question, optIdx)
                                }
                            }
                        },
                        optionNote = if (showFeedback) question.optionNotesEn.getOrNull(optIdx) else null,
                        testTagPrefix = "practice_option_$optIdx"
                    )
                }

                if (picked != null) {
                    item {
                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            colors = CardDefaults.cardColors(
                                containerColor = MaterialTheme.colorScheme.primaryContainer,
                                contentColor = MaterialTheme.colorScheme.onPrimaryContainer
                            ),
                            shape = RoundedCornerShape(14.dp)
                        ) {
                            Column(Modifier.padding(14.dp)) {
                                Text(
                                    text = "Detailed Explanation",
                                    style = MaterialTheme.typography.titleSmall,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.onPrimaryContainer
                                )
                                Spacer(Modifier.height(4.dp))
                                Text(
                                    text = bilingualLabel(question.explanationEn, question.explanationHi, langMode),
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onPrimaryContainer
                                )
                                if (picked != question.correctIndex) {
                                    Spacer(Modifier.height(8.dp))
                                    OutlinedButton(onClick = {
                                        onAskAiExplain(
                                            "I got this MCQ wrong. Question: '${question.questionEn}'. I chose '${question.optionText(picked, langMode)}', but the correct answer is '${question.optionText(question.correctIndex, langMode)}'. Please explain why in simple Hindi and English."
                                        )
                                    }) {
                                        Icon(Icons.Filled.AutoAwesome, contentDescription = null, modifier = Modifier.size(16.dp))
                                        Spacer(Modifier.width(6.dp))
                                        Text("Explain My Mistake with AI Tutor")
                                    }
                                }
                            }
                        }
                    }
                }

                item {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        OutlinedButton(
                            onClick = { if (currentIndex > 0) currentIndex-- },
                            enabled = currentIndex > 0,
                            modifier = Modifier.weight(1f)
                        ) {
                            Text("Previous")
                        }
                        Button(
                            onClick = {
                                if (currentIndex < config.questions.lastIndex) {
                                    currentIndex++
                                } else {
                                    viewModel.submitTestSession(config, selectedMap.toMap(), 120)
                                    finished = true
                                }
                            },
                            modifier = Modifier.weight(1f).testTag("practice_next_button")
                        ) {
                            Text(if (currentIndex < config.questions.lastIndex) "Next" else "Finish & Save")
                        }
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WrongAnswerNotebookScreen(
    viewModel: ExamPrepViewModel,
    onBack: () -> Unit,
    onAskAi: (String) -> Unit
) {
    val wrongAnswers by viewModel.wrongAnswers.collectAsStateWithLifecycle()
    val langMode by viewModel.languageMode.collectAsStateWithLifecycle()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Wrong Answer Notebook") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->
        if (wrongAnswers.isEmpty()) {
            Box(Modifier.fillMaxSize().padding(padding), contentAlignment = Alignment.Center) {
                Text("No incorrect answers recorded yet! Great accuracy.")
            }
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxSize().padding(padding),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                items(wrongAnswers, key = { it.id }) { entry ->
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                    ) {
                        Column(Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = SyllabusSeedData.subjectById(entry.subjectId).nameEn,
                                    style = MaterialTheme.typography.labelMedium,
                                    color = MaterialTheme.colorScheme.primary
                                )
                                val isDark = LocalIsDarkTheme.current
                                Text(
                                    text = if (entry.mastered) "Mastered" else "Missed ${entry.wrongCount}x",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = if (entry.mastered) {
                                        if (isDark) StatusSuccessOnDark else StatusSuccess
                                    } else {
                                        if (isDark) StatusErrorOnDark else StatusError
                                    },
                                    fontWeight = FontWeight.Bold
                                )
                            }
                            Text(bilingualLabel(entry.questionEn, entry.questionHi, langMode), style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.SemiBold)
                            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                OutlinedButton(onClick = { viewModel.markWrongAnswerMastered(entry.id, !entry.mastered) }) {
                                    Text(if (entry.mastered) "Need Review" else "Mark Mastered")
                                }
                                OutlinedButton(onClick = {
                                    onAskAi("Explain this MLT question clearly in Hindi & English: ${entry.questionEn}")
                                }) {
                                    Text("Ask AI")
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BookmarksScreen(
    viewModel: ExamPrepViewModel,
    onBack: () -> Unit,
    onOpenChapter: (String) -> Unit,
    onOpenTopic: (String, String) -> Unit = { _, _ -> },
    onOpenDiagram: (String) -> Unit = {}
) {
    val bookmarks by viewModel.bookmarks.collectAsStateWithLifecycle()
    val allDiagrams by viewModel.allDiagrams.collectAsStateWithLifecycle()
    val langMode by viewModel.languageMode.collectAsStateWithLifecycle()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Saved Bookmarks (${bookmarks.size})") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->
        if (bookmarks.isEmpty()) {
            Box(Modifier.fillMaxSize().padding(padding), contentAlignment = Alignment.Center) {
                Text("Bookmark chapters, topics, MCQs, or diagrams for quick revision.")
            }
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxSize().padding(padding),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                items(bookmarks, key = { it.id }) { bm ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable {
                                when (bm.itemType) {
                                    "chapter" -> onOpenChapter(bm.itemId)
                                    "topic" -> {
                                        val parts = bm.itemId.split("::")
                                        if (parts.size == 2) onOpenTopic(parts[0], parts[1])
                                    }
                                    "diagram" -> {
                                        val linked = allDiagrams.firstOrNull { it.id == bm.itemId }
                                        if (linked != null && linked.chapterId.isNotBlank() && linked.topicId.isNotBlank()) {
                                            onOpenTopic(linked.chapterId, linked.topicId)
                                        } else {
                                            onOpenDiagram(bm.itemId)
                                        }
                                    }
                                }
                            },
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                    ) {
                        Row(
                            modifier = Modifier.padding(14.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Surface(
                                    color = MaterialTheme.colorScheme.secondaryContainer,
                                    shape = RoundedCornerShape(6.dp)
                                ) {
                                    Text(
                                        bm.itemType.uppercase(),
                                        style = MaterialTheme.typography.labelSmall,
                                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                    )
                                }
                                Spacer(Modifier.height(4.dp))
                                Text(bilingualLabel(bm.titleEn, bm.titleHi, langMode), style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.SemiBold)
                            }
                            IconButton(onClick = {
                                viewModel.toggleBookmark(bm.itemId, bm.itemType, bm.subjectId, bm.titleEn, bm.titleHi)
                            }) {
                                Icon(Icons.Filled.Delete, contentDescription = "Remove Bookmark", tint = StatusError)
                            }
                        }
                    }
                }
            }
        }
    }
}
