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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Flag
import androidx.compose.material.icons.filled.GridView
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.data.curriculum.SyllabusSeedData
import com.example.data.model.INDIAN_MLT_EXAMS
import com.example.ui.components.McqOptionCard
import com.example.ui.components.McqOptionVisualState
import com.example.ui.components.bilingualLabel
import com.example.ui.theme.ClinicalTealSecondary
import com.example.ui.theme.LocalIsDarkTheme
import com.example.ui.theme.StatusError
import com.example.ui.theme.StatusErrorContainer
import com.example.ui.theme.StatusErrorOnDark
import com.example.ui.theme.StatusOnErrorContainer
import com.example.ui.theme.StatusReviewPurple
import com.example.ui.theme.StatusSuccess
import com.example.ui.theme.StatusSuccessOnDark
import com.example.viewmodel.ExamPrepViewModel
import kotlinx.coroutines.delay

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MockTestSetupScreen(
    viewModel: ExamPrepViewModel,
    onBack: () -> Unit,
    onLaunchMock: () -> Unit
) {
    val allQuestions by viewModel.allQuestions.collectAsStateWithLifecycle()
    val isPreparingSession by viewModel.isPreparingSession.collectAsStateWithLifecycle()
    var selectedExam by remember { mutableStateOf(INDIAN_MLT_EXAMS.first()) }
    var durationMinutes by remember { mutableIntStateOf(15) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Timed Mock Test Simulator") },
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
            item {
                Text("Select Indian MLT Exam Pattern", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
            }
            items(INDIAN_MLT_EXAMS) { exam ->
                val isSelected = selectedExam.code == exam.code
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { selectedExam = exam },
                    shape = RoundedCornerShape(16.dp),
                    border = if (isSelected) BorderStroke(2.dp, MaterialTheme.colorScheme.primary) else null,
                    colors = CardDefaults.cardColors(
                        containerColor = if (isSelected) MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.4f)
                        else MaterialTheme.colorScheme.surface
                    )
                ) {
                    Column(Modifier.padding(14.dp)) {
                        Text(exam.nameEn, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                        Text(exam.nameHi, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.secondary)
                        Spacer(Modifier.height(4.dp))
                        Text(exam.subtitle, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                }
            }
            item {
                Text("Timer Duration", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                Spacer(Modifier.height(6.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    listOf(10, 15, 30, 60).forEach { min ->
                        FilterChip(
                            selected = durationMinutes == min,
                            onClick = { durationMinutes = min },
                            label = { Text("$min min") }
                        )
                    }
                }
            }
            item {
                Button(
                    onClick = {
                        viewModel.startDatabaseFirstSession(
                            title = "${selectedExam.nameEn} Mock",
                            examCode = selectedExam.code,
                            mode = "mock",
                            subjectFilter = null,
                            difficultyFilter = null,
                            requestedCount = allQuestions.size.coerceAtMost(25),
                            negativeMarking = selectedExam.defaultNegativeMarking,
                            durationMinutes = durationMinutes,
                            onReady = onLaunchMock
                        )
                    },
                    enabled = !isPreparingSession,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp)
                        .testTag("start_mock_test_button")
                ) {
                    if (isPreparingSession) {
                        CircularProgressIndicator(modifier = Modifier.size(18.dp), strokeWidth = 2.dp)
                        Spacer(Modifier.width(8.dp))
                        Text("Preparing Mock Test...")
                    } else {
                        Icon(Icons.Filled.Timer, contentDescription = null)
                        Spacer(Modifier.width(8.dp))
                        Text("Begin Real Exam Simulation")
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun MockTestRunnerScreen(
    viewModel: ExamPrepViewModel,
    onBack: () -> Unit,
    onCompleted: () -> Unit
) {
    val session by viewModel.activeSession.collectAsStateWithLifecycle()
    val langMode by viewModel.languageMode.collectAsStateWithLifecycle()
    val config = session
    if (config == null || config.questions.isEmpty()) {
        Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Text("No active mock test")
        }
        return
    }

    var currentIndex by remember { mutableIntStateOf(0) }
    var secondsLeft by remember(config) { mutableIntStateOf(config.durationSeconds) }
    var submitted by remember { mutableStateOf(false) }
    var showPalette by remember { mutableStateOf(false) }

    val selectedAnswers = remember { mutableStateMapOf<Int, Int>() }
    val markedForReview = remember { mutableStateMapOf<Int, Boolean>() }
    val visited = remember { mutableStateMapOf(0 to true) }

    fun finishAndSubmit() {
        if (submitted) return
        submitted = true
        val elapsed = (config.durationSeconds - secondsLeft).coerceAtLeast(1)
        viewModel.submitTestSession(config, selectedAnswers.toMap(), elapsed)
        onCompleted()
    }

    // Countdown timer with automatic submission on 00:00
    LaunchedEffect(config, submitted) {
        while (!submitted && secondsLeft > 0) {
            delay(1000L)
            secondsLeft -= 1
        }
        if (!submitted && secondsLeft <= 0) {
            finishAndSubmit()
        }
    }

    val question = config.questions[currentIndex]
    val minutesStr = "%02d:%02d".format(secondsLeft / 60, secondsLeft % 60)
    val isMarked = currentIndex in markedForReview

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(config.examCode.replace('_', ' '), style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                        Text("Q ${currentIndex + 1} / ${config.questions.size} • Neg: -${config.negativeMarking}", style = MaterialTheme.typography.labelSmall)
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Exit")
                    }
                },
                actions = {
                    Surface(
                        color = if (secondsLeft <= 60) StatusErrorContainer else MaterialTheme.colorScheme.primaryContainer,
                        shape = RoundedCornerShape(999.dp)
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                Icons.Filled.Timer,
                                contentDescription = "Time Left",
                                tint = if (secondsLeft <= 60) StatusError else MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(Modifier.width(4.dp))
                            Text(
                                text = minutesStr,
                                style = MaterialTheme.typography.labelLarge,
                                color = if (secondsLeft <= 60) StatusOnErrorContainer else MaterialTheme.colorScheme.onPrimaryContainer
                            )
                        }
                    }
                    IconButton(
                        onClick = { showPalette = true },
                        modifier = Modifier.testTag("mock_palette_button")
                    ) {
                        Icon(Icons.Filled.GridView, contentDescription = "Question Palette")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            LazyColumn(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                item {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = SyllabusSeedData.subjectById(question.subjectId).nameEn,
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.secondary
                        )
                        FilterChip(
                            selected = isMarked,
                            onClick = {
                                if (isMarked) markedForReview.remove(currentIndex)
                                else markedForReview[currentIndex] = true
                            },
                            leadingIcon = { Icon(Icons.Filled.Flag, contentDescription = null, modifier = Modifier.size(16.dp)) },
                            label = { Text(if (isMarked) "Marked" else "Mark for Review") },
                            modifier = Modifier.testTag("mock_mark_review_chip")
                        )
                    }
                    Spacer(Modifier.height(8.dp))
                    Text(
                        text = "Q${currentIndex + 1}. ${bilingualLabel(question.questionEn, question.questionHi, langMode)}",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.SemiBold
                    )
                }

                items(4) { optIdx ->
                    val isSelected = selectedAnswers[currentIndex] == optIdx
                    McqOptionCard(
                        optionIndex = optIdx,
                        optionText = question.optionText(optIdx, langMode),
                        state = if (isSelected) McqOptionVisualState.SELECTED else McqOptionVisualState.UNSELECTED,
                        enabled = true,
                        onClick = { selectedAnswers[currentIndex] = optIdx },
                        testTagPrefix = "mock_option_$optIdx"
                    )
                }
            }

            Spacer(Modifier.height(10.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                OutlinedButton(
                    onClick = {
                        if (currentIndex > 0) {
                            currentIndex--
                            visited[currentIndex] = true
                        }
                    },
                    enabled = currentIndex > 0,
                    modifier = Modifier.weight(1f)
                ) {
                    Text("Prev")
                }
                OutlinedButton(
                    onClick = { selectedAnswers.remove(currentIndex) },
                    modifier = Modifier.weight(1f)
                ) {
                    Text("Clear")
                }
                if (currentIndex < config.questions.lastIndex) {
                    Button(
                        onClick = {
                            currentIndex++
                            visited[currentIndex] = true
                        },
                        modifier = Modifier.weight(1f).testTag("mock_next_button")
                    ) {
                        Text("Next")
                    }
                } else {
                    Button(
                        onClick = { finishAndSubmit() },
                        colors = ButtonDefaults.buttonColors(containerColor = StatusSuccess),
                        modifier = Modifier.weight(1f).testTag("mock_submit_button")
                    ) {
                        Text("Submit")
                    }
                }
            }
        }
    }

    if (showPalette) {
        ModalBottomSheet(onDismissRequest = { showPalette = false }) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text("Question Palette", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                Text(
                    "Green: Answered • Purple: Marked • Red: Skipped • Gray: Not Visited",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    config.questions.indices.forEach { idx ->
                        val answered = idx in selectedAnswers
                        val marked = idx in markedForReview
                        val wasVisited = idx in visited
                        val bg = when {
                            answered && marked -> ClinicalTealSecondary
                            marked -> StatusReviewPurple
                            answered -> StatusSuccess
                            wasVisited -> StatusError
                            else -> MaterialTheme.colorScheme.surfaceVariant
                        }
                        val fg = if (answered || marked || wasVisited) Color.White else MaterialTheme.colorScheme.onSurface
                        Box(
                            modifier = Modifier
                                .size(42.dp)
                                .clip(CircleShape)
                                .background(bg)
                                .clickable {
                                    currentIndex = idx
                                    visited[idx] = true
                                    showPalette = false
                                },
                            contentAlignment = Alignment.Center
                        ) {
                            Text("${idx + 1}", color = fg, fontWeight = FontWeight.Bold)
                        }
                    }
                }
                Button(
                    onClick = {
                        showPalette = false
                        finishAndSubmit()
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = StatusSuccess),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Submit Exam Now (${selectedAnswers.size}/${config.questions.size} Answered)")
                }
                Spacer(Modifier.height(16.dp))
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MockResultScreen(
    viewModel: ExamPrepViewModel,
    onDone: () -> Unit
) {
    val result by viewModel.lastMockResult.collectAsStateWithLifecycle()
    val langMode by viewModel.languageMode.collectAsStateWithLifecycle()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Mock Test Performance Report") },
                navigationIcon = {
                    IconButton(onClick = onDone) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Done")
                    }
                }
            )
        }
    ) { padding ->
        val res = result
        if (res == null) {
            Box(Modifier.fillMaxSize().padding(padding), contentAlignment = Alignment.Center) {
                Text("No test results available")
            }
            return@Scaffold
        }

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // Score & Accuracy Header
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)
                ) {
                    Column(Modifier.padding(18.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(res.examCode.replace('_', ' '), style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.primary)
                        Spacer(Modifier.height(4.dp))
                        Text(
                            text = "${res.score} / ${res.maxScore.toInt()}",
                            style = MaterialTheme.typography.displaySmall,
                            fontWeight = FontWeight.ExtraBold,
                            color = MaterialTheme.colorScheme.onPrimaryContainer
                        )
                        Text(
                            text = "Accuracy: ${res.accuracyPercent}%  •  Correct: ${res.correct}  •  Wrong: ${res.wrong}  •  Skipped: ${res.totalQuestions - res.attempted}",
                            style = MaterialTheme.typography.bodySmall
                        )
                        Spacer(Modifier.height(10.dp))
                        // Genuine Peer Rank / Percentile (ONLY when >= 2 actual peer scores exist!)
                        val peer = res.peerRank
                        Surface(
                            color = MaterialTheme.colorScheme.surface,
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(Modifier.padding(10.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                                if (peer != null && peer.rank != null && peer.percentile != null) {
                                    Text(
                                        text = "Live Peer Rank: #${peer.rank} of ${peer.totalParticipants}  |  Percentile: ${peer.percentile}%",
                                        style = MaterialTheme.typography.labelLarge,
                                        color = StatusSuccess
                                    )
                                } else {
                                    Text(
                                        text = "Rank & percentile will appear once at least 2 real peer attempts are recorded for ${res.examCode.replace('_', ' ')}.",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // Subject-Wise Performance
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                ) {
                    Column(Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Text("Subject-Wise Performance", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                        res.subjectAccuracy.forEach { (subjId, pct) ->
                            Column {
                                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                                    Text(SyllabusSeedData.subjectById(subjId).nameEn, style = MaterialTheme.typography.bodySmall, fontWeight = FontWeight.SemiBold)
                                    Text("$pct%", style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.primary)
                                }
                                Spacer(Modifier.height(4.dp))
                                LinearProgressIndicator(
                                    progress = { (pct / 100.0).toFloat().coerceIn(0f, 1f) },
                                    modifier = Modifier.fillMaxWidth().height(6.dp).clip(RoundedCornerShape(999.dp))
                                )
                            }
                        }
                    }
                }
            }

            // Detailed Question Review
            item {
                Text("Question-by-Question Solutions", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
            }

            itemsIndexed(res.questions) { idx, q ->
                val userChoice = res.selectedAnswers[idx]
                val isCorrect = userChoice == q.correctIndex
                val isDark = LocalIsDarkTheme.current
                val statusColor = if (isCorrect) {
                    if (isDark) StatusSuccessOnDark else StatusSuccess
                } else {
                    if (isDark) StatusErrorOnDark else StatusError
                }
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(14.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                ) {
                    Column(Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text(
                            text = "Q${idx + 1}. ${bilingualLabel(q.questionEn, q.questionHi, langMode)}",
                            style = MaterialTheme.typography.bodyMedium,
                            fontWeight = FontWeight.SemiBold,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        (0 until 4).forEach { optIdx ->
                            val state = when {
                                optIdx == q.correctIndex -> McqOptionVisualState.CORRECT
                                userChoice == optIdx && optIdx != q.correctIndex -> McqOptionVisualState.INCORRECT
                                else -> McqOptionVisualState.UNSELECTED
                            }
                            McqOptionCard(
                                optionIndex = optIdx,
                                optionText = q.optionText(optIdx, langMode),
                                state = state,
                                enabled = false,
                                onClick = {},
                                testTagPrefix = "mock_result_${idx}_opt_$optIdx"
                            )
                        }
                        Text(
                            text = "Your Answer: ${userChoice?.let { q.optionText(it, langMode) } ?: "Skipped"}",
                            style = MaterialTheme.typography.bodySmall,
                            color = statusColor,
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

            item {
                Button(onClick = onDone, modifier = Modifier.fillMaxWidth()) {
                    Text("Back to Dashboard")
                }
            }
        }
    }
}
