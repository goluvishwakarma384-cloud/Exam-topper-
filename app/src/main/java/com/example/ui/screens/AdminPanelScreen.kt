package com.example.ui.screens

import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.material.icons.filled.AdminPanelSettings
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.UploadFile
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.ScrollableTabRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.model.DiagramItem
import com.example.data.model.DifficultyLevel
import com.example.data.model.FlashcardItem
import com.example.data.model.INDIAN_MLT_EXAMS
import com.example.data.model.QuestionItem
import com.example.data.model.SubjectInfo
import com.example.data.model.SyllabusChapter
import com.example.data.model.SyllabusTopic
import com.example.data.model.UserProfile
import com.example.data.model.VerificationStatus
import com.example.ui.components.AdminQuestionGeneratorCard
import com.example.ui.components.VerificationBadge
import com.example.viewmodel.AiTutorViewModel
import kotlinx.coroutines.flow.Flow

data class AdminDiagramDraft(
    val subjectId: String,
    val chapterId: String,
    val topicId: String,
    val titleEn: String,
    val titleHi: String,
    val category: String,
    val captionEn: String,
    val explanationEn: String,
    val explanationHi: String,
    val labelsRaw: String
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AdminPanelScreen(
    isAdmin: Boolean,
    aiViewModel: AiTutorViewModel,
    subjects: List<SubjectInfo>,
    chapters: List<SyllabusChapter>,
    questions: List<QuestionItem>,
    flashcards: List<FlashcardItem>,
    diagrams: List<DiagramItem>,
    adminUsers: List<UserProfile>,
    isSyncingHematology: Boolean = false,
    isSyncingDiagrams: Boolean = false,
    observeChapterTopics: (String) -> Flow<List<SyllabusTopic>>,
    onBack: () -> Unit,
    onSyncHematology: () -> Unit = {},
    onSyncDiagrams: () -> Unit = {},
    onLoadUsers: () -> Unit,
    onToggleUserRole: (UserProfile, Boolean) -> Unit,
    onAddSubject: (AdminSubjectDraft) -> Unit,
    onAddChapter: (AdminChapterDraft) -> Unit,
    onAddTopic: (AdminTopicDraft) -> Unit,
    onDeleteTopic: (String, String) -> Unit,
    onAddQuestion: (String, String, Int, VerificationStatus, String, DifficultyLevel, String, String, List<String>, List<String>, Int, String, String, Boolean) -> Unit,
    onImportCsv: (String) -> Unit,
    onAddFlashcard: (String, String, String, String, String, String, String) -> Unit,
    onAddDiagram: (AdminDiagramDraft) -> Unit,
    onDeleteItem: (String, String) -> Unit
) {
    var selectedTab by remember { mutableIntStateOf(0) }

    LaunchedEffect(isAdmin, selectedTab) {
        if (isAdmin && selectedTab == 5) {
            onLoadUsers()
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            Icons.Filled.AdminPanelSettings,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary
                        )
                        Spacer(Modifier.width(8.dp))
                        Text("EXAMprep Admin Panel", fontWeight = FontWeight.Bold)
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onBack, modifier = Modifier.testTag("admin_back_btn")) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->
        if (!isAdmin) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .padding(24.dp),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Icon(
                    Icons.Filled.Lock,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.error,
                    modifier = Modifier.size(56.dp)
                )
                Spacer(Modifier.height(12.dp))
                Text(
                    "Admin Access Required",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold
                )
                Spacer(Modifier.height(6.dp))
                Text(
                    "Only verified EXAMprep administrators can manage subjects, chapters, topics, PYQs, CSV imports, and user roles.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            return@Scaffold
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            ScrollableTabRow(selectedTabIndex = selectedTab, edgePadding = 12.dp) {
                listOf("Subjects", "Chapters", "Topics", "MCQs & PYQs", "Cards & Diagrams", "Users").forEachIndexed { idx, title ->
                    Tab(
                        selected = selectedTab == idx,
                        onClick = { selectedTab = idx },
                        text = { Text(title) },
                        modifier = Modifier.testTag("admin_tab_$idx")
                    )
                }
            }

            when (selectedTab) {
                0 -> AdminSubjectsTab(
                    cloudSubjects = subjects.filter { it.isFromCloud },
                    isSyncingHematology = isSyncingHematology,
                    onSyncHematology = onSyncHematology,
                    onAddSubject = onAddSubject,
                    onDeleteSubject = { onDeleteItem("subjects", it) }
                )

                1 -> AdminChaptersTab(
                    subjects = subjects,
                    cloudChapters = chapters.filter { it.isFromCloud },
                    onAddChapter = onAddChapter,
                    onDeleteChapter = { onDeleteItem("chapters", it) }
                )

                2 -> AdminTopicsTab(
                    subjects = subjects,
                    chapters = chapters,
                    observeChapterTopics = observeChapterTopics,
                    onAddTopic = onAddTopic,
                    onDeleteTopic = onDeleteTopic
                )

                3 -> AdminQuestionsTab(
                    aiViewModel = aiViewModel,
                    subjects = subjects,
                    cloudQuestions = questions.filter { it.isFromCloud },
                    onAddQuestion = onAddQuestion,
                    onImportCsv = onImportCsv,
                    onDeleteQuestion = { onDeleteItem("questions", it) }
                )

                4 -> AdminCardsAndDiagramsTab(
                    subjects = subjects,
                    chapters = chapters,
                    totalDiagramsCount = diagrams.size,
                    cloudFlashcards = flashcards.filter { it.isFromCloud },
                    cloudDiagrams = diagrams.filter { it.isFromCloud },
                    isSyncingDiagrams = isSyncingDiagrams,
                    onSyncDiagrams = onSyncDiagrams,
                    onAddFlashcard = onAddFlashcard,
                    onAddDiagram = onAddDiagram,
                    onDeleteFlashcard = { onDeleteItem("flashcards", it) },
                    onDeleteDiagram = { onDeleteItem("diagrams", it) }
                )

                5 -> AdminUsersTab(
                    users = adminUsers,
                    onRefresh = onLoadUsers,
                    onToggleRole = onToggleUserRole
                )
            }
        }
    }
}

@Composable
private fun AdminQuestionsTab(
    aiViewModel: AiTutorViewModel,
    subjects: List<SubjectInfo>,
    cloudQuestions: List<QuestionItem>,
    onAddQuestion: (String, String, Int, VerificationStatus, String, DifficultyLevel, String, String, List<String>, List<String>, Int, String, String, Boolean) -> Unit,
    onImportCsv: (String) -> Unit,
    onDeleteQuestion: (String) -> Unit
) {
    val context = LocalContext.current
    var subjectId by remember { mutableStateOf(subjects.firstOrNull()?.id ?: "hematology") }
    var examCode by remember { mutableStateOf(INDIAN_MLT_EXAMS.first().code) }
    var examYear by remember { mutableStateOf("2024") }
    var verificationStatus by remember { mutableStateOf(VerificationStatus.PRACTICE_BANK) }
    var sourceLabel by remember { mutableStateOf("Official Shift PDF / Verified Source") }
    var difficulty by remember { mutableStateOf(DifficultyLevel.EXAM_LEVEL) }
    var questionEn by remember { mutableStateOf("") }
    var questionHi by remember { mutableStateOf("") }
    var optA by remember { mutableStateOf("") }
    var optB by remember { mutableStateOf("") }
    var optC by remember { mutableStateOf("") }
    var optD by remember { mutableStateOf("") }
    var correctIdx by remember { mutableIntStateOf(0) }
    var explanationEn by remember { mutableStateOf("") }
    var csvText by remember { mutableStateOf("") }

    val csvFileLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.OpenDocument()
    ) { uri ->
        if (uri != null) {
            runCatching {
                context.contentResolver.openInputStream(uri)?.bufferedReader()?.use { it.readText() }
            }.getOrNull()?.let { content ->
                csvText = content
                onImportCsv(content)
            }
        }
    }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // Password-Protected Bulk AI Question Generator (20–30 MCQs per subject -> Supabase/Local DB)
        item {
            AdminQuestionGeneratorCard(
                aiViewModel = aiViewModel,
                subjects = subjects,
                requirePasscode = true
            )
        }

        // CSV Import Card
        item {
            Card(
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer)
            ) {
                Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        "Bulk CSV / Excel-Export Question Import",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        "Columns: subjectId,examCode,examYear,verificationStatus,difficulty,questionEn,questionHi,optA,optB,optC,optD,correctIndex(0-3),explanationEn,sourceLabel",
                        style = MaterialTheme.typography.labelSmall
                    )
                    OutlinedTextField(
                        value = csvText,
                        onValueChange = { csvText = it },
                        label = { Text("Paste CSV rows here") },
                        minLines = 2,
                        modifier = Modifier.fillMaxWidth().testTag("admin_csv_input")
                    )
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Button(
                            onClick = {
                                onImportCsv(csvText)
                                csvText = ""
                            },
                            enabled = csvText.isNotBlank(),
                            modifier = Modifier.weight(1f).testTag("admin_csv_import_btn")
                        ) {
                            Text("Import Pasted CSV")
                        }
                        OutlinedButton(
                            onClick = { csvFileLauncher.launch(arrayOf("text/csv", "text/comma-separated-values", "text/plain")) },
                            modifier = Modifier.weight(1f).testTag("admin_csv_pick_btn")
                        ) {
                            Icon(Icons.Filled.UploadFile, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(Modifier.width(4.dp))
                            Text("Pick .CSV")
                        }
                    }
                }
            }
        }

        // Single Question / PYQ Form
        item {
            Card(shape = RoundedCornerShape(16.dp)) {
                Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("Add Question / Verified PYQ", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        items(subjects, key = { it.id }) { s ->
                            FilterChip(selected = subjectId == s.id, onClick = { subjectId = s.id }, label = { Text(s.nameEn) })
                        }
                    }
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        items(INDIAN_MLT_EXAMS, key = { it.code }) { e ->
                            FilterChip(selected = examCode == e.code, onClick = { examCode = e.code }, label = { Text(e.code) })
                        }
                    }
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        items(VerificationStatus.entries) { st ->
                            FilterChip(
                                selected = verificationStatus == st,
                                onClick = { verificationStatus = st },
                                label = { Text(st.labelEn) }
                            )
                        }
                    }
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        OutlinedTextField(
                            value = examYear,
                            onValueChange = { examYear = it.filter { ch -> ch.isDigit() }.take(4) },
                            label = { Text("Year") },
                            singleLine = true,
                            modifier = Modifier.width(100.dp)
                        )
                        OutlinedTextField(
                            value = sourceLabel,
                            onValueChange = { sourceLabel = it },
                            label = { Text("Source / Shift Citation") },
                            singleLine = true,
                            modifier = Modifier.weight(1f)
                        )
                    }
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        items(DifficultyLevel.entries) { d ->
                            FilterChip(selected = difficulty == d, onClick = { difficulty = d }, label = { Text(d.labelEn) })
                        }
                    }
                    OutlinedTextField(
                        value = questionEn,
                        onValueChange = { questionEn = it },
                        label = { Text("Question (English)") },
                        modifier = Modifier.fillMaxWidth().testTag("admin_q_en")
                    )
                    OutlinedTextField(
                        value = questionHi,
                        onValueChange = { questionHi = it },
                        label = { Text("Question (Hindi)") },
                        modifier = Modifier.fillMaxWidth()
                    )
                    OutlinedTextField(value = optA, onValueChange = { optA = it }, label = { Text("Option A") }, modifier = Modifier.fillMaxWidth())
                    OutlinedTextField(value = optB, onValueChange = { optB = it }, label = { Text("Option B") }, modifier = Modifier.fillMaxWidth())
                    OutlinedTextField(value = optC, onValueChange = { optC = it }, label = { Text("Option C") }, modifier = Modifier.fillMaxWidth())
                    OutlinedTextField(value = optD, onValueChange = { optD = it }, label = { Text("Option D") }, modifier = Modifier.fillMaxWidth())
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        Text("Correct:", style = MaterialTheme.typography.labelLarge)
                        listOf("A", "B", "C", "D").forEachIndexed { idx, lbl ->
                            FilterChip(selected = correctIdx == idx, onClick = { correctIdx = idx }, label = { Text(lbl) })
                        }
                    }
                    OutlinedTextField(
                        value = explanationEn,
                        onValueChange = { explanationEn = it },
                        label = { Text("Explanation") },
                        minLines = 2,
                        modifier = Modifier.fillMaxWidth()
                    )
                    Button(
                        onClick = {
                            val opts = listOf(optA, optB, optC, optD)
                            onAddQuestion(
                                subjectId, examCode, examYear.toIntOrNull() ?: 2024,
                                verificationStatus, sourceLabel, difficulty,
                                questionEn, questionHi.ifBlank { questionEn },
                                opts, opts, correctIdx,
                                explanationEn, explanationEn, true
                            )
                            questionEn = ""
                            questionHi = ""
                            optA = ""
                            optB = ""
                            optC = ""
                            optD = ""
                            explanationEn = ""
                        },
                        enabled = questionEn.isNotBlank() && optA.isNotBlank() && optB.isNotBlank() && optC.isNotBlank() && optD.isNotBlank(),
                        modifier = Modifier.fillMaxWidth().testTag("admin_save_question_btn")
                    ) {
                        Text("Publish Question")
                    }
                }
            }
        }

        item {
            Text(
                "Cloud Questions (${cloudQuestions.size})",
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.Bold
            )
        }

        items(cloudQuestions, key = { it.id }) { q ->
            Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(12.dp)) {
                Row(modifier = Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
                    Column(modifier = Modifier.weight(1f)) {
                        VerificationBadge(q.verificationStatus)
                        Spacer(Modifier.height(4.dp))
                        Text(q.questionEn, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.SemiBold)
                        Text(
                            "${q.examCode} (${q.examYear}) • ${q.sourceLabel}",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    IconButton(onClick = { onDeleteQuestion(q.id) }) {
                        Icon(Icons.Filled.Delete, contentDescription = "Delete question", tint = MaterialTheme.colorScheme.error)
                    }
                }
            }
        }
    }
}

@Composable
private fun AdminCardsAndDiagramsTab(
    subjects: List<SubjectInfo>,
    chapters: List<SyllabusChapter>,
    totalDiagramsCount: Int,
    cloudFlashcards: List<FlashcardItem>,
    cloudDiagrams: List<DiagramItem>,
    isSyncingDiagrams: Boolean,
    onSyncDiagrams: () -> Unit,
    onAddFlashcard: (String, String, String, String, String, String, String) -> Unit,
    onAddDiagram: (AdminDiagramDraft) -> Unit,
    onDeleteFlashcard: (String) -> Unit,
    onDeleteDiagram: (String) -> Unit
) {
    var fcSubject by remember { mutableStateOf(subjects.firstOrNull()?.id ?: "clinical_biochemistry") }
    var fcCategory by remember { mutableStateOf("Normal Values") }
    var fcFrontEn by remember { mutableStateOf("") }
    var fcBackEn by remember { mutableStateOf("") }
    var fcPearl by remember { mutableStateOf("") }

    var dgSubject by remember { mutableStateOf(subjects.firstOrNull()?.id ?: "hematology") }
    val subjectChapters = remember(chapters, dgSubject) {
        chapters.filter { it.subjectId == dgSubject }
    }
    var dgChapterId by remember(dgSubject, subjectChapters) {
        mutableStateOf(subjectChapters.firstOrNull()?.id.orEmpty())
    }
    val chapterTopics = remember(subjectChapters, dgChapterId) {
        subjectChapters.firstOrNull { it.id == dgChapterId }?.topics.orEmpty()
    }
    var dgTopicId by remember(dgChapterId, chapterTopics) {
        mutableStateOf(chapterTopics.firstOrNull()?.id.orEmpty())
    }
    var dgTitleEn by remember { mutableStateOf("") }
    var dgCategory by remember { mutableStateOf("Pathway") }
    var dgCaptionEn by remember { mutableStateOf("") }
    var dgExplainEn by remember { mutableStateOf("") }
    var dgLabels by remember { mutableStateOf("") }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            Card(
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer)
            ) {
                Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        "Topic-Integrated Diagrams Sync ($totalDiagramsCount Linked)",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        "Persist all subject → chapter → topic diagram links, captions, flowcharts, and MCQ references in Firebase Firestore without duplicating or deleting existing data.",
                        style = MaterialTheme.typography.bodySmall
                    )
                    Button(
                        onClick = onSyncDiagrams,
                        enabled = !isSyncingDiagrams,
                        modifier = Modifier.fillMaxWidth().testTag("admin_sync_diagrams_btn")
                    ) {
                        Text(if (isSyncingDiagrams) "Syncing Diagrams..." else "Sync $totalDiagramsCount Topic Diagrams to Firestore")
                    }
                }
            }
        }

        item {
            Card(shape = RoundedCornerShape(16.dp)) {
                Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("Add Cloud Flashcard", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        items(subjects, key = { it.id }) { s ->
                            FilterChip(selected = fcSubject == s.id, onClick = { fcSubject = s.id }, label = { Text(s.nameEn) })
                        }
                    }
                    OutlinedTextField(value = fcCategory, onValueChange = { fcCategory = it }, label = { Text("Category") }, modifier = Modifier.fillMaxWidth())
                    OutlinedTextField(value = fcFrontEn, onValueChange = { fcFrontEn = it }, label = { Text("Front (Question)") }, modifier = Modifier.fillMaxWidth())
                    OutlinedTextField(value = fcBackEn, onValueChange = { fcBackEn = it }, label = { Text("Back (Answer)") }, modifier = Modifier.fillMaxWidth())
                    OutlinedTextField(value = fcPearl, onValueChange = { fcPearl = it }, label = { Text("Clinical Pearl") }, modifier = Modifier.fillMaxWidth())
                    Button(
                        onClick = {
                            onAddFlashcard(fcSubject, fcCategory, fcFrontEn, fcFrontEn, fcBackEn, fcBackEn, fcPearl)
                            fcFrontEn = ""
                            fcBackEn = ""
                            fcPearl = ""
                        },
                        enabled = fcFrontEn.isNotBlank() && fcBackEn.isNotBlank(),
                        modifier = Modifier.fillMaxWidth().testTag("admin_save_flashcard_btn")
                    ) {
                        Text("Add Flashcard")
                    }
                }
            }
        }

        item {
            Card(shape = RoundedCornerShape(16.dp)) {
                Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("Add Topic-Linked Diagram / Flowchart", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        items(subjects, key = { it.id }) { s ->
                            FilterChip(selected = dgSubject == s.id, onClick = { dgSubject = s.id }, label = { Text(s.nameEn) })
                        }
                    }
                    if (subjectChapters.isNotEmpty()) {
                        Text("Link to Chapter:", style = MaterialTheme.typography.labelMedium)
                        LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            items(subjectChapters, key = { it.id }) { ch ->
                                FilterChip(selected = dgChapterId == ch.id, onClick = { dgChapterId = ch.id }, label = { Text(ch.titleEn) })
                            }
                        }
                    }
                    if (chapterTopics.isNotEmpty()) {
                        Text("Link to Topic:", style = MaterialTheme.typography.labelMedium)
                        LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            items(chapterTopics, key = { it.id }) { t ->
                                FilterChip(selected = dgTopicId == t.id, onClick = { dgTopicId = t.id }, label = { Text(t.titleEn) })
                            }
                        }
                    }
                    OutlinedTextField(value = dgTitleEn, onValueChange = { dgTitleEn = it }, label = { Text("Diagram Title") }, modifier = Modifier.fillMaxWidth())
                    OutlinedTextField(value = dgCategory, onValueChange = { dgCategory = it }, label = { Text("Category") }, modifier = Modifier.fillMaxWidth())
                    OutlinedTextField(value = dgCaptionEn, onValueChange = { dgCaptionEn = it }, label = { Text("Figure Caption") }, modifier = Modifier.fillMaxWidth())
                    OutlinedTextField(value = dgExplainEn, onValueChange = { dgExplainEn = it }, label = { Text("Explanation") }, minLines = 2, modifier = Modifier.fillMaxWidth())
                    OutlinedTextField(value = dgLabels, onValueChange = { dgLabels = it }, label = { Text("Labels (titleEn|titleHi|detailEn|detailHi per line)") }, minLines = 2, modifier = Modifier.fillMaxWidth())
                    Button(
                        onClick = {
                            onAddDiagram(
                                AdminDiagramDraft(
                                    subjectId = dgSubject,
                                    chapterId = dgChapterId,
                                    topicId = dgTopicId,
                                    titleEn = dgTitleEn,
                                    titleHi = dgTitleEn,
                                    category = dgCategory,
                                    captionEn = dgCaptionEn,
                                    explanationEn = dgExplainEn,
                                    explanationHi = dgExplainEn,
                                    labelsRaw = dgLabels
                                )
                            )
                            dgTitleEn = ""
                            dgCaptionEn = ""
                            dgExplainEn = ""
                            dgLabels = ""
                        },
                        enabled = dgTitleEn.isNotBlank() && dgExplainEn.isNotBlank(),
                        modifier = Modifier.fillMaxWidth().testTag("admin_save_diagram_btn")
                    ) {
                        Text("Save Topic-Linked Diagram")
                    }
                }
            }
        }

        if (cloudFlashcards.isNotEmpty()) {
            item { Text("Cloud Flashcards (${cloudFlashcards.size})", fontWeight = FontWeight.Bold) }
            items(cloudFlashcards, key = { it.id }) { fc ->
                Card(modifier = Modifier.fillMaxWidth()) {
                    Row(modifier = Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(fc.frontEn, fontWeight = FontWeight.SemiBold)
                            Text(fc.category, style = MaterialTheme.typography.labelSmall)
                        }
                        IconButton(onClick = { onDeleteFlashcard(fc.id) }) {
                            Icon(Icons.Filled.Delete, contentDescription = "Delete flashcard", tint = MaterialTheme.colorScheme.error)
                        }
                    }
                }
            }
        }

        if (cloudDiagrams.isNotEmpty()) {
            item { Text("Synced Cloud Diagrams (${cloudDiagrams.size})", fontWeight = FontWeight.Bold) }
            items(cloudDiagrams, key = { it.id }) { dg ->
                Card(modifier = Modifier.fillMaxWidth()) {
                    Row(modifier = Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(dg.titleEn, fontWeight = FontWeight.SemiBold)
                            Text(
                                buildString {
                                    append(dg.category)
                                    if (dg.chapterId.isNotBlank()) append(" • ${dg.chapterId}")
                                    if (dg.topicId.isNotBlank()) append(" → ${dg.topicId}")
                                },
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        IconButton(onClick = { onDeleteDiagram(dg.id) }) {
                            Icon(Icons.Filled.Delete, contentDescription = "Delete diagram", tint = MaterialTheme.colorScheme.error)
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun AdminUsersTab(
    users: List<UserProfile>,
    onRefresh: () -> Unit,
    onToggleRole: (UserProfile, Boolean) -> Unit
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("Registered Users (${users.size})", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                OutlinedButton(onClick = onRefresh, modifier = Modifier.testTag("admin_refresh_users_btn")) {
                    Text("Refresh")
                }
            }
        }

        items(users, key = { it.userId.ifBlank { it.id } }) { user ->
            val userIsAdmin = user.role.equals("admin", ignoreCase = true)
            Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(14.dp)) {
                Row(
                    modifier = Modifier.padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(user.displayName.ifBlank { "Student" }, fontWeight = FontWeight.Bold)
                        Text(user.email, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        Spacer(Modifier.height(4.dp))
                        Surface(
                            color = if (userIsAdmin) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.surfaceVariant,
                            shape = RoundedCornerShape(8.dp)
                        ) {
                            Text(
                                text = "Role: ${user.role.uppercase()} • ${user.totalMcqsAnswered} MCQs",
                                style = MaterialTheme.typography.labelSmall,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                            )
                        }
                    }
                    Switch(
                        checked = userIsAdmin,
                        onCheckedChange = { makeAdmin -> onToggleRole(user, makeAdmin) },
                        modifier = Modifier.testTag("admin_role_switch_${user.userId}")
                    )
                }
            }
        }
    }
}
