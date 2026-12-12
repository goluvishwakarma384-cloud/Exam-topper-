package com.example.ui.screens

import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.material.icons.filled.CloudUpload
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.data.model.ALL_MLT_EXAM_CODES
import com.example.data.model.INDIAN_MLT_EXAMS
import com.example.data.model.SubjectInfo
import com.example.data.model.SyllabusChapter
import com.example.data.model.SyllabusScope
import com.example.data.model.SyllabusTopic
import com.example.data.model.SyllabusVerificationStatus
import kotlinx.coroutines.flow.Flow

data class AdminSubjectDraft(
    val nameEn: String,
    val nameHi: String,
    val category: String,
    val weightageHint: String,
    val examCodes: List<String>,
    val syllabusScope: SyllabusScope,
    val verificationStatus: SyllabusVerificationStatus,
    val sourceName: String,
    val examYear: Int,
    val published: Boolean
)

data class AdminChapterDraft(
    val subjectId: String,
    val unitName: String,
    val titleEn: String,
    val titleHi: String,
    val summaryEn: String,
    val summaryHi: String,
    val principleEn: String,
    val procedureEn: String,
    val highYieldRaw: String,
    val revisionNotesRaw: String,
    val examCodes: List<String>,
    val syllabusScope: SyllabusScope,
    val verificationStatus: SyllabusVerificationStatus,
    val sourceName: String,
    val sourceYear: Int,
    val published: Boolean
)

data class AdminTopicDraft(
    val chapterId: String,
    val titleEn: String,
    val titleHi: String,
    val summaryEn: String,
    val summaryHi: String,
    val subtopicsRaw: String,
    val published: Boolean
)

@OptIn(ExperimentalLayoutApi::class)
@Composable
internal fun AdminSubjectsTab(
    cloudSubjects: List<SubjectInfo>,
    isSyncingHematology: Boolean,
    onSyncHematology: () -> Unit,
    onAddSubject: (AdminSubjectDraft) -> Unit,
    onDeleteSubject: (String) -> Unit
) {
    var nameEn by remember { mutableStateOf("") }
    var nameHi by remember { mutableStateOf("") }
    var category by remember { mutableStateOf("Core MLT") }
    var weightageHint by remember { mutableStateOf("High Yield (4-6%)") }
    var selectedExams by remember { mutableStateOf(ALL_MLT_EXAM_CODES.toSet()) }
    var scope by remember { mutableStateOf(SyllabusScope.COMMON_MLT) }
    var verification by remember { mutableStateOf(SyllabusVerificationStatus.UNVERIFIED_STANDARD) }
    var sourceName by remember { mutableStateOf("Standard Indian DMLT / BMLT Curriculum") }
    var examYear by remember { mutableStateOf("2025") }
    var published by remember { mutableStateOf(true) }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Card(
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer)
            ) {
                Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        "Hematology Master Syllabus (30 Chapters)",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSecondaryContainer
                    )
                    Text(
                        "Syncs Hematology subject, all 30 chapters, topics, subtopics, peripheral smear notes, tables & reference ranges to Firestore without altering Clinical Biochemistry or any other subject.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSecondaryContainer
                    )
                    Button(
                        onClick = onSyncHematology,
                        enabled = !isSyncingHematology,
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("admin_sync_hematology_button")
                    ) {
                        if (isSyncingHematology) {
                            CircularProgressIndicator(
                                modifier = Modifier.size(18.dp),
                                strokeWidth = 2.dp,
                                color = MaterialTheme.colorScheme.onPrimary
                            )
                            Spacer(Modifier.width(8.dp))
                            Text("Syncing 30 Hematology Chapters...")
                        } else {
                            Icon(Icons.Filled.CloudUpload, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(Modifier.width(8.dp))
                            Text("Sync 30 Hematology Chapters to Firestore")
                        }
                    }
                }
            }
        }

        item {
            Card(shape = RoundedCornerShape(16.dp)) {
                Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("Add Cloud Subject", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                    OutlinedTextField(
                        value = nameEn,
                        onValueChange = { nameEn = it },
                        label = { Text("Subject Name (English)") },
                        modifier = Modifier.fillMaxWidth().testTag("admin_subj_name_en")
                    )
                    OutlinedTextField(
                        value = nameHi,
                        onValueChange = { nameHi = it },
                        label = { Text("Subject Name (Hindi)") },
                        modifier = Modifier.fillMaxWidth()
                    )
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        listOf("Core MLT", "Non-Technical").forEach { cat ->
                            FilterChip(
                                selected = category == cat,
                                onClick = {
                                    category = cat
                                    scope = if (cat == "Non-Technical") SyllabusScope.GENERAL_APTITUDE else SyllabusScope.COMMON_MLT
                                },
                                label = { Text(cat) }
                            )
                        }
                    }
                    OutlinedTextField(
                        value = weightageHint,
                        onValueChange = { weightageHint = it },
                        label = { Text("Exam Weightage Hint") },
                        modifier = Modifier.fillMaxWidth()
                    )
                    Text("Applicable Exams", style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.SemiBold)
                    FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        INDIAN_MLT_EXAMS.forEach { exam ->
                            val isSelected = exam.code in selectedExams
                            FilterChip(
                                selected = isSelected,
                                onClick = {
                                    selectedExams = if (isSelected && selectedExams.size > 1) {
                                        selectedExams - exam.code
                                    } else {
                                        selectedExams + exam.code
                                    }
                                },
                                label = { Text(shortExamLabel(exam.code)) }
                            )
                        }
                    }
                    Text("Verification & Scope", style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.SemiBold)
                    FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        SyllabusScope.entries.forEach { s ->
                            FilterChip(selected = scope == s, onClick = { scope = s }, label = { Text(s.labelEn) })
                        }
                    }
                    FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        SyllabusVerificationStatus.entries.forEach { st ->
                            FilterChip(
                                selected = verification == st,
                                onClick = { verification = st },
                                label = { Text(if (st == SyllabusVerificationStatus.OFFICIAL_VERIFIED) "Official Notification Verified" else "Standard Curriculum") }
                            )
                        }
                    }
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        OutlinedTextField(
                            value = sourceName,
                            onValueChange = { sourceName = it },
                            label = { Text("Syllabus Source Citation") },
                            modifier = Modifier.weight(1f)
                        )
                        OutlinedTextField(
                            value = examYear,
                            onValueChange = { examYear = it.filter { c -> c.isDigit() }.take(4) },
                            label = { Text("Year") },
                            singleLine = true,
                            modifier = Modifier.fillMaxWidth(0.28f)
                        )
                    }
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text("Publish immediately to students")
                        Switch(checked = published, onCheckedChange = { published = it })
                    }
                    Button(
                        onClick = {
                            onAddSubject(
                                AdminSubjectDraft(
                                    nameEn = nameEn.trim(),
                                    nameHi = nameHi.trim().ifBlank { nameEn.trim() },
                                    category = category,
                                    weightageHint = weightageHint.trim(),
                                    examCodes = selectedExams.toList(),
                                    syllabusScope = scope,
                                    verificationStatus = verification,
                                    sourceName = sourceName.trim().ifBlank { "Admin Curated Syllabus" },
                                    examYear = examYear.toIntOrNull() ?: 2025,
                                    published = published
                                )
                            )
                            nameEn = ""
                            nameHi = ""
                        },
                        enabled = nameEn.isNotBlank(),
                        modifier = Modifier.fillMaxWidth().testTag("admin_save_subject_btn")
                    ) {
                        Text("Save Subject to Firestore")
                    }
                }
            }
        }

        item {
            Text(
                text = "Cloud Subjects (${cloudSubjects.size})",
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.Bold
            )
        }

        items(cloudSubjects, key = { it.id }) { subj ->
            Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(12.dp)) {
                Row(
                    modifier = Modifier.padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(subj.nameEn, fontWeight = FontWeight.Bold)
                        Text(
                            "${subj.category} • ${subj.weightageHint} • ${if (subj.published) "Published" else "Draft"}",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    IconButton(onClick = { onDeleteSubject(subj.id) }) {
                        Icon(Icons.Filled.Delete, contentDescription = "Delete subject", tint = MaterialTheme.colorScheme.error)
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
internal fun AdminChaptersTab(
    subjects: List<SubjectInfo>,
    cloudChapters: List<SyllabusChapter>,
    onAddChapter: (AdminChapterDraft) -> Unit,
    onDeleteChapter: (String) -> Unit
) {
    var subjectId by remember { mutableStateOf(subjects.firstOrNull()?.id ?: "clinical_biochemistry") }
    var unitName by remember { mutableStateOf("Unit 1: Core Concepts") }
    var titleEn by remember { mutableStateOf("") }
    var titleHi by remember { mutableStateOf("") }
    var summaryEn by remember { mutableStateOf("") }
    var summaryHi by remember { mutableStateOf("") }
    var principleEn by remember { mutableStateOf("") }
    var procedureEn by remember { mutableStateOf("") }
    var highYieldRaw by remember { mutableStateOf("") }
    var revisionNotesRaw by remember { mutableStateOf("") }
    var selectedExams by remember { mutableStateOf(ALL_MLT_EXAM_CODES.toSet()) }
    var scope by remember { mutableStateOf(SyllabusScope.COMMON_MLT) }
    var verification by remember { mutableStateOf(SyllabusVerificationStatus.UNVERIFIED_STANDARD) }
    var sourceName by remember { mutableStateOf("Standard Indian DMLT / BMLT Core Curriculum") }
    var sourceYear by remember { mutableStateOf("2025") }
    var published by remember { mutableStateOf(true) }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Card(shape = RoundedCornerShape(16.dp)) {
                Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("Add Cloud Syllabus Chapter", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        items(subjects, key = { it.id }) { s ->
                            FilterChip(
                                selected = subjectId == s.id,
                                onClick = { subjectId = s.id },
                                label = { Text(s.nameEn) }
                            )
                        }
                    }
                    OutlinedTextField(
                        value = unitName,
                        onValueChange = { unitName = it },
                        label = { Text("Unit Name (e.g., Unit 2: Carbohydrate Metabolism)") },
                        modifier = Modifier.fillMaxWidth()
                    )
                    OutlinedTextField(
                        value = titleEn,
                        onValueChange = { titleEn = it },
                        label = { Text("Chapter Title (English)") },
                        modifier = Modifier.fillMaxWidth().testTag("admin_ch_title_en")
                    )
                    OutlinedTextField(
                        value = titleHi,
                        onValueChange = { titleHi = it },
                        label = { Text("Chapter Title (Hindi)") },
                        modifier = Modifier.fillMaxWidth()
                    )
                    OutlinedTextField(
                        value = summaryEn,
                        onValueChange = { summaryEn = it },
                        label = { Text("Detailed Notes / Definitions (English)") },
                        minLines = 2,
                        modifier = Modifier.fillMaxWidth()
                    )
                    OutlinedTextField(
                        value = summaryHi,
                        onValueChange = { summaryHi = it },
                        label = { Text("Notes (Hindi)") },
                        minLines = 2,
                        modifier = Modifier.fillMaxWidth()
                    )
                    OutlinedTextField(
                        value = principleEn,
                        onValueChange = { principleEn = it },
                        label = { Text("Clinical Principle") },
                        modifier = Modifier.fillMaxWidth()
                    )
                    OutlinedTextField(
                        value = procedureEn,
                        onValueChange = { procedureEn = it },
                        label = { Text("Lab Procedure & Methods") },
                        modifier = Modifier.fillMaxWidth()
                    )
                    OutlinedTextField(
                        value = highYieldRaw,
                        onValueChange = { highYieldRaw = it },
                        label = { Text("High-Yield Examiner Points (1 per line)") },
                        minLines = 2,
                        modifier = Modifier.fillMaxWidth()
                    )
                    OutlinedTextField(
                        value = revisionNotesRaw,
                        onValueChange = { revisionNotesRaw = it },
                        label = { Text("Quick Revision Notes (1 per line)") },
                        minLines = 2,
                        modifier = Modifier.fillMaxWidth()
                    )
                    Text("Exam Coverage", style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.SemiBold)
                    FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        INDIAN_MLT_EXAMS.forEach { exam ->
                            val active = exam.code in selectedExams
                            FilterChip(
                                selected = active,
                                onClick = {
                                    selectedExams = if (active && selectedExams.size > 1) selectedExams - exam.code else selectedExams + exam.code
                                },
                                label = { Text(shortExamLabel(exam.code)) }
                            )
                        }
                    }
                    FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        SyllabusScope.entries.forEach { s ->
                            FilterChip(selected = scope == s, onClick = { scope = s }, label = { Text(s.labelEn) })
                        }
                    }
                    FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        SyllabusVerificationStatus.entries.forEach { st ->
                            FilterChip(
                                selected = verification == st,
                                onClick = { verification = st },
                                label = { Text(if (st == SyllabusVerificationStatus.OFFICIAL_VERIFIED) "Official Verified" else "Standard Curriculum") }
                            )
                        }
                    }
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        OutlinedTextField(
                            value = sourceName,
                            onValueChange = { sourceName = it },
                            label = { Text("Source / Notification Citation") },
                            modifier = Modifier.weight(1f)
                        )
                        OutlinedTextField(
                            value = sourceYear,
                            onValueChange = { sourceYear = it.filter { c -> c.isDigit() }.take(4) },
                            label = { Text("Year") },
                            singleLine = true,
                            modifier = Modifier.fillMaxWidth(0.28f)
                        )
                    }
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text("Publish immediately to students")
                        Switch(checked = published, onCheckedChange = { published = it })
                    }
                    Button(
                        onClick = {
                            onAddChapter(
                                AdminChapterDraft(
                                    subjectId = subjectId,
                                    unitName = unitName.trim().ifBlank { "Unit 1: Core Concepts" },
                                    titleEn = titleEn.trim(),
                                    titleHi = titleHi.trim().ifBlank { titleEn.trim() },
                                    summaryEn = summaryEn.trim(),
                                    summaryHi = summaryHi.trim().ifBlank { summaryEn.trim() },
                                    principleEn = principleEn.trim(),
                                    procedureEn = procedureEn.trim(),
                                    highYieldRaw = highYieldRaw,
                                    revisionNotesRaw = revisionNotesRaw,
                                    examCodes = selectedExams.toList(),
                                    syllabusScope = scope,
                                    verificationStatus = verification,
                                    sourceName = sourceName.trim().ifBlank { "Admin Curated Syllabus" },
                                    sourceYear = sourceYear.toIntOrNull() ?: 2025,
                                    published = published
                                )
                            )
                            titleEn = ""
                            titleHi = ""
                            summaryEn = ""
                            summaryHi = ""
                            principleEn = ""
                            procedureEn = ""
                            highYieldRaw = ""
                            revisionNotesRaw = ""
                        },
                        enabled = titleEn.isNotBlank() && summaryEn.isNotBlank(),
                        modifier = Modifier.fillMaxWidth().testTag("admin_save_chapter_btn")
                    ) {
                        Text("Save Chapter to Firestore")
                    }
                }
            }
        }

        item {
            Text(
                "Cloud Chapters (${cloudChapters.size})",
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.Bold
            )
        }

        items(cloudChapters, key = { it.id }) { ch ->
            Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(12.dp)) {
                Row(
                    modifier = Modifier.padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(ch.titleEn, fontWeight = FontWeight.Bold)
                        Text(
                            "${ch.subjectId} • ${ch.unitName.ifBlank { "Core" }} • ${if (ch.published) "Published" else "Draft"}",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    IconButton(onClick = { onDeleteChapter(ch.id) }) {
                        Icon(Icons.Filled.Delete, contentDescription = "Delete chapter", tint = MaterialTheme.colorScheme.error)
                    }
                }
            }
        }
    }
}

@Composable
internal fun AdminTopicsTab(
    subjects: List<SubjectInfo>,
    chapters: List<SyllabusChapter>,
    observeChapterTopics: (String) -> Flow<List<SyllabusTopic>>,
    onAddTopic: (AdminTopicDraft) -> Unit,
    onDeleteTopic: (String, String) -> Unit
) {
    var selectedSubjectId by remember { mutableStateOf(subjects.firstOrNull()?.id ?: "clinical_biochemistry") }
    val chaptersForSubject = remember(chapters, selectedSubjectId) {
        chapters.filter { it.subjectId == selectedSubjectId }.sortedBy { it.orderIndex }
    }
    var selectedChapterId by remember(selectedSubjectId, chaptersForSubject) {
        mutableStateOf(chaptersForSubject.firstOrNull()?.id.orEmpty())
    }

    val cloudTopics by remember(selectedChapterId) {
        observeChapterTopics(selectedChapterId)
    }.collectAsStateWithLifecycle(initialValue = emptyList())

    var titleEn by remember { mutableStateOf("") }
    var titleHi by remember { mutableStateOf("") }
    var summaryEn by remember { mutableStateOf("") }
    var summaryHi by remember { mutableStateOf("") }
    var subtopicsRaw by remember { mutableStateOf("") }
    var published by remember { mutableStateOf(true) }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Card(shape = RoundedCornerShape(16.dp)) {
                Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        "Add Cloud Topic & Subtopics",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                    Text("1. Select Subject", style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.SemiBold)
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        items(subjects, key = { it.id }) { s ->
                            FilterChip(
                                selected = selectedSubjectId == s.id,
                                onClick = { selectedSubjectId = s.id },
                                label = { Text(s.nameEn) }
                            )
                        }
                    }
                    Text("2. Select Chapter (${chaptersForSubject.size})", style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.SemiBold)
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        items(chaptersForSubject, key = { it.id }) { ch ->
                            FilterChip(
                                selected = selectedChapterId == ch.id,
                                onClick = { selectedChapterId = ch.id },
                                label = { Text(ch.titleEn) }
                            )
                        }
                    }
                    OutlinedTextField(
                        value = titleEn,
                        onValueChange = { titleEn = it },
                        label = { Text("Topic Title (English)") },
                        modifier = Modifier.fillMaxWidth().testTag("admin_topic_title_en")
                    )
                    OutlinedTextField(
                        value = titleHi,
                        onValueChange = { titleHi = it },
                        label = { Text("Topic Title (Hindi)") },
                        modifier = Modifier.fillMaxWidth()
                    )
                    OutlinedTextField(
                        value = summaryEn,
                        onValueChange = { summaryEn = it },
                        label = { Text("Topic Summary (English)") },
                        minLines = 2,
                        modifier = Modifier.fillMaxWidth()
                    )
                    OutlinedTextField(
                        value = summaryHi,
                        onValueChange = { summaryHi = it },
                        label = { Text("Topic Summary (Hindi)") },
                        minLines = 2,
                        modifier = Modifier.fillMaxWidth()
                    )
                    OutlinedTextField(
                        value = subtopicsRaw,
                        onValueChange = { subtopicsRaw = it },
                        label = { Text("Subtopics (1 per line: TitleEn | TitleHi | NotesEn | NotesHi)") },
                        minLines = 3,
                        modifier = Modifier.fillMaxWidth().testTag("admin_subtopics_input")
                    )
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text("Publish immediately to students")
                        Switch(checked = published, onCheckedChange = { published = it })
                    }
                    Button(
                        onClick = {
                            onAddTopic(
                                AdminTopicDraft(
                                    chapterId = selectedChapterId,
                                    titleEn = titleEn.trim(),
                                    titleHi = titleHi.trim().ifBlank { titleEn.trim() },
                                    summaryEn = summaryEn.trim(),
                                    summaryHi = summaryHi.trim().ifBlank { summaryEn.trim() },
                                    subtopicsRaw = subtopicsRaw,
                                    published = published
                                )
                            )
                            titleEn = ""
                            titleHi = ""
                            summaryEn = ""
                            summaryHi = ""
                            subtopicsRaw = ""
                        },
                        enabled = selectedChapterId.isNotBlank() && titleEn.isNotBlank(),
                        modifier = Modifier.fillMaxWidth().testTag("admin_save_topic_btn")
                    ) {
                        Text("Save Topic to Chapter")
                    }
                }
            }
        }

        item {
            Spacer(Modifier.height(2.dp))
            Text(
                text = "Cloud Topics for Selected Chapter (${cloudTopics.size})",
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.Bold
            )
        }

        items(cloudTopics, key = { it.id }) { topic ->
            Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(12.dp)) {
                Row(
                    modifier = Modifier.padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(topic.titleEn, fontWeight = FontWeight.Bold)
                        Text(
                            "${topic.subtopics.size} subtopics • ${if (topic.published) "Published" else "Draft"}",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    IconButton(onClick = { onDeleteTopic(selectedChapterId, topic.id) }) {
                        Icon(Icons.Filled.Delete, contentDescription = "Delete topic", tint = MaterialTheme.colorScheme.error)
                    }
                }
            }
        }
    }
}
