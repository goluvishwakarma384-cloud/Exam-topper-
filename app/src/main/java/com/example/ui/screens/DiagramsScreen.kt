package com.example.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.ui.components.EmbeddedTopicDiagramSection
import com.example.ui.components.McqOptionCard
import com.example.ui.components.McqOptionVisualState
import com.example.ui.components.bilingualLabel
import com.example.ui.theme.LocalIsDarkTheme
import com.example.ui.theme.StatusError
import com.example.ui.theme.StatusErrorOnDark
import com.example.ui.theme.StatusSuccess
import com.example.ui.theme.StatusSuccessOnDark
import com.example.viewmodel.ExamPrepViewModel

/**
 * Bookmark / deep-link viewer for a single diagram, backed by the unified zoomable
 * EmbeddedTopicDiagramSection and direct jump to the diagram's parent Topic Page.
 * (No standalone Diagrams library screen exists — all diagrams live inside their syllabus topics.)
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DiagramDetailScreen(
    diagramId: String,
    viewModel: ExamPrepViewModel,
    onBack: () -> Unit,
    onAskAiExplain: (String) -> Unit,
    onOpenTopic: (String, String) -> Unit = { _, _ -> }
) {
    val diagrams by viewModel.allDiagrams.collectAsStateWithLifecycle()
    val langMode by viewModel.languageMode.collectAsStateWithLifecycle()
    val bookmarks by viewModel.bookmarks.collectAsStateWithLifecycle()

    val diag = diagrams.firstOrNull { it.id == diagramId }
    if (diag == null) {
        Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Text("Diagram not found")
        }
        return
    }

    val isBookmarked = bookmarks.any { it.itemId == diag.id && it.itemType == "diagram" }
    val answeredMcqs = remember(diagramId) { mutableStateMapOf<String, Int>() }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(diag.category) },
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
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            item {
                EmbeddedTopicDiagramSection(
                    diagram = diag,
                    languageMode = langMode,
                    isBookmarked = isBookmarked,
                    onToggleBookmark = {
                        viewModel.toggleBookmark(diag.id, "diagram", diag.subjectId, diag.titleEn, diag.titleHi)
                    },
                    showSectionHeaders = false
                )
            }

            if (diag.chapterId.isNotBlank() && diag.topicId.isNotBlank()) {
                item {
                    OutlinedButton(
                        onClick = { onOpenTopic(diag.chapterId, diag.topicId) },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Icon(Icons.AutoMirrored.Filled.MenuBook, contentDescription = null)
                        Spacer(Modifier.width(8.dp))
                        Text("Open Full Syllabus Topic Page")
                    }
                }
            }

            if (diag.diagramMcqs.isNotEmpty()) {
                item {
                    Text(
                        text = "Diagram-Based MCQs",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
                items(diag.diagramMcqs, key = { it.id }) { mcq ->
                    val picked = answeredMcqs[mcq.id]
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(14.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                    ) {
                        Column(Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Text(
                                text = bilingualLabel(mcq.questionEn, mcq.questionHi, langMode),
                                style = MaterialTheme.typography.bodyMedium,
                                fontWeight = FontWeight.SemiBold
                            )
                            (0 until 4).forEach { idx ->
                                val showFeedback = picked != null
                                val optionState = when {
                                    showFeedback && idx == mcq.correctIndex -> McqOptionVisualState.CORRECT
                                    picked == idx && idx != mcq.correctIndex -> McqOptionVisualState.INCORRECT
                                    else -> McqOptionVisualState.UNSELECTED
                                }
                                McqOptionCard(
                                    optionIndex = idx,
                                    optionText = mcq.optionText(idx, langMode),
                                    state = optionState,
                                    enabled = picked == null,
                                    onClick = { if (picked == null) answeredMcqs[mcq.id] = idx },
                                    testTagPrefix = "diagram_mcq_${mcq.id}_opt_$idx"
                                )
                            }
                            if (picked != null) {
                                val isDark = LocalIsDarkTheme.current
                                val feedbackColor = if (picked == mcq.correctIndex) {
                                    if (isDark) StatusSuccessOnDark else StatusSuccess
                                } else {
                                    if (isDark) StatusErrorOnDark else StatusError
                                }
                                Text(
                                    text = bilingualLabel(mcq.explanationEn, mcq.explanationHi, langMode),
                                    style = MaterialTheme.typography.bodySmall,
                                    color = feedbackColor,
                                    fontWeight = FontWeight.Medium
                                )
                            }
                        }
                    }
                }
            }

            item {
                Button(
                    onClick = {
                        onAskAiExplain("Explain the diagram '${diag.titleEn}' step by step in simple Hindi and English with high-yield exam questions.")
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Icon(Icons.Filled.AutoAwesome, contentDescription = null)
                    Spacer(Modifier.width(8.dp))
                    Text("Ask AI Tutor to Explain This Diagram")
                }
            }
        }
    }
}
