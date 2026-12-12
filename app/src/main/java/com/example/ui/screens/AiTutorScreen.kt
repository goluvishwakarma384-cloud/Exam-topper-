package com.example.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.CloudDone
import androidx.compose.material.icons.filled.HourglassBottom
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material.icons.filled.School
import androidx.compose.material3.AssistChip
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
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
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.core.AiDoubtQuotaStatus
import com.example.data.model.DifficultyLevel
import com.example.data.model.LanguageMode
import com.example.data.model.QuestionItem
import com.example.data.model.SubjectInfo
import com.example.data.model.SyllabusChapter
import com.example.data.repository.SupabaseMcqRepository
import com.example.ui.components.AdminQuestionGeneratorDialog
import com.example.ui.components.DifficultyBadge
import com.example.ui.components.ErrorBannerCard
import com.example.ui.components.McqOptionCard
import com.example.ui.components.McqOptionVisualState
import com.example.ui.components.bilingualLabel
import com.example.ui.theme.StatusError
import com.example.ui.theme.StatusErrorContainer
import com.example.ui.theme.StatusOnErrorContainer
import com.example.ui.theme.StatusOnWarningContainer
import com.example.ui.theme.StatusSuccess
import com.example.ui.theme.StatusWarningContainer
import com.example.viewmodel.AiChatMessage
import com.example.viewmodel.AiMcqGenState
import com.example.viewmodel.AiTutorViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AiTutorScreen(
    aiViewModel: AiTutorViewModel,
    subjects: List<SubjectInfo>,
    chapters: List<SyllabusChapter>,
    languageMode: LanguageMode,
    pendingPrompt: String?,
    onPendingPromptConsumed: () -> Unit,
    pendingMcqRequest: Pair<String, String>? = null,
    onPendingMcqConsumed: () -> Unit = {}
) {
    val messages by aiViewModel.messages.collectAsStateWithLifecycle()
    val isBusy by aiViewModel.isChatBusy.collectAsStateWithLifecycle()
    val chatError by aiViewModel.chatError.collectAsStateWithLifecycle()
    val mcqGenState by aiViewModel.mcqGenState.collectAsStateWithLifecycle()
    val doubtQuota by aiViewModel.doubtQuota.collectAsStateWithLifecycle()

    var activeTab by remember { mutableIntStateOf(0) }
    var hiddenAdminTaps by remember { mutableIntStateOf(0) }
    var showHiddenAdminDialog by remember { mutableStateOf(false) }

    LaunchedEffect(pendingPrompt) {
        if (!pendingPrompt.isNullOrBlank()) {
            activeTab = 0
            aiViewModel.sendTutorPrompt(pendingPrompt, languageMode)
            onPendingPromptConsumed()
        }
    }

    LaunchedEffect(pendingMcqRequest) {
        if (pendingMcqRequest != null) {
            activeTab = 1
            aiViewModel.generateMcqsForTopic(
                subjectId = pendingMcqRequest.first,
                topicTitle = pendingMcqRequest.second,
                difficulty = DifficultyLevel.EXAM_LEVEL,
                count = SupabaseMcqRepository.AI_BATCH_SIZE
            )
            onPendingMcqConsumed()
        }
    }

    if (showHiddenAdminDialog) {
        AdminQuestionGeneratorDialog(
            aiViewModel = aiViewModel,
            subjects = subjects,
            onDismiss = { showHiddenAdminDialog = false }
        )
    }

    Scaffold(
        contentWindowInsets = WindowInsets(0, 0, 0, 0),
        topBar = {
            TopAppBar(
                title = {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier
                            .clickable {
                                hiddenAdminTaps += 1
                                if (hiddenAdminTaps >= 5) {
                                    hiddenAdminTaps = 0
                                    showHiddenAdminDialog = true
                                }
                            }
                            .testTag("ai_header_secret_trigger")
                    ) {
                        Icon(
                            Icons.Filled.AutoAwesome,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary
                        )
                        Spacer(Modifier.width(8.dp))
                        Column {
                            Text("AI Study Assistant", fontWeight = FontWeight.Bold)
                            Text(
                                "Bilingual MLT Tutor • Hindi + English",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            TabRow(selectedTabIndex = activeTab) {
                Tab(
                    selected = activeTab == 0,
                    onClick = { activeTab = 0 },
                    text = { Text("Ask AI Doubt") },
                    icon = { Icon(Icons.Filled.School, contentDescription = null) },
                    modifier = Modifier.testTag("ai_tab_chat")
                )
                Tab(
                    selected = activeTab == 1,
                    onClick = { activeTab = 1 },
                    text = { Text("MCQ Bank") },
                    icon = { Icon(Icons.Filled.Quiz, contentDescription = null) },
                    modifier = Modifier.testTag("ai_tab_mcq_gen")
                )
            }

            if (activeTab == 0) {
                AiChatTab(
                    messages = messages,
                    isBusy = isBusy,
                    chatError = chatError,
                    doubtQuota = doubtQuota,
                    languageMode = languageMode,
                    onDismissError = { aiViewModel.clearChatError() },
                    onSendPrompt = { aiViewModel.sendTutorPrompt(it, languageMode) }
                )
            } else {
                AiMcqGeneratorTab(
                    subjects = subjects,
                    chapters = chapters,
                    languageMode = languageMode,
                    mcqGenState = mcqGenState,
                    onGenerate = { subjId, topic, diff, count ->
                        aiViewModel.generateMcqsForTopic(subjId, topic, diff, count)
                    },
                    onAskAiExplain = { question ->
                        activeTab = 0
                        aiViewModel.sendTutorPrompt(
                            "Explain this MLT MCQ concisely (<120 words) in Hindi + English:\n${question.questionEn}\nCorrect Answer: ${question.optionsEn.getOrElse(question.correctIndex) { "" }}",
                            languageMode
                        )
                    }
                )
            }
        }
    }
}

@Composable
private fun AiChatTab(
    messages: List<AiChatMessage>,
    isBusy: Boolean,
    chatError: String?,
    doubtQuota: AiDoubtQuotaStatus,
    languageMode: LanguageMode,
    onDismissError: () -> Unit,
    onSendPrompt: (String) -> Unit
) {
    var inputText by remember { mutableStateOf("") }
    val listState = rememberLazyListState()

    val quickPrompts = listOf(
        "Explain Coagulation Cascade in simple Hindi + English",
        "Key points for Gram Staining & AFB Staining",
        "ELISA vs PCR principle with exam differences",
        "Biomedical Waste 4-bin color coding for MP Group 5",
        "Westgard Rules (1-2s, 1-3s, 2-2s) quick summary"
    )

    LaunchedEffect(messages.size, messages.lastOrNull()?.text?.length) {
        if (messages.isNotEmpty()) {
            listState.animateScrollToItem(messages.lastIndex)
        }
    }

    Column(modifier = Modifier.fillMaxSize()) {
        if (chatError != null) {
            ErrorBannerCard(message = chatError, onDismiss = onDismissError)
        }

        LazyRow(
            contentPadding = PaddingValues(horizontal = 12.dp, vertical = 8.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(quickPrompts) { prompt ->
                AssistChip(
                    onClick = { if (!isBusy && !doubtQuota.isLimitReached) onSendPrompt(prompt) },
                    enabled = !isBusy && !doubtQuota.isLimitReached,
                    label = { Text(prompt.take(34) + if (prompt.length > 34) "…" else "") },
                    modifier = Modifier.testTag("ai_quick_prompt")
                )
            }
        }

        LazyColumn(
            state = listState,
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),
            contentPadding = PaddingValues(horizontal = 14.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            items(messages, key = { it.id }) { msg ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = if (msg.fromUser) Arrangement.End else Arrangement.Start
                ) {
                    Surface(
                        color = if (msg.fromUser) {
                            MaterialTheme.colorScheme.primary
                        } else {
                            MaterialTheme.colorScheme.surfaceVariant
                        },
                        shape = RoundedCornerShape(
                            topStart = 16.dp,
                            topEnd = 16.dp,
                            bottomStart = if (msg.fromUser) 16.dp else 4.dp,
                            bottomEnd = if (msg.fromUser) 4.dp else 16.dp
                        ),
                        modifier = Modifier.fillMaxWidth(0.90f)
                    ) {
                        Column(modifier = Modifier.padding(12.dp)) {
                            Text(
                                text = if (msg.fromUser) "You" else "EXAMprep AI Doubt Tutor",
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.Bold,
                                color = if (msg.fromUser) {
                                    MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.85f)
                                } else {
                                    MaterialTheme.colorScheme.primary
                                }
                            )
                            Spacer(Modifier.height(4.dp))
                            if (msg.text.isBlank() && msg.isStreaming) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    CircularProgressIndicator(
                                        modifier = Modifier.size(16.dp),
                                        strokeWidth = 2.dp
                                    )
                                    Spacer(Modifier.width(8.dp))
                                    Text(
                                        "Preparing concise explanation...",
                                        style = MaterialTheme.typography.bodySmall
                                    )
                                }
                            } else {
                                Text(
                                    text = msg.text,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = if (msg.fromUser) {
                                        MaterialTheme.colorScheme.onPrimary
                                    } else {
                                        MaterialTheme.colorScheme.onSurfaceVariant
                                    }
                                )
                            }
                        }
                    }
                }
            }
        }

        // Daily Doubt Quota Counter + Limit Banner right above input box
        Surface(
            tonalElevation = 4.dp,
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp, vertical = 8.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Surface(
                    color = when {
                        doubtQuota.isLimitReached -> StatusErrorContainer
                        doubtQuota.remaining <= 1 -> StatusWarningContainer
                        else -> MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.6f)
                    },
                    shape = RoundedCornerShape(10.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("ai_doubt_quota_banner")
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.weight(1f)) {
                            Icon(
                                imageVector = if (doubtQuota.isLimitReached) Icons.Filled.HourglassBottom else Icons.Filled.AutoAwesome,
                                contentDescription = null,
                                tint = if (doubtQuota.isLimitReached) StatusError else MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(Modifier.width(6.dp))
                            Text(
                                text = if (doubtQuota.isLimitReached) {
                                    "Daily limit reached (0/${doubtQuota.dailyLimit}) • Resets in ${doubtQuota.resetTimeLabel()}"
                                } else {
                                    "${doubtQuota.remaining}/${doubtQuota.dailyLimit} AI doubts remaining today"
                                },
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = FontWeight.SemiBold,
                                color = if (doubtQuota.isLimitReached) StatusOnErrorContainer else MaterialTheme.colorScheme.onPrimaryContainer
                            )
                        }
                        Text(
                            text = "${doubtQuota.planLabel} Plan",
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            color = if (doubtQuota.isLimitReached) StatusOnErrorContainer else MaterialTheme.colorScheme.primary
                        )
                    }
                }

                if (doubtQuota.isLimitReached) {
                    Text(
                        text = if (doubtQuota.isPro) {
                            "You have used all 25 Pro AI doubts for this 24-hour window. Stored MCQ explanations remain 100% free & unlimited."
                        } else {
                            "Free users get 3 live AI doubts/day. Resets automatically in ${doubtQuota.resetTimeLabel()} — or upgrade to Pro for 25 doubts/day. Stored MCQ explanations remain unlimited!"
                        },
                        style = MaterialTheme.typography.bodySmall,
                        color = StatusError,
                        modifier = Modifier.testTag("ai_limit_reached_message")
                    )
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    OutlinedTextField(
                        value = inputText,
                        onValueChange = { inputText = it },
                        enabled = !doubtQuota.isLimitReached,
                        placeholder = {
                            Text(
                                if (doubtQuota.isLimitReached) {
                                    "Daily AI doubt limit reached..."
                                } else {
                                    "Ask any MLT doubt (${languageMode.label})..."
                                }
                            )
                        },
                        maxLines = 3,
                        shape = RoundedCornerShape(24.dp),
                        modifier = Modifier
                            .weight(1f)
                            .testTag("ai_chat_input")
                    )
                    Spacer(Modifier.width(8.dp))
                    IconButton(
                        onClick = {
                            val toSend = inputText.trim()
                            if (toSend.isNotBlank() && !isBusy && !doubtQuota.isLimitReached) {
                                inputText = ""
                                onSendPrompt(toSend)
                            }
                        },
                        enabled = inputText.isNotBlank() && !isBusy && !doubtQuota.isLimitReached,
                        modifier = Modifier.testTag("ai_chat_send_btn")
                    ) {
                        if (isBusy) {
                            CircularProgressIndicator(modifier = Modifier.size(22.dp), strokeWidth = 2.dp)
                        } else {
                            Icon(
                                Icons.AutoMirrored.Filled.Send,
                                contentDescription = "Send doubt",
                                tint = if (doubtQuota.isLimitReached) {
                                    MaterialTheme.colorScheme.onSurfaceVariant
                                } else {
                                    MaterialTheme.colorScheme.primary
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun AiMcqGeneratorTab(
    subjects: List<SubjectInfo>,
    chapters: List<SyllabusChapter>,
    languageMode: LanguageMode,
    mcqGenState: AiMcqGenState,
    onGenerate: (String, String, DifficultyLevel, Int) -> Unit,
    onAskAiExplain: (QuestionItem) -> Unit
) {
    var selectedSubjectId by remember { mutableStateOf(subjects.firstOrNull()?.id ?: "hematology") }
    var customTopic by remember { mutableStateOf("Hemoglobinometry & Anemia Indices") }
    var selectedDifficulty by remember { mutableStateOf(DifficultyLevel.EXAM_LEVEL) }
    val selectedAnswers = remember { mutableStateMapOf<String, Int>() }

    val subjectChapters = remember(chapters, selectedSubjectId) {
        chapters.filter { it.subjectId == selectedSubjectId }
    }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Card(
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    Text(
                        "Database-First Topic MCQ Practice",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(Modifier.height(4.dp))
                    Text(
                        "Loads saved MCQs from the database first (0 AI cost). Only calls Gemini if <10 MCQs exist, auto-saving a batch of 15 MCQs for all future quizzes.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Spacer(Modifier.height(10.dp))

                    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        items(subjects, key = { it.id }) { subject ->
                            FilterChip(
                                selected = selectedSubjectId == subject.id,
                                onClick = {
                                    selectedSubjectId = subject.id
                                    chapters.firstOrNull { it.subjectId == subject.id }?.let {
                                        customTopic = it.titleEn
                                    }
                                },
                                label = { Text(subject.nameEn) },
                                modifier = Modifier.testTag("ai_gen_subj_${subject.id}")
                            )
                        }
                    }

                    if (subjectChapters.isNotEmpty()) {
                        Spacer(Modifier.height(6.dp))
                        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            items(subjectChapters, key = { it.id }) { ch ->
                                AssistChip(
                                    onClick = { customTopic = ch.titleEn },
                                    label = { Text(ch.titleEn.take(28)) }
                                )
                            }
                        }
                    }

                    Spacer(Modifier.height(10.dp))
                    OutlinedTextField(
                        value = customTopic,
                        onValueChange = { customTopic = it },
                        label = { Text("Topic / Chapter") },
                        singleLine = true,
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("ai_gen_topic_input")
                    )

                    Spacer(Modifier.height(10.dp))
                    Text("Difficulty", style = MaterialTheme.typography.labelLarge)
                    Spacer(Modifier.height(4.dp))
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        items(DifficultyLevel.entries) { level ->
                            FilterChip(
                                selected = selectedDifficulty == level,
                                onClick = { selectedDifficulty = level },
                                label = { Text(level.labelEn) }
                            )
                        }
                    }

                    Spacer(Modifier.height(12.dp))
                    Button(
                        onClick = {
                            selectedAnswers.clear()
                            onGenerate(
                                selectedSubjectId,
                                customTopic,
                                selectedDifficulty,
                                SupabaseMcqRepository.AI_BATCH_SIZE
                            )
                        },
                        enabled = customTopic.isNotBlank() && mcqGenState !is AiMcqGenState.Loading,
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("ai_gen_submit_btn")
                    ) {
                        Icon(Icons.Filled.CloudDone, contentDescription = null)
                        Spacer(Modifier.width(8.dp))
                        Text("Load Cached MCQs (Auto-Fill 15 if <10)")
                    }
                }
            }
        }

        when (mcqGenState) {
            is AiMcqGenState.Idle -> {
                item {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 24.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            "Select a subject and topic above to load cached MCQs instantly (or generate & cache 15 MCQs if fewer than 10 exist).",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }

            is AiMcqGenState.Loading -> {
                item {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 32.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        CircularProgressIndicator()
                        Spacer(Modifier.height(12.dp))
                        Text(
                            mcqGenState.statusLabel,
                            style = MaterialTheme.typography.bodyMedium
                        )
                    }
                }
            }

            is AiMcqGenState.Error -> {
                item {
                    ErrorBannerCard(message = mcqGenState.message, onDismiss = {})
                }
            }

            is AiMcqGenState.Success -> {
                item {
                    Surface(
                        color = if (mcqGenState.fromDatabaseCache) {
                            StatusSuccess.copy(alpha = 0.14f)
                        } else {
                            StatusWarningContainer
                        },
                        contentColor = if (mcqGenState.fromDatabaseCache) {
                            MaterialTheme.colorScheme.onSurface
                        } else {
                            StatusOnWarningContainer
                        },
                        shape = RoundedCornerShape(10.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = "${mcqGenState.sourceLabel} • ${mcqGenState.topic}",
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.SemiBold,
                            modifier = Modifier.padding(10.dp)
                        )
                    }
                }

                itemsIndexed(mcqGenState.questions, key = { _, q -> q.id }) { idx, q ->
                    val picked = selectedAnswers[q.id]
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("ai_mcq_card_$idx"),
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
                    ) {
                        Column(
                            modifier = Modifier.padding(14.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    "Q${idx + 1} • ${if (mcqGenState.fromDatabaseCache) "DB Cached" else "Saved to DB"}",
                                    style = MaterialTheme.typography.labelLarge,
                                    color = MaterialTheme.colorScheme.primary,
                                    fontWeight = FontWeight.Bold
                                )
                                DifficultyBadge(q.difficulty)
                            }
                            Text(
                                text = bilingualLabel(q.questionEn, q.questionHi, languageMode),
                                style = MaterialTheme.typography.bodyLarge,
                                fontWeight = FontWeight.SemiBold,
                                color = MaterialTheme.colorScheme.onSurface
                            )

                            (0 until 4).forEach { optIdx ->
                                val isSelected = picked == optIdx
                                val isCorrect = optIdx == q.correctIndex
                                val showFeedback = picked != null
                                val optionState = when {
                                    showFeedback && isCorrect -> McqOptionVisualState.CORRECT
                                    showFeedback && isSelected && !isCorrect -> McqOptionVisualState.INCORRECT
                                    else -> McqOptionVisualState.UNSELECTED
                                }
                                McqOptionCard(
                                    optionIndex = optIdx,
                                    optionText = q.optionText(optIdx, languageMode),
                                    state = optionState,
                                    enabled = picked == null,
                                    onClick = { if (picked == null) selectedAnswers[q.id] = optIdx },
                                    optionNote = if (showFeedback) q.optionNotesEn.getOrNull(optIdx) else null,
                                    testTagPrefix = "ai_mcq_${idx}_opt_$optIdx"
                                )
                            }

                            if (picked != null) {
                                // Stored DB explanation displayed immediately — NEVER triggers Gemini API!
                                Surface(
                                    color = MaterialTheme.colorScheme.primaryContainer,
                                    contentColor = MaterialTheme.colorScheme.onPrimaryContainer,
                                    shape = RoundedCornerShape(12.dp),
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Column(modifier = Modifier.padding(12.dp)) {
                                        Text(
                                            "Stored Explanation",
                                            style = MaterialTheme.typography.labelLarge,
                                            fontWeight = FontWeight.Bold,
                                            color = MaterialTheme.colorScheme.onPrimaryContainer
                                        )
                                        Spacer(Modifier.height(4.dp))
                                        Text(
                                            text = bilingualLabel(q.explanationEn, q.explanationHi, languageMode),
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.onPrimaryContainer
                                        )
                                    }
                                }
                                AssistChip(
                                    onClick = { onAskAiExplain(q) },
                                    label = { Text("Ask AI Doubt (Uses 1 Daily Doubt)") },
                                    leadingIcon = {
                                        Icon(
                                            Icons.Filled.AutoAwesome,
                                            contentDescription = null,
                                            modifier = Modifier.size(16.dp)
                                        )
                                    }
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
