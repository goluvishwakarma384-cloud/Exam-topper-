package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectTransformGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.BookmarkBorder
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Fullscreen
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.ZoomIn
import androidx.compose.material.icons.filled.ZoomOut
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.data.model.DiagramItem
import com.example.data.model.LanguageMode

/**
 * Reusable inline topic diagram module implementing:
 *  - Section E: Relevant Labeled Diagram (with zoom controls, full-screen pinch-zoom viewer, bilingual caption, and step flowchart)
 *  - Section F: Diagram Explanation (bilingual explanation + clear numbered labels)
 */
@Composable
fun EmbeddedTopicDiagramSection(
    diagram: DiagramItem,
    languageMode: LanguageMode,
    isBookmarked: Boolean,
    onToggleBookmark: () -> Unit,
    showSectionHeaders: Boolean = true,
    modifier: Modifier = Modifier
) {
    var inlineZoom by remember(diagram.id) { mutableFloatStateOf(1f) }
    var showFullScreen by remember(diagram.id) { mutableStateOf(false) }

    Column(
        modifier = modifier
            .fillMaxWidth()
            .testTag("embedded_diagram_${diagram.id}"),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // --- SECTION E: RELEVANT LABELED DIAGRAM ---
        Card(
            shape = RoundedCornerShape(18.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLow),
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.25f))
        ) {
            Column(
                modifier = Modifier.padding(14.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        if (showSectionHeaders) {
                            Text(
                                text = "E. Relevant Labeled Diagram • नामांकित आरेख",
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.primary
                            )
                        }
                        Text(
                            text = bilingualLabel(diagram.titleEn, diagram.titleHi, languageMode),
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        IconButton(
                            onClick = onToggleBookmark,
                            modifier = Modifier.testTag("diagram_bookmark_btn_${diagram.id}")
                        ) {
                            Icon(
                                imageVector = if (isBookmarked) Icons.Filled.Bookmark else Icons.Filled.BookmarkBorder,
                                contentDescription = "Bookmark diagram",
                                tint = MaterialTheme.colorScheme.primary
                            )
                        }
                        IconButton(
                            onClick = { showFullScreen = true },
                            modifier = Modifier.testTag("diagram_fullscreen_btn_${diagram.id}")
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Fullscreen,
                                contentDescription = "Open full screen diagram viewer",
                                tint = MaterialTheme.colorScheme.primary
                            )
                        }
                    }
                }

                // Inline zoom controls bar (mobile-friendly scaling without hijacking vertical page scroll)
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = MaterialTheme.colorScheme.secondaryContainer
                    ) {
                        Text(
                            text = "${diagram.category} • Zoom ${(inlineZoom * 100).toInt()}%",
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.SemiBold,
                            color = MaterialTheme.colorScheme.onSecondaryContainer
                        )
                    }
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        IconButton(
                            onClick = { inlineZoom = (inlineZoom - 0.25f).coerceAtLeast(1f) },
                            modifier = Modifier.size(36.dp)
                        ) {
                            Icon(Icons.Filled.ZoomOut, contentDescription = "Zoom out diagram", modifier = Modifier.size(20.dp))
                        }
                        IconButton(
                            onClick = { inlineZoom = 1f },
                            modifier = Modifier.size(36.dp)
                        ) {
                            Icon(Icons.Filled.Refresh, contentDescription = "Reset zoom", modifier = Modifier.size(18.dp))
                        }
                        IconButton(
                            onClick = { inlineZoom = (inlineZoom + 0.25f).coerceAtMost(2.5f) },
                            modifier = Modifier.size(36.dp)
                        ) {
                            Icon(Icons.Filled.ZoomIn, contentDescription = "Zoom in diagram", modifier = Modifier.size(20.dp))
                        }
                        TextButton(
                            onClick = { showFullScreen = true },
                            modifier = Modifier.testTag("diagram_expand_text_${diagram.id}")
                        ) {
                            Text("Full View")
                        }
                    }
                }

                // Visual Plate (High-res Drawable OR Crisp Medical Vector Schematic)
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(14.dp))
                        .background(Color.White)
                        .graphicsLayer(
                            scaleX = inlineZoom,
                            scaleY = inlineZoom
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    if (diagram.illustrationRes != null) {
                        Image(
                            painter = painterResource(id = diagram.illustrationRes),
                            contentDescription = diagram.titleEn,
                            contentScale = ContentScale.FillWidth,
                            modifier = Modifier
                                .fillMaxWidth()
                                .heightIn(min = 180.dp, max = 380.dp)
                        )
                    } else {
                        MedicalVectorDiagramPlate(
                            visualKey = diagram.visualKey,
                            fallbackNodes = diagram.flowNodes
                        )
                    }
                }

                // Bilingual Image Caption
                val captionText = bilingualLabel(
                    en = diagram.captionEn.ifBlank { "Figure: ${diagram.titleEn}" },
                    hi = diagram.captionHi.ifBlank { "चित्र: ${diagram.titleHi}" },
                    mode = languageMode
                )
                Surface(
                    shape = RoundedCornerShape(10.dp),
                    color = MaterialTheme.colorScheme.surfaceContainerHighest.copy(alpha = 0.6f),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = captionText,
                        style = MaterialTheme.typography.bodySmall,
                        fontWeight = FontWeight.Medium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(10.dp)
                    )
                }

                // Step-by-Step Pathway Flowchart (where available)
                if (diagram.flowNodes.isNotEmpty()) {
                    Text(
                        text = "Pathway Flowchart • प्रक्रिया फ्लोचार्ट",
                        style = MaterialTheme.typography.labelLarge,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary
                    )
                    InteractiveFlowchartView(diagram.flowNodes)
                }
            }
        }

        // --- SECTION F: DIAGRAM EXPLANATION & NUMBERED LABELS ---
        Card(
            shape = RoundedCornerShape(18.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLow),
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Text(
                    text = if (showSectionHeaders) {
                        "F. Diagram Explanation & Key Labels • आरेख व्याख्या एवं मुख्य बिंदु"
                    } else {
                        "Diagram Explanation & Key Labels • आरेख व्याख्या"
                    },
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )
                Text(
                    text = bilingualLabel(diagram.explanationEn, diagram.explanationHi, languageMode),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )
                if (diagram.labels.isNotEmpty()) {
                    Spacer(Modifier.height(2.dp))
                    diagram.labels.forEach { lbl ->
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(12.dp))
                                .background(MaterialTheme.colorScheme.surfaceContainerHigh.copy(alpha = 0.7f))
                                .padding(10.dp),
                            verticalAlignment = Alignment.Top
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(26.dp)
                                    .clip(CircleShape)
                                    .background(MaterialTheme.colorScheme.primary),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = "${lbl.number}",
                                    style = MaterialTheme.typography.labelSmall,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.onPrimary
                                )
                            }
                            Spacer(Modifier.width(10.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = bilingualLabel(lbl.titleEn, lbl.titleHi, languageMode),
                                    style = MaterialTheme.typography.labelLarge,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                Text(
                                    text = bilingualLabel(lbl.detailEn, lbl.detailHi, languageMode),
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }
                }
            }
        }
    }

    if (showFullScreen) {
        FullScreenDiagramDialog(
            diagram = diagram,
            languageMode = languageMode,
            onDismiss = { showFullScreen = false }
        )
    }
}

/**
 * Full-screen interactive pinch-to-zoom & pan viewer for every topic diagram.
 */
@Composable
fun FullScreenDiagramDialog(
    diagram: DiagramItem,
    languageMode: LanguageMode,
    onDismiss: () -> Unit
) {
    var scale by remember { mutableFloatStateOf(1f) }
    var offset by remember { mutableStateOf(Offset.Zero) }

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Surface(
            modifier = Modifier
                .fillMaxSize()
                .testTag("fullscreen_diagram_dialog"),
            color = MaterialTheme.colorScheme.background
        ) {
            Column(modifier = Modifier.fillMaxSize()) {
                // Top Bar
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(MaterialTheme.colorScheme.surfaceContainer)
                        .padding(horizontal = 12.dp, vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = bilingualLabel(diagram.titleEn, diagram.titleHi, languageMode),
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold,
                            maxLines = 2
                        )
                        Text(
                            text = "Pinch or use +/- to zoom (${(scale * 100).toInt()}%) • Drag to pan",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        IconButton(onClick = { scale = (scale - 0.5f).coerceAtLeast(1f); if (scale == 1f) offset = Offset.Zero }) {
                            Icon(Icons.Filled.ZoomOut, contentDescription = "Zoom out")
                        }
                        IconButton(onClick = { scale = 1f; offset = Offset.Zero }) {
                            Icon(Icons.Filled.Refresh, contentDescription = "Reset view")
                        }
                        IconButton(onClick = { scale = (scale + 0.5f).coerceAtMost(4f) }) {
                            Icon(Icons.Filled.ZoomIn, contentDescription = "Zoom in")
                        }
                        IconButton(
                            onClick = onDismiss,
                            modifier = Modifier.testTag("fullscreen_diagram_close")
                        ) {
                            Icon(Icons.Filled.Close, contentDescription = "Close full screen viewer")
                        }
                    }
                }

                // Pinch-to-Zoom & Pan Viewport
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth()
                        .background(Color.White)
                        .pointerInput(Unit) {
                            detectTransformGestures { _, pan, zoom, _ ->
                                val newScale = (scale * zoom).coerceIn(1f, 4f)
                                scale = newScale
                                offset = if (newScale > 1f) {
                                    Offset(
                                        x = (offset.x + pan.x).coerceIn(-600f, 600f),
                                        y = (offset.y + pan.y).coerceIn(-600f, 600f)
                                    )
                                } else {
                                    Offset.Zero
                                }
                            }
                        }
                        .padding(12.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .graphicsLayer(
                                scaleX = scale,
                                scaleY = scale,
                                translationX = offset.x,
                                translationY = offset.y
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        if (diagram.illustrationRes != null) {
                            Image(
                                painter = painterResource(id = diagram.illustrationRes),
                                contentDescription = diagram.titleEn,
                                contentScale = ContentScale.Fit,
                                modifier = Modifier.fillMaxWidth()
                            )
                        } else {
                            MedicalVectorDiagramPlate(
                                visualKey = diagram.visualKey,
                                fallbackNodes = diagram.flowNodes
                            )
                        }
                    }
                }

                // Caption & Labels Footer
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(max = 180.dp)
                        .background(MaterialTheme.colorScheme.surfaceContainerLow)
                        .verticalScroll(rememberScrollState())
                        .padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Text(
                        text = bilingualLabel(
                            diagram.captionEn.ifBlank { diagram.explanationEn },
                            diagram.captionHi.ifBlank { diagram.explanationHi },
                            languageMode
                        ),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    diagram.labels.forEach { lbl ->
                        Text(
                            text = "${lbl.number}. ${lbl.titleEn}: ${lbl.detailEn}",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        }
    }
}
