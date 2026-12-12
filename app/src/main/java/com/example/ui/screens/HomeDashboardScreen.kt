package com.example.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.filled.AdminPanelSettings
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.DarkMode
import androidx.compose.material.icons.filled.ErrorOutline
import androidx.compose.material.icons.filled.HistoryEdu
import androidx.compose.material.icons.filled.LightMode
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.Logout
import androidx.compose.material.icons.filled.PictureAsPdf
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material.icons.filled.Style
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material.icons.filled.Translate
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.R
import com.example.data.model.INDIAN_MLT_EXAMS
import com.example.data.model.LanguageMode
import com.example.data.model.ThemeMode
import com.example.ui.theme.ClinicalTealSecondary
import com.example.ui.theme.LabEmeraldTertiary
import com.example.ui.theme.MedicalBluePrimary
import com.example.ui.theme.StatusReviewPurple
import com.example.ui.theme.StatusWarning
import com.example.viewmodel.ExamPrepViewModel

private data class QuickModuleTile(
    val titleEn: String,
    val titleHi: String,
    val subtitle: String,
    val icon: ImageVector,
    val accent: Color,
    val route: String,
    val testTag: String
)

@Composable
fun HomeDashboardScreen(
    viewModel: ExamPrepViewModel,
    onNavigate: (String) -> Unit,
    onSignOut: () -> Unit
) {
    val profile by viewModel.userProfile.collectAsStateWithLifecycle()
    val isAdmin by viewModel.isAdmin.collectAsStateWithLifecycle()
    val langMode by viewModel.languageMode.collectAsStateWithLifecycle()
    val themeMode by viewModel.themeMode.collectAsStateWithLifecycle()
    val subjects by viewModel.allSubjects.collectAsStateWithLifecycle()
    val chapters by viewModel.allChapters.collectAsStateWithLifecycle()
    val questions by viewModel.allQuestions.collectAsStateWithLifecycle()
    val wrongAnswers by viewModel.wrongAnswers.collectAsStateWithLifecycle()
    val bookmarks by viewModel.bookmarks.collectAsStateWithLifecycle()
    val attempts by viewModel.testAttempts.collectAsStateWithLifecycle()

    val completedCount = profile?.completedChapterIds?.size ?: 0
    val totalChapters = chapters.size.coerceAtLeast(1)
    val syllabusPct = (completedCount * 100 / totalChapters).coerceIn(0, 100)
    val activeWrongCount = wrongAnswers.count { !it.mastered }

    val tiles = buildList {
        add(QuickModuleTile("Complete Syllabus", "संपूर्ण पाठ्यक्रम", "${subjects.size} Subjects • ${chapters.size} Ch", Icons.AutoMirrored.Filled.MenuBook, MedicalBluePrimary, "syllabus", "tile_syllabus"))
        add(QuickModuleTile("PYQ Papers", "पिछले प्रश्न पत्र", "MP5 • AIIMS • RRB • ESIC", Icons.Filled.HistoryEdu, ClinicalTealSecondary, "pyqs", "tile_pyqs"))
        add(QuickModuleTile("MCQ Practice", "MCQ अभ्यास", "20/50/100/200 Daily Tests", Icons.Filled.Quiz, LabEmeraldTertiary, "practice", "tile_practice"))
        add(QuickModuleTile("Mock Tests", "मॉक टेस्ट", "Timer • Palette • Analytics", Icons.Filled.Timer, Color(0xFFD84315), "mock_setup", "tile_mock"))
        add(QuickModuleTile("Flashcards", "फ्लैशकार्ड्स", "Spaced Repetition Deck", Icons.Filled.Style, StatusReviewPurple, "flashcards", "tile_flashcards"))
        add(QuickModuleTile("PDF Notes", "PDF नोट्स", "Print-Ready Bilingual Export", Icons.Filled.PictureAsPdf, Color(0xFFC62828), "pdf_notes", "tile_pdf_notes"))
        add(QuickModuleTile("AI Study Tutor", "AI अध्ययन सहायक", "Hindi + English Gemini", Icons.Filled.AutoAwesome, Color(0xFF00695C), "ai_tutor", "tile_ai_tutor"))
        add(QuickModuleTile("Wrong Notebook", "गलत प्रश्न नोटबुक", "$activeWrongCount Need Revision", Icons.Filled.ErrorOutline, StatusWarning, "wrong_notebook", "tile_wrong_notebook"))
        add(QuickModuleTile("Bookmarks", "बुकमार्क संग्रह", "${bookmarks.size} Saved Items", Icons.Filled.Bookmark, Color(0xFF3949AB), "bookmarks", "tile_bookmarks"))
        if (isAdmin) {
            add(QuickModuleTile("Admin Panel", "एडमिन पैनल", "Manage Content & CSV", Icons.Filled.AdminPanelSettings, Color(0xFF283593), "admin", "tile_admin"))
        }
    }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        // Top Header with Bilingual & Theme Switcher
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "EXAMprep",
                        style = MaterialTheme.typography.headlineMedium,
                        color = MaterialTheme.colorScheme.primary,
                        fontWeight = FontWeight.ExtraBold
                    )
                    Text(
                        text = "Welcome, ${profile?.displayName?.ifBlank { "Aspirant" } ?: "Aspirant"}",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Surface(
                        shape = RoundedCornerShape(999.dp),
                        color = MaterialTheme.colorScheme.primaryContainer,
                        modifier = Modifier
                            .clip(RoundedCornerShape(999.dp))
                            .clickable {
                                val next = when (langMode) {
                                    LanguageMode.BILINGUAL -> LanguageMode.ENGLISH
                                    LanguageMode.ENGLISH -> LanguageMode.HINDI
                                    LanguageMode.HINDI -> LanguageMode.BILINGUAL
                                }
                                viewModel.setLanguageMode(next)
                            }
                            .testTag("toggle_language_button")
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 7.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                Icons.Filled.Translate,
                                contentDescription = "Switch Language",
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(Modifier.width(4.dp))
                            Text(
                                text = langMode.label,
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.onPrimaryContainer
                            )
                        }
                    }
                    IconButton(
                        onClick = {
                            val next = if (themeMode == ThemeMode.DARK) ThemeMode.LIGHT else ThemeMode.DARK
                            viewModel.setThemeMode(next)
                        },
                        modifier = Modifier.testTag("toggle_theme_button")
                    ) {
                        Icon(
                            imageVector = if (themeMode == ThemeMode.DARK) Icons.Filled.LightMode else Icons.Filled.DarkMode,
                            contentDescription = "Toggle Dark or Light Mode",
                            tint = MaterialTheme.colorScheme.primary
                        )
                    }
                    IconButton(
                        onClick = onSignOut,
                        modifier = Modifier.testTag("sign_out_button")
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Logout,
                            contentDescription = "Sign Out",
                            tint = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        }

        // Hero Banner Card
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(22.dp),
                elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(176.dp)
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.img_hero_medical_lab_1796961379836),
                        contentDescription = "Medical Laboratory Banner",
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.fillMaxSize()
                    )
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(
                                Brush.horizontalGradient(
                                    colors = listOf(
                                        MedicalBluePrimary.copy(alpha = 0.94f),
                                        MedicalBluePrimary.copy(alpha = 0.78f),
                                        Color.Transparent
                                    )
                                )
                            )
                    )
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(18.dp),
                        verticalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column {
                            Surface(
                                color = Color.White.copy(alpha = 0.18f),
                                shape = RoundedCornerShape(999.dp)
                            ) {
                                Text(
                                    text = "Learn Smart | Practice Hard | Crack Your Exam",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = Color.White,
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                                )
                            }
                            Spacer(Modifier.height(8.dp))
                            Text(
                                text = if (langMode == LanguageMode.HINDI) "मेडिकल लैब टेक्नीशियन परीक्षा तैयारी" else "MLT Government Exam Prep",
                                style = MaterialTheme.typography.titleLarge,
                                color = Color.White,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = "${questions.size}+ Curated MCQs • 17 Subjects • Gemini AI",
                                style = MaterialTheme.typography.bodySmall,
                                color = Color.White.copy(alpha = 0.9f)
                            )
                        }

                        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                            HeroMetricPill(
                                icon = Icons.Filled.LocalFireDepartment,
                                label = "${profile?.streakDays ?: 1}d Streak"
                            )
                            HeroMetricPill(
                                icon = Icons.AutoMirrored.Filled.MenuBook,
                                label = "$syllabusPct% Syllabus"
                            )
                            HeroMetricPill(
                                icon = Icons.Filled.Quiz,
                                label = "${attempts.size} Tests"
                            )
                        }
                    }
                }
            }
        }

        // Target Exam Selector Strip
        item {
            Column {
                Text(
                    text = if (langMode == LanguageMode.HINDI) "लक्ष्य परीक्षा चुनें (Target Exam)" else "Target Exam",
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(Modifier.height(6.dp))
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(INDIAN_MLT_EXAMS) { exam ->
                        val selected = (profile?.targetExam ?: "MP_GROUP_5") == exam.code
                        FilterChip(
                            selected = selected,
                            onClick = { viewModel.updateStudySettings(targetExam = exam.code) },
                            label = {
                                Text(
                                    text = if (langMode == LanguageMode.HINDI) exam.nameHi else exam.nameEn,
                                    style = MaterialTheme.typography.labelMedium
                                )
                            }
                        )
                    }
                }
            }
        }

        // Daily Progress Summary Card
        item {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { onNavigate("progress") },
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = if (langMode == LanguageMode.HINDI) "पाठ्यक्रम प्रगति (Syllabus Progress)" else "Syllabus Completion",
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.SemiBold
                        )
                        Text(
                            text = "$completedCount / $totalChapters Chapters ($syllabusPct%)",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                    Spacer(Modifier.height(8.dp))
                    LinearProgressIndicator(
                        progress = { syllabusPct / 100f },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(8.dp)
                            .clip(RoundedCornerShape(999.dp)),
                        color = MaterialTheme.colorScheme.secondary,
                        trackColor = MaterialTheme.colorScheme.surfaceVariant
                    )
                    Spacer(Modifier.height(6.dp))
                    Text(
                        text = "Daily Goal: ${profile?.dailyMcqGoal ?: 50} MCQs • ${profile?.dailyStudyMinutes ?: 90} min • Tap for Analytics & Timetable",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }

        // Quick Module Bento Grid (2-column pairs)
        item {
            Text(
                text = if (langMode == LanguageMode.HINDI) "अध्ययन मॉड्यूल (Study Modules)" else "All Study Modules",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
        }

        items(tiles.chunked(2)) { pair ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                pair.forEach { tile ->
                    ModuleBentoCard(
                        tile = tile,
                        langMode = langMode,
                        onClick = { onNavigate(tile.route) },
                        modifier = Modifier.weight(1f)
                    )
                }
                if (pair.size == 1) {
                    Spacer(Modifier.weight(1f))
                }
            }
        }

        item { Spacer(Modifier.height(12.dp)) }
    }
}

@Composable
private fun HeroMetricPill(icon: ImageVector, label: String) {
    Surface(
        color = Color.White.copy(alpha = 0.2f),
        shape = RoundedCornerShape(999.dp)
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(icon, contentDescription = null, tint = Color.White, modifier = Modifier.size(14.dp))
            Spacer(Modifier.width(4.dp))
            Text(label, color = Color.White, style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.SemiBold)
        }
    }
}

@Composable
private fun ModuleBentoCard(
    tile: QuickModuleTile,
    langMode: LanguageMode,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .clip(RoundedCornerShape(18.dp))
            .clickable(onClick = onClick)
            .testTag(tile.testTag),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(tile.accent.copy(alpha = 0.14f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = tile.icon,
                    contentDescription = tile.titleEn,
                    tint = tile.accent,
                    modifier = Modifier.size(22.dp)
                )
            }
            Spacer(Modifier.height(10.dp))
            Text(
                text = if (langMode == LanguageMode.HINDI) tile.titleHi else tile.titleEn,
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.Bold,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            if (langMode == LanguageMode.BILINGUAL) {
                Text(
                    text = tile.titleHi,
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.secondary,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
            Spacer(Modifier.height(3.dp))
            Text(
                text = tile.subtitle,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}
