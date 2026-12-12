package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccessibilityNew
import androidx.compose.material.icons.filled.Biotech
import androidx.compose.material.icons.filled.Bloodtype
import androidx.compose.material.icons.filled.Calculate
import androidx.compose.material.icons.filled.Computer
import androidx.compose.material.icons.filled.Coronavirus
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.material.icons.filled.Cancel
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.HealthAndSafety
import androidx.compose.material.icons.filled.Hub
import androidx.compose.material.icons.filled.Layers
import androidx.compose.material.icons.filled.PrecisionManufacturing
import androidx.compose.material.icons.filled.Psychology
import androidx.compose.material.icons.filled.Public
import androidx.compose.material.icons.filled.Science
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material.icons.filled.Translate
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material.icons.filled.VolunteerActivism
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.data.model.DifficultyLevel
import com.example.data.model.FlowchartNode
import com.example.data.model.LanguageMode
import com.example.data.model.VerificationStatus
import com.example.ui.theme.ClinicalOnSurfaceLight
import com.example.ui.theme.ClinicalOnSurfaceVariantLight
import com.example.ui.theme.ClinicalOutlineLight
import com.example.ui.theme.ClinicalSurfaceLight
import com.example.ui.theme.ClinicalSurfaceVariantLight
import com.example.ui.theme.LocalIsDarkTheme
import com.example.ui.theme.McqCorrectBorder
import com.example.ui.theme.McqCorrectContainer
import com.example.ui.theme.McqIncorrectBorder
import com.example.ui.theme.McqIncorrectContainer
import com.example.ui.theme.McqOnCorrectContainer
import com.example.ui.theme.McqOnCorrectSecondary
import com.example.ui.theme.McqOnIncorrectContainer
import com.example.ui.theme.McqOnIncorrectSecondary
import com.example.ui.theme.McqOnSelectedDarkContainer
import com.example.ui.theme.McqOnSelectedDarkSecondary
import com.example.ui.theme.McqOnSelectedLightContainer
import com.example.ui.theme.McqOnSelectedLightSecondary
import com.example.ui.theme.McqOnUnselectedDarkContainer
import com.example.ui.theme.McqOnUnselectedDarkSecondary
import com.example.ui.theme.McqSelectedDarkContainer
import com.example.ui.theme.McqSelectedLightContainer
import com.example.ui.theme.McqUnselectedDarkBadgeBg
import com.example.ui.theme.McqUnselectedDarkBorder
import com.example.ui.theme.McqUnselectedDarkContainer
import com.example.ui.theme.MedicalBlueOnPrimary
import com.example.ui.theme.MedicalBlueOnPrimaryDark
import com.example.ui.theme.MedicalBluePrimary
import com.example.ui.theme.MedicalBluePrimaryDark
import com.example.ui.theme.StatusError
import com.example.ui.theme.StatusErrorContainer
import com.example.ui.theme.StatusOnErrorContainer
import com.example.ui.theme.StatusOnSuccessContainer
import com.example.ui.theme.StatusOnWarningContainer
import com.example.ui.theme.StatusReviewContainer
import com.example.ui.theme.StatusReviewPurple
import com.example.ui.theme.StatusSuccess
import com.example.ui.theme.StatusSuccessContainer
import com.example.ui.theme.StatusWarning
import com.example.ui.theme.StatusWarningContainer

fun subjectIconFor(iconName: String): ImageVector = when (iconName) {
    "science" -> Icons.Filled.Science
    "bloodtype" -> Icons.Filled.Bloodtype
    "biotech" -> Icons.Filled.Biotech
    "coronavirus" -> Icons.Filled.Coronavirus
    "layers" -> Icons.Filled.Layers
    "shield" -> Icons.Filled.Shield
    "volunteer_activism" -> Icons.Filled.VolunteerActivism
    "accessibility_new" -> Icons.Filled.AccessibilityNew
    "hub" -> Icons.Filled.Hub
    "precision_manufacturing" -> Icons.Filled.PrecisionManufacturing
    "verified" -> Icons.Filled.Verified
    "health_and_safety" -> Icons.Filled.HealthAndSafety
    "computer" -> Icons.Filled.Computer
    "psychology" -> Icons.Filled.Psychology
    "public" -> Icons.Filled.Public
    "calculate" -> Icons.Filled.Calculate
    "translate" -> Icons.Filled.Translate
    else -> Icons.Filled.Biotech
}

fun bilingualLabel(en: String, hi: String, mode: LanguageMode): String = when (mode) {
    LanguageMode.ENGLISH -> en
    LanguageMode.HINDI -> hi.ifBlank { en }
    LanguageMode.BILINGUAL -> if (hi.isBlank() || hi == en) en else "$en\n$hi"
}

@Composable
fun BilingualHeading(
    en: String,
    hi: String,
    mode: LanguageMode,
    modifier: Modifier = Modifier,
    maxLines: Int = 3
) {
    Column(modifier = modifier) {
        when (mode) {
            LanguageMode.ENGLISH -> Text(
                text = en,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold,
                maxLines = maxLines,
                overflow = TextOverflow.Ellipsis
            )
            LanguageMode.HINDI -> Text(
                text = hi.ifBlank { en },
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold,
                maxLines = maxLines,
                overflow = TextOverflow.Ellipsis
            )
            LanguageMode.BILINGUAL -> {
                Text(
                    text = en,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold,
                    maxLines = maxLines,
                    overflow = TextOverflow.Ellipsis
                )
                if (hi.isNotBlank() && hi != en) {
                    Spacer(Modifier.height(2.dp))
                    Text(
                        text = hi,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = maxLines,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }
        }
    }
}

@Composable
fun VerificationBadge(status: VerificationStatus, modifier: Modifier = Modifier) {
    val (bg, fg) = when (status) {
        VerificationStatus.VERIFIED_PYQ -> StatusSuccessContainer to StatusSuccess
        VerificationStatus.MEMORY_BASED -> StatusWarningContainer to StatusWarning
        VerificationStatus.PRACTICE_BANK -> MaterialTheme.colorScheme.secondaryContainer to MaterialTheme.colorScheme.onSecondaryContainer
    }
    Surface(
        color = bg,
        shape = RoundedCornerShape(999.dp),
        modifier = modifier
    ) {
        Text(
            text = status.labelEn,
            style = MaterialTheme.typography.labelSmall,
            color = fg,
            fontWeight = FontWeight.SemiBold,
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
        )
    }
}

@Composable
fun DifficultyBadge(difficulty: DifficultyLevel, modifier: Modifier = Modifier) {
    val (bg, fg) = when (difficulty) {
        DifficultyLevel.EASY -> StatusSuccessContainer to StatusSuccess
        DifficultyLevel.MODERATE -> MaterialTheme.colorScheme.primaryContainer to MaterialTheme.colorScheme.onPrimaryContainer
        DifficultyLevel.HARD -> StatusWarningContainer to StatusWarning
        DifficultyLevel.EXAM_LEVEL -> StatusReviewContainer to StatusReviewPurple
    }
    Surface(
        color = bg,
        shape = RoundedCornerShape(999.dp),
        modifier = modifier
    ) {
        Text(
            text = difficulty.labelEn,
            style = MaterialTheme.typography.labelSmall,
            color = fg,
            fontWeight = FontWeight.SemiBold,
            modifier = Modifier.padding(horizontal = 9.dp, vertical = 3.dp)
        )
    }
}

@Composable
fun InteractiveFlowchartView(
    nodes: List<FlowchartNode>,
    modifier: Modifier = Modifier
) {
    if (nodes.isEmpty()) return
    val connectorColor = MaterialTheme.colorScheme.primary
    Column(
        modifier = modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        nodes.forEachIndexed { idx, node ->
            val accent = Color(node.accentHex)
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(14.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.5.dp, accent.copy(alpha = 0.65f)),
                elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
            ) {
                Row(
                    modifier = Modifier.padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(30.dp)
                            .clip(CircleShape)
                            .background(accent),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "${idx + 1}",
                            color = Color.White,
                            style = MaterialTheme.typography.labelLarge
                        )
                    }
                    Spacer(Modifier.width(12.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = node.title,
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        if (node.subtitle.isNotBlank()) {
                            Spacer(Modifier.height(2.dp))
                            Text(
                                text = node.subtitle,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }
            if (idx < nodes.lastIndex) {
                Canvas(
                    modifier = Modifier
                        .height(22.dp)
                        .width(24.dp)
                ) {
                    val cx = size.width / 2f
                    drawLine(
                        color = connectorColor,
                        start = Offset(cx, 0f),
                        end = Offset(cx, size.height - 6f),
                        strokeWidth = 4f
                    )
                    val arrow = Path().apply {
                        moveTo(cx - 7f, size.height - 10f)
                        lineTo(cx, size.height)
                        lineTo(cx + 7f, size.height - 10f)
                        close()
                    }
                    drawPath(arrow, color = connectorColor)
                }
            }
        }
    }
}

@Composable
fun ErrorBannerCard(message: String, onDismiss: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 6.dp),
        colors = CardDefaults.cardColors(
            containerColor = StatusErrorContainer,
            contentColor = StatusOnErrorContainer
        ),
        shape = RoundedCornerShape(12.dp)
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = message,
                color = StatusOnErrorContainer,
                style = MaterialTheme.typography.bodySmall,
                modifier = Modifier.weight(1f)
            )
            Spacer(Modifier.width(8.dp))
            androidx.compose.material3.TextButton(onClick = onDismiss) {
                Text("OK", color = StatusError, fontWeight = FontWeight.Bold)
            }
        }
    }
}

enum class McqOptionVisualState {
    UNSELECTED,
    SELECTED,
    CORRECT,
    INCORRECT
}

data class McqOptionPalette(
    val containerColor: Color,
    val textColor: Color,
    val secondaryTextColor: Color,
    val borderColor: Color,
    val badgeBackground: Color,
    val badgeTextColor: Color,
    val iconTint: Color
)

fun resolveMcqOptionPalette(
    state: McqOptionVisualState,
    isDarkTheme: Boolean
): McqOptionPalette = when (state) {
    McqOptionVisualState.CORRECT -> McqOptionPalette(
        containerColor = McqCorrectContainer,
        textColor = McqOnCorrectContainer,
        secondaryTextColor = McqOnCorrectSecondary,
        borderColor = McqCorrectBorder,
        badgeBackground = McqCorrectBorder,
        badgeTextColor = Color.White,
        iconTint = McqCorrectBorder
    )
    McqOptionVisualState.INCORRECT -> McqOptionPalette(
        containerColor = McqIncorrectContainer,
        textColor = McqOnIncorrectContainer,
        secondaryTextColor = McqOnIncorrectSecondary,
        borderColor = McqIncorrectBorder,
        badgeBackground = McqIncorrectBorder,
        badgeTextColor = Color.White,
        iconTint = McqIncorrectBorder
    )
    McqOptionVisualState.SELECTED -> if (isDarkTheme) {
        McqOptionPalette(
            containerColor = McqSelectedDarkContainer,
            textColor = McqOnSelectedDarkContainer,
            secondaryTextColor = McqOnSelectedDarkSecondary,
            borderColor = MedicalBluePrimaryDark,
            badgeBackground = MedicalBluePrimaryDark,
            badgeTextColor = MedicalBlueOnPrimaryDark,
            iconTint = MedicalBluePrimaryDark
        )
    } else {
        McqOptionPalette(
            containerColor = McqSelectedLightContainer,
            textColor = McqOnSelectedLightContainer,
            secondaryTextColor = McqOnSelectedLightSecondary,
            borderColor = MedicalBluePrimary,
            badgeBackground = MedicalBluePrimary,
            badgeTextColor = MedicalBlueOnPrimary,
            iconTint = MedicalBluePrimary
        )
    }
    McqOptionVisualState.UNSELECTED -> if (isDarkTheme) {
        McqOptionPalette(
            containerColor = McqUnselectedDarkContainer,
            textColor = McqOnUnselectedDarkContainer,
            secondaryTextColor = McqOnUnselectedDarkSecondary,
            borderColor = McqUnselectedDarkBorder,
            badgeBackground = McqUnselectedDarkBadgeBg,
            badgeTextColor = MedicalBluePrimaryDark,
            iconTint = McqOnUnselectedDarkSecondary
        )
    } else {
        McqOptionPalette(
            containerColor = ClinicalSurfaceLight,
            textColor = ClinicalOnSurfaceLight,
            secondaryTextColor = ClinicalOnSurfaceVariantLight,
            borderColor = ClinicalOutlineLight,
            badgeBackground = ClinicalSurfaceVariantLight,
            badgeTextColor = MedicalBluePrimary,
            iconTint = ClinicalOnSurfaceVariantLight
        )
    }
}

@Composable
fun McqOptionCard(
    optionIndex: Int,
    optionText: String,
    state: McqOptionVisualState,
    enabled: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    optionNote: String? = null,
    testTagPrefix: String? = null
) {
    val isDark = LocalIsDarkTheme.current
    val palette = resolveMcqOptionPalette(state, isDark)
    val letter = ('A' + optionIndex.coerceIn(0, 3)).toString()
    val safeOptionText = optionText.trim().ifBlank { "Option $letter" }
    val borderWidth = if (state == McqOptionVisualState.UNSELECTED) 1.2.dp else 2.dp

    Card(
        modifier = modifier
            .fillMaxWidth()
            .defaultMinSize(minHeight = 52.dp)
            .clip(RoundedCornerShape(14.dp))
            .clickable(enabled = enabled, onClick = onClick)
            .let { if (testTagPrefix != null) it.testTag(testTagPrefix) else it },
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(
            containerColor = palette.containerColor,
            contentColor = palette.textColor,
            disabledContainerColor = palette.containerColor,
            disabledContentColor = palette.textColor
        ),
        border = BorderStroke(borderWidth, palette.borderColor),
        elevation = CardDefaults.cardElevation(defaultElevation = if (state == McqOptionVisualState.UNSELECTED) 0.5.dp else 1.5.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 14.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(28.dp)
                    .clip(CircleShape)
                    .background(palette.badgeBackground),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = letter,
                    color = palette.badgeTextColor,
                    style = MaterialTheme.typography.labelLarge,
                    fontWeight = FontWeight.Bold
                )
            }
            Spacer(Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = safeOptionText,
                    color = palette.textColor,
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = if (state != McqOptionVisualState.UNSELECTED) FontWeight.Bold else FontWeight.Medium
                )
                if (!optionNote.isNullOrBlank()) {
                    Spacer(Modifier.height(4.dp))
                    Text(
                        text = optionNote,
                        color = palette.secondaryTextColor,
                        style = MaterialTheme.typography.bodySmall
                    )
                }
            }
            when (state) {
                McqOptionVisualState.CORRECT -> {
                    Spacer(Modifier.width(8.dp))
                    Icon(
                        imageVector = Icons.Filled.CheckCircle,
                        contentDescription = "Correct answer",
                        tint = palette.iconTint,
                        modifier = Modifier
                            .size(22.dp)
                            .let {
                                if (testTagPrefix != null) it.testTag("${testTagPrefix}_correct_icon") else it
                            }
                    )
                }
                McqOptionVisualState.INCORRECT -> {
                    Spacer(Modifier.width(8.dp))
                    Icon(
                        imageVector = Icons.Filled.Cancel,
                        contentDescription = "Incorrect answer",
                        tint = palette.iconTint,
                        modifier = Modifier
                            .size(22.dp)
                            .let {
                                if (testTagPrefix != null) it.testTag("${testTagPrefix}_incorrect_icon") else it
                            }
                    )
                }
                McqOptionVisualState.SELECTED -> {
                    Spacer(Modifier.width(8.dp))
                    Icon(
                        imageVector = Icons.Filled.CheckCircle,
                        contentDescription = "Selected option",
                        tint = palette.iconTint,
                        modifier = Modifier
                            .size(20.dp)
                            .let {
                                if (testTagPrefix != null) it.testTag("${testTagPrefix}_selected_icon") else it
                            }
                    )
                }
                McqOptionVisualState.UNSELECTED -> Unit
            }
        }
    }
}

