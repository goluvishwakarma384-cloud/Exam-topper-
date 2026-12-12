package com.example.ui.screens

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
import androidx.compose.material.icons.filled.Download
import androidx.compose.material.icons.filled.PictureAsPdf
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Summarize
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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.core.PdfNotesExporter
import com.example.data.model.LanguageMode
import com.example.data.model.SubjectInfo
import com.example.data.model.SyllabusChapter
import com.example.ui.components.BilingualHeading
import com.example.ui.components.ErrorBannerCard
import com.example.ui.components.subjectIconFor
import com.example.ui.theme.StatusSuccess
import com.example.ui.theme.StatusSuccessContainer

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PdfNotesScreen(
    subjects: List<SubjectInfo>,
    chapters: List<SyllabusChapter>,
    defaultLanguageMode: LanguageMode,
    onBack: () -> Unit,
    onOpenChapter: (String) -> Unit
) {
    val context = LocalContext.current
    var selectedSubjectId by remember { mutableStateOf("all") }
    var exportLang by remember { mutableStateOf(defaultLanguageMode) }
    var searchQuery by remember { mutableStateOf("") }
    var feedbackMessage by remember { mutableStateOf<String?>(null) }
    var errorMessage by remember { mutableStateOf<String?>(null) }

    val subjectMap = remember(subjects) { subjects.associateBy { it.id } }

    val filteredChapters = remember(chapters, selectedSubjectId, searchQuery) {
        chapters.filter { ch ->
            val matchSubject = selectedSubjectId == "all" || ch.subjectId == selectedSubjectId
            val q = searchQuery.trim()
            val matchSearch = q.isBlank() ||
                ch.titleEn.contains(q, ignoreCase = true) ||
                ch.titleHi.contains(q, ignoreCase = true) ||
                (subjectMap[ch.subjectId]?.nameEn?.contains(q, ignoreCase = true) == true)
            matchSubject && matchSearch
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text("PDF Notes Library", fontWeight = FontWeight.Bold)
                        Text(
                            "Print-Friendly Notes & 1-Page Revision Charts",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onBack, modifier = Modifier.testTag("pdf_back_btn")) {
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
                Card(
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                Icons.Filled.PictureAsPdf,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary
                            )
                            Spacer(Modifier.width(8.dp))
                            Text(
                                "PDF Export Language",
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onPrimaryContainer
                            )
                        }
                        Spacer(Modifier.height(8.dp))
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            LanguageMode.entries.forEach { mode ->
                                FilterChip(
                                    selected = exportLang == mode,
                                    onClick = { exportLang = mode },
                                    label = { Text(mode.label) },
                                    modifier = Modifier.testTag("pdf_lang_${mode.name.lowercase()}")
                                )
                            }
                        }
                        Spacer(Modifier.height(6.dp))
                        Text(
                            "Generates colorful A4 tables, highlighted examiner points, and compact 1-page revision charts ready for printing or offline study.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onPrimaryContainer
                        )
                    }
                }
            }

            if (feedbackMessage != null) {
                item {
                    Surface(
                        color = StatusSuccessContainer,
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = feedbackMessage.orEmpty(),
                            color = StatusSuccess,
                            style = MaterialTheme.typography.bodySmall,
                            fontWeight = FontWeight.SemiBold,
                            modifier = Modifier.padding(12.dp)
                        )
                    }
                }
            }

            if (errorMessage != null) {
                item {
                    ErrorBannerCard(message = errorMessage.orEmpty()) { errorMessage = null }
                }
            }

            item {
                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = { searchQuery = it },
                    placeholder = { Text("Search chapter or subject PDF...") },
                    leadingIcon = { Icon(Icons.Filled.Search, contentDescription = null) },
                    singleLine = true,
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("pdf_search_input")
                )
            }

            item {
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    item {
                        FilterChip(
                            selected = selectedSubjectId == "all",
                            onClick = { selectedSubjectId = "all" },
                            label = { Text("All Subjects (${chapters.size})") },
                            modifier = Modifier.testTag("pdf_filter_all")
                        )
                    }
                    items(subjects, key = { it.id }) { subject ->
                        FilterChip(
                            selected = selectedSubjectId == subject.id,
                            onClick = { selectedSubjectId = subject.id },
                            label = { Text(subject.nameEn) },
                            modifier = Modifier.testTag("pdf_filter_${subject.id}")
                        )
                    }
                }
            }

            items(filteredChapters, key = { it.id }) { chapter ->
                val subject = subjectMap[chapter.subjectId]
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("pdf_chapter_card_${chapter.id}"),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = subjectIconFor(subject?.iconName ?: "biotech"),
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(20.dp)
                            )
                            Spacer(Modifier.width(8.dp))
                            Text(
                                text = subject?.nameEn ?: chapter.subjectId,
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.primary,
                                fontWeight = FontWeight.SemiBold,
                                modifier = Modifier.weight(1f)
                            )
                            Surface(
                                color = MaterialTheme.colorScheme.secondaryContainer,
                                shape = RoundedCornerShape(8.dp)
                            ) {
                                Text(
                                    text = "${chapter.normalRanges.size} tables • ${chapter.highYieldPointsEn.size} pts",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onSecondaryContainer,
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                                )
                            }
                        }

                        Spacer(Modifier.height(8.dp))
                        BilingualHeading(
                            en = chapter.titleEn,
                            hi = chapter.titleHi,
                            mode = exportLang
                        )

                        Spacer(Modifier.height(12.dp))
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Button(
                                onClick = {
                                    errorMessage = null
                                    val subjObj = subject ?: SubjectInfo(
                                        chapter.subjectId, chapter.subjectId, chapter.subjectId,
                                        "Core MLT", "", "biotech"
                                    )
                                    val res = PdfNotesExporter.exportChapterPdf(
                                        context = context,
                                        subject = subjObj,
                                        chapter = chapter,
                                        languageMode = exportLang,
                                        onePageRevision = false
                                    )
                                    res.onSuccess { file ->
                                        feedbackMessage = "Generated Full PDF: ${file.name}"
                                        PdfNotesExporter.shareOrOpenPdf(context, file)
                                    }.onFailure { e ->
                                        errorMessage = e.localizedMessage ?: "PDF generation failed"
                                    }
                                },
                                modifier = Modifier
                                    .weight(1f)
                                    .testTag("pdf_export_full_${chapter.id}")
                            ) {
                                Icon(Icons.Filled.Download, contentDescription = null, modifier = Modifier.size(18.dp))
                                Spacer(Modifier.width(6.dp))
                                Text("Full PDF")
                            }

                            OutlinedButton(
                                onClick = {
                                    errorMessage = null
                                    val subjObj = subject ?: SubjectInfo(
                                        chapter.subjectId, chapter.subjectId, chapter.subjectId,
                                        "Core MLT", "", "biotech"
                                    )
                                    val res = PdfNotesExporter.exportChapterPdf(
                                        context = context,
                                        subject = subjObj,
                                        chapter = chapter,
                                        languageMode = exportLang,
                                        onePageRevision = true
                                    )
                                    res.onSuccess { file ->
                                        feedbackMessage = "Generated 1-Page Chart: ${file.name}"
                                        PdfNotesExporter.shareOrOpenPdf(context, file)
                                    }.onFailure { e ->
                                        errorMessage = e.localizedMessage ?: "Revision chart export failed"
                                    }
                                },
                                modifier = Modifier
                                    .weight(1f)
                                    .testTag("pdf_export_chart_${chapter.id}")
                            ) {
                                Icon(Icons.Filled.Summarize, contentDescription = null, modifier = Modifier.size(18.dp))
                                Spacer(Modifier.width(6.dp))
                                Text("1-Page Chart")
                            }
                        }

                        Spacer(Modifier.height(6.dp))
                        OutlinedButton(
                            onClick = { onOpenChapter(chapter.id) },
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("pdf_read_chapter_${chapter.id}")
                        ) {
                            Text("Read Notes In-App")
                        }
                    }
                }
            }
        }
    }
}
