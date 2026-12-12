package com.example.ui.screens

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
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
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.data.curriculum.FlashcardsAndDiagramsSeedData
import com.example.ui.components.bilingualLabel
import com.example.ui.theme.StatusSuccess
import com.example.ui.theme.StatusWarning
import com.example.viewmodel.ExamPrepViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FlashcardsScreen(
    viewModel: ExamPrepViewModel,
    onBack: () -> Unit
) {
    val allCards by viewModel.allFlashcards.collectAsStateWithLifecycle()
    val progressList by viewModel.flashcardProgress.collectAsStateWithLifecycle()
    val langMode by viewModel.languageMode.collectAsStateWithLifecycle()

    val progressMap = remember(progressList) { progressList.associateBy { it.cardId } }
    var selectedCategory by remember { mutableStateOf("All") }
    var dueOnly by remember { mutableStateOf(false) }
    var currentIndex by remember { mutableIntStateOf(0) }
    var flipped by remember { mutableStateOf(false) }

    val nowMs = System.currentTimeMillis()
    val filteredCards = remember(allCards, selectedCategory, dueOnly, progressMap) {
        allCards.filter { card ->
            val matchesCat = selectedCategory == "All" || card.category.equals(selectedCategory, ignoreCase = true)
            val prog = progressMap[card.id]
            val isDue = prog == null || prog.status == "need_revision" || prog.nextReviewEpochMs <= nowMs
            matchesCat && (!dueOnly || isDue)
        }
    }

    val safeIndex = if (filteredCards.isEmpty()) 0 else currentIndex.coerceIn(0, filteredCards.lastIndex)
    val rotation by animateFloatAsState(
        targetValue = if (flipped) 180f else 0f,
        animationSpec = tween(durationMillis = 360),
        label = "flashcard_flip"
    )

    val knownCount = progressList.count { it.status == "known" }
    val revisionCount = progressList.count { it.status == "need_revision" }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Spaced Repetition Flashcards") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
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
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("Known: $knownCount  •  Need Revision: $revisionCount", style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.primary)
                FilterChip(
                    selected = dueOnly,
                    onClick = {
                        dueOnly = !dueOnly
                        currentIndex = 0
                        flipped = false
                    },
                    label = { Text("Due Today") }
                )
            }

            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(FlashcardsAndDiagramsSeedData.flashcardCategories) { cat ->
                    FilterChip(
                        selected = selectedCategory == cat,
                        onClick = {
                            selectedCategory = cat
                            currentIndex = 0
                            flipped = false
                        },
                        label = { Text(cat) }
                    )
                }
            }

            if (filteredCards.isEmpty()) {
                Box(Modifier.weight(1f).fillMaxWidth(), contentAlignment = Alignment.Center) {
                    Text("All cards in this deck are reviewed for today!", textAlign = TextAlign.Center)
                }
            } else {
                val card = filteredCards[safeIndex]
                val cardProg = progressMap[card.id]

                Text(
                    text = "Card ${safeIndex + 1} of ${filteredCards.size}  •  ${card.category}  •  Tap card to flip",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f)
                        .graphicsLayer {
                            rotationY = rotation
                            cameraDistance = 12f * density
                        }
                        .clickable { flipped = !flipped }
                        .testTag("flashcard_flip_surface"),
                    shape = RoundedCornerShape(24.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = if (rotation <= 90f) MaterialTheme.colorScheme.surface
                        else MaterialTheme.colorScheme.primaryContainer
                    ),
                    elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(24.dp)
                            .graphicsLayer {
                                if (rotation > 90f) rotationY = 180f
                            },
                        contentAlignment = Alignment.Center
                    ) {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.Center
                        ) {
                            Surface(
                                color = MaterialTheme.colorScheme.secondaryContainer,
                                shape = RoundedCornerShape(999.dp)
                            ) {
                                Text(
                                    text = if (rotation <= 90f) "QUESTION (FRONT)" else "ANSWER (BACK)",
                                    style = MaterialTheme.typography.labelSmall,
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp)
                                )
                            }
                            Spacer(Modifier.height(18.dp))
                            Text(
                                text = if (rotation <= 90f) bilingualLabel(card.frontEn, card.frontHi, langMode)
                                else bilingualLabel(card.backEn, card.backHi, langMode),
                                style = MaterialTheme.typography.headlineSmall,
                                fontWeight = FontWeight.Bold,
                                textAlign = TextAlign.Center
                            )
                            if (rotation > 90f && card.clinicalPearl.isNotBlank()) {
                                Spacer(Modifier.height(16.dp))
                                Surface(
                                    color = MaterialTheme.colorScheme.surface,
                                    shape = RoundedCornerShape(12.dp)
                                ) {
                                    Text(
                                        text = "Clinical Pearl: ${card.clinicalPearl}",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.primary,
                                        textAlign = TextAlign.Center,
                                        modifier = Modifier.padding(12.dp)
                                    )
                                }
                            }
                            if (cardProg != null) {
                                Spacer(Modifier.height(12.dp))
                                Text(
                                    text = "SM-2 Interval: ${cardProg.intervalDays}d • Reviews: ${cardProg.repetitions}",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    OutlinedButton(
                        onClick = {
                            viewModel.recordFlashcardReview(card.id, known = false)
                            flipped = false
                            currentIndex = (safeIndex + 1) % filteredCards.size
                        },
                        modifier = Modifier
                            .weight(1f)
                            .height(52.dp)
                            .testTag("flashcard_revision_btn")
                    ) {
                        Icon(Icons.Filled.Refresh, contentDescription = null, tint = StatusWarning)
                        Spacer(Modifier.width(6.dp))
                        Text("Need Revision", color = StatusWarning)
                    }
                    Button(
                        onClick = {
                            viewModel.recordFlashcardReview(card.id, known = true)
                            flipped = false
                            currentIndex = (safeIndex + 1) % filteredCards.size
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = StatusSuccess),
                        modifier = Modifier
                            .weight(1f)
                            .height(52.dp)
                            .testTag("flashcard_known_btn")
                    ) {
                        Icon(Icons.Filled.Check, contentDescription = null)
                        Spacer(Modifier.width(6.dp))
                        Text("Mark Known")
                    }
                }
            }
        }
    }
}
