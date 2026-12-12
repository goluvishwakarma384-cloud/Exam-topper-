package com.example.ui.screens

import android.Manifest
import android.content.pm.PackageManager
import android.os.Build
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.AdminPanelSettings
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.EditNote
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.Logout
import androidx.compose.material.icons.filled.NotificationsActive
import androidx.compose.material.icons.filled.WarningAmber
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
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
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import com.example.data.model.INDIAN_MLT_EXAMS
import com.example.data.model.LanguageMode
import com.example.data.model.SubjectInfo
import com.example.data.model.SyllabusChapter
import com.example.data.model.TestAttempt
import com.example.data.model.ThemeMode
import com.example.data.model.TimetableSlot
import com.example.data.model.UserProfile
import com.example.data.model.WrongAnswerEntry
import com.example.ui.theme.StatusError
import com.example.ui.theme.StatusErrorContainer
import com.example.ui.theme.StatusSuccess
import com.example.ui.theme.StatusWarning
import com.example.ui.theme.StatusWarningContainer
import kotlin.math.roundToInt

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProgressAndTimetableScreen(
    userProfile: UserProfile?,
    isAdmin: Boolean,
    subjects: List<SubjectInfo>,
    chapters: List<SyllabusChapter>,
    testAttempts: List<TestAttempt>,
    wrongAnswers: List<WrongAnswerEntry>,
    timetableSlots: List<TimetableSlot>,
    languageMode: LanguageMode,
    themeMode: ThemeMode,
    onLanguageChange: (LanguageMode) -> Unit,
    onThemeChange: (ThemeMode) -> Unit,
    onUpdateStudySettings: (String?, Int?, Int?, Boolean?, String?) -> Unit,
    onAddTimetableSlot: (String, String, String, String) -> Unit,
    onToggleTimetableSlot: (String, Boolean) -> Unit,
    onDeleteTimetableSlot: (String) -> Unit,
    onPracticeWeakSubject: (String) -> Unit,
    onOpenWrongNotebook: () -> Unit,
    onOpenBookmarks: () -> Unit,
    onOpenAdminPanel: () -> Unit,
    onSignOut: () -> Unit
) {
    val context = LocalContext.current
    val completedIds = userProfile?.completedChapterIds.orEmpty().toSet()
    val totalChapters = chapters.size.coerceAtLeast(1)
    val syllabusPct = ((completedIds.size.toFloat() / totalChapters.toFloat()) * 100f).roundToInt()

    var showAddSlotDialog by remember { mutableStateOf(false) }
    var showTargetDialog by remember { mutableStateOf(false) }
    var notificationStatusNote by remember { mutableStateOf<String?>(null) }

    val notificationPermissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { granted ->
        if (granted) {
            onUpdateStudySettings(null, null, null, true, userProfile?.reminderTime ?: "08:00")
            notificationStatusNote = "Daily revision reminder enabled."
        } else {
            onUpdateStudySettings(null, null, null, false, null)
            notificationStatusNote = "Notification permission denied; reminder kept off."
        }
    }

    val subjectAccuracyMap = remember(testAttempts) {
        val accSum = mutableMapOf<String, Double>()
        val accCount = mutableMapOf<String, Int>()
        testAttempts.forEach { attempt ->
            attempt.subjectAccuracy.forEach { (subjId, pct) ->
                accSum[subjId] = (accSum[subjId] ?: 0.0) + pct
                accCount[subjId] = (accCount[subjId] ?: 0) + 1
            }
        }
        accSum.mapValues { (k, total) ->
            ((total / (accCount[k] ?: 1)) * 10.0).roundToInt() / 10.0
        }
    }

    val weakSubjects = remember(subjectAccuracyMap, wrongAnswers, subjects) {
        val wrongBySubj = wrongAnswers.filter { !it.mastered }.groupingBy { it.subjectId }.eachCount()
        subjects.mapNotNull { subj ->
            val acc = subjectAccuracyMap[subj.id]
            val wrongs = wrongBySubj[subj.id] ?: 0
            if ((acc != null && acc < 70.0) || wrongs > 0) {
                Triple(subj, acc, wrongs)
            } else null
        }.sortedWith(compareBy<Triple<SubjectInfo, Double?, Int>> { it.second ?: 100.0 }.thenByDescending { it.third })
    }

    val totalAnswered = userProfile?.totalMcqsAnswered ?: 0L
    val totalCorrect = userProfile?.totalMcqsCorrect ?: 0L
    val overallAccuracy = if (totalAnswered > 0L) ((totalCorrect.toDouble() / totalAnswered) * 100.0).roundToInt() else 0

    Scaffold(
        contentWindowInsets = WindowInsets(0, 0, 0, 0),
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text("Progress & Timetable", fontWeight = FontWeight.Bold)
                        Text(
                            userProfile?.displayName?.ifBlank { "MLT Aspirant" } ?: "MLT Aspirant",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                },
                actions = {
                    if (isAdmin) {
                        IconButton(
                            onClick = onOpenAdminPanel,
                            modifier = Modifier.testTag("progress_admin_btn")
                        ) {
                            Icon(
                                Icons.Filled.AdminPanelSettings,
                                contentDescription = "Open Admin Panel",
                                tint = MaterialTheme.colorScheme.primary
                            )
                        }
                    }
                    IconButton(
                        onClick = onSignOut,
                        modifier = Modifier.testTag("progress_signout_btn")
                    ) {
                        Icon(Icons.Filled.Logout, contentDescription = "Sign Out")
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
            // Streak & Overview Stats
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    StatTile(
                        title = "Study Streak",
                        value = "${userProfile?.streakDays ?: 1} Days",
                        subtitle = "Keep going!",
                        modifier = Modifier.weight(1f),
                        highlight = true
                    )
                    StatTile(
                        title = "Syllabus Done",
                        value = "$syllabusPct%",
                        subtitle = "${completedIds.size}/$totalChapters ch",
                        modifier = Modifier.weight(1f)
                    )
                    StatTile(
                        title = "Accuracy",
                        value = "$overallAccuracy%",
                        subtitle = "$totalAnswered MCQs",
                        modifier = Modifier.weight(1f)
                    )
                }
            }

            // Quick Links: Wrong Answer Notebook, Bookmarks, Admin Panel
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    OutlinedButton(
                        onClick = onOpenWrongNotebook,
                        modifier = Modifier
                            .weight(1f)
                            .testTag("progress_wrong_notebook_btn")
                    ) {
                        Icon(Icons.Filled.EditNote, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.width(6.dp))
                        Text("Mistakes (${wrongAnswers.count { !it.mastered }})")
                    }
                    OutlinedButton(
                        onClick = onOpenBookmarks,
                        modifier = Modifier
                            .weight(1f)
                            .testTag("progress_bookmarks_btn")
                    ) {
                        Icon(Icons.Filled.Bookmark, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.width(6.dp))
                        Text("Bookmarks")
                    }
                }
            }

            if (isAdmin) {
                item {
                    Button(
                        onClick = onOpenAdminPanel,
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("progress_open_admin_banner")
                    ) {
                        Icon(Icons.Filled.AdminPanelSettings, contentDescription = null)
                        Spacer(Modifier.width(8.dp))
                        Text("Open Admin Content & User Panel")
                    }
                }
            }

            // Daily Targets & Revision Reminder
            item {
                Card(
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                "Daily Study Targets",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold
                            )
                            TextButton(
                                onClick = { showTargetDialog = true },
                                modifier = Modifier.testTag("edit_targets_btn")
                            ) {
                                Text("Edit")
                            }
                        }
                        Text(
                            "Target Exam: ${INDIAN_MLT_EXAMS.firstOrNull { it.code == userProfile?.targetExam }?.nameEn ?: "MP Group 5 Lab Technician"}",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.primary,
                            fontWeight = FontWeight.SemiBold
                        )
                        Spacer(Modifier.height(4.dp))
                        Text(
                            "Daily Goal: ${userProfile?.dailyMcqGoal ?: 50} MCQs  •  ${userProfile?.dailyStudyMinutes ?: 90} mins/day",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Spacer(Modifier.height(10.dp))
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(
                                    Icons.Filled.NotificationsActive,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.primary
                                )
                                Spacer(Modifier.width(8.dp))
                                Column {
                                    Text("Daily Revision Reminder", style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.SemiBold)
                                    Text(
                                        "Scheduled at ${userProfile?.reminderTime ?: "08:00"}",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }
                            Switch(
                                checked = userProfile?.reminderEnabled ?: true,
                                onCheckedChange = { enable ->
                                    if (enable && Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                                        val hasPerm = ContextCompat.checkSelfPermission(
                                            context,
                                            Manifest.permission.POST_NOTIFICATIONS
                                        ) == PackageManager.PERMISSION_GRANTED
                                        if (hasPerm) {
                                            onUpdateStudySettings(null, null, null, true, null)
                                        } else {
                                            notificationPermissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
                                        }
                                    } else {
                                        onUpdateStudySettings(null, null, null, enable, null)
                                    }
                                },
                                modifier = Modifier.testTag("reminder_switch")
                            )
                        }
                        if (notificationStatusNote != null) {
                            Spacer(Modifier.height(6.dp))
                            Text(
                                notificationStatusNote.orEmpty(),
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.primary
                            )
                        }
                    }
                }
            }

            // Weak Topic Identification
            item {
                Card(
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                Icons.Filled.WarningAmber,
                                contentDescription = null,
                                tint = StatusWarning
                            )
                            Spacer(Modifier.width(8.dp))
                            Text(
                                "Weak Topic Identification",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold
                            )
                        }
                        Spacer(Modifier.height(8.dp))
                        if (weakSubjects.isEmpty()) {
                            Text(
                                "Complete a practice or mock test to automatically detect weak subjects and high-error topics.",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        } else {
                            weakSubjects.take(5).forEach { (subj, acc, wrongs) ->
                                Surface(
                                    color = if ((acc ?: 100.0) < 55.0) StatusErrorContainer else StatusWarningContainer,
                                    shape = RoundedCornerShape(12.dp),
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(vertical = 4.dp)
                                ) {
                                    Row(
                                        modifier = Modifier.padding(10.dp),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Column(modifier = Modifier.weight(1f)) {
                                            Text(
                                                subj.nameEn,
                                                style = MaterialTheme.typography.titleSmall,
                                                fontWeight = FontWeight.Bold
                                            )
                                            val accText = if (acc != null) "Avg Accuracy: $acc%" else "Needs revision"
                                            Text(
                                                "$accText • $wrongs unmastered mistakes",
                                                style = MaterialTheme.typography.labelSmall,
                                                color = if ((acc ?: 100.0) < 55.0) StatusError else StatusWarning
                                            )
                                        }
                                        TextButton(
                                            onClick = { onPracticeWeakSubject(subj.id) },
                                            modifier = Modifier.testTag("practice_weak_${subj.id}")
                                        ) {
                                            Text("Practice")
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }

            // Subject-Wise Accuracy
            if (subjectAccuracyMap.isNotEmpty()) {
                item {
                    Card(
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
                    ) {
                        Column(modifier = Modifier.padding(14.dp)) {
                            Text(
                                "Subject-Wise Accuracy",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold
                            )
                            Spacer(Modifier.height(10.dp))
                            subjectAccuracyMap.entries.sortedBy { it.value }.forEach { (subjId, acc) ->
                                val name = subjects.firstOrNull { it.id == subjId }?.nameEn ?: subjId
                                Column(modifier = Modifier.padding(vertical = 4.dp)) {
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween
                                    ) {
                                        Text(name, style = MaterialTheme.typography.bodySmall, fontWeight = FontWeight.SemiBold)
                                        Text(
                                            "$acc%",
                                            style = MaterialTheme.typography.labelMedium,
                                            color = if (acc >= 70.0) StatusSuccess else StatusWarning,
                                            fontWeight = FontWeight.Bold
                                        )
                                    }
                                    Spacer(Modifier.height(4.dp))
                                    LinearProgressIndicator(
                                        progress = { (acc / 100.0).toFloat().coerceIn(0f, 1f) },
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .height(7.dp)
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // Personal Study Timetable
            item {
                Card(
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(
                                    Icons.Filled.CalendarMonth,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.primary
                                )
                                Spacer(Modifier.width(8.dp))
                                Text(
                                    "Personal Study Timetable",
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                            TextButton(
                                onClick = { showAddSlotDialog = true },
                                modifier = Modifier.testTag("add_timetable_btn")
                            ) {
                                Icon(Icons.Filled.Add, contentDescription = null, modifier = Modifier.size(18.dp))
                                Spacer(Modifier.width(4.dp))
                                Text("Add")
                            }
                        }
                        Spacer(Modifier.height(6.dp))
                        if (timetableSlots.isEmpty()) {
                            Text(
                                "No study slots scheduled yet. Add your daily MLT revision blocks to stay consistent.",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        } else {
                            timetableSlots.forEach { slot ->
                                val subjName = subjects.firstOrNull { it.id == slot.subjectId }?.nameEn ?: slot.subjectId
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(vertical = 4.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Checkbox(
                                        checked = slot.completed,
                                        onCheckedChange = { onToggleTimetableSlot(slot.id, it) },
                                        modifier = Modifier.testTag("timetable_check_${slot.id}")
                                    )
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(
                                            text = slot.topicTitle,
                                            style = MaterialTheme.typography.bodyMedium,
                                            fontWeight = FontWeight.SemiBold,
                                            textDecoration = if (slot.completed) TextDecoration.LineThrough else TextDecoration.None
                                        )
                                        Text(
                                            text = "${slot.dayOfWeek} • ${slot.timeSlot} • $subjName",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }
                                    IconButton(
                                        onClick = { onDeleteTimetableSlot(slot.id) },
                                        modifier = Modifier.testTag("timetable_delete_${slot.id}")
                                    ) {
                                        Icon(
                                            Icons.Filled.Delete,
                                            contentDescription = "Delete slot",
                                            tint = MaterialTheme.colorScheme.error
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }

            // App Language & Theme Preferences
            item {
                Card(
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Text(
                            "Interface Language & Theme",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(Modifier.height(8.dp))
                        Text("Language Mode", style = MaterialTheme.typography.labelLarge)
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            LanguageMode.entries.forEach { mode ->
                                FilterChip(
                                    selected = languageMode == mode,
                                    onClick = { onLanguageChange(mode) },
                                    label = { Text(mode.label) },
                                    modifier = Modifier.testTag("pref_lang_${mode.name.lowercase()}")
                                )
                            }
                        }
                        Spacer(Modifier.height(8.dp))
                        Text("Appearance", style = MaterialTheme.typography.labelLarge)
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            ThemeMode.entries.forEach { mode ->
                                FilterChip(
                                    selected = themeMode == mode,
                                    onClick = { onThemeChange(mode) },
                                    label = { Text(mode.label) },
                                    modifier = Modifier.testTag("pref_theme_${mode.name.lowercase()}")
                                )
                            }
                        }
                    }
                }
            }
        }
    }

    if (showAddSlotDialog) {
        AddTimetableSlotDialog(
            subjects = subjects,
            onDismiss = { showAddSlotDialog = false },
            onSave = { day, time, subj, topic ->
                onAddTimetableSlot(day, time, subj, topic)
                showAddSlotDialog = false
            }
        )
    }

    if (showTargetDialog) {
        EditStudyTargetsDialog(
            currentExam = userProfile?.targetExam ?: "MP_GROUP_5",
            currentMcqs = (userProfile?.dailyMcqGoal ?: 50L).toInt(),
            currentMinutes = (userProfile?.dailyStudyMinutes ?: 90L).toInt(),
            currentReminderTime = userProfile?.reminderTime ?: "08:00",
            onDismiss = { showTargetDialog = false },
            onSave = { exam, mcqs, mins, time ->
                onUpdateStudySettings(exam, mcqs, mins, null, time)
                showTargetDialog = false
            }
        )
    }
}

@Composable
private fun StatTile(
    title: String,
    value: String,
    subtitle: String,
    modifier: Modifier = Modifier,
    highlight: Boolean = false
) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (highlight) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.surface
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                if (highlight) {
                    Icon(
                        Icons.Filled.LocalFireDepartment,
                        contentDescription = null,
                        tint = StatusWarning,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(Modifier.width(4.dp))
                }
                Text(title, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
            Spacer(Modifier.height(4.dp))
            Text(value, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            Text(subtitle, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary)
        }
    }
}

@Composable
private fun AddTimetableSlotDialog(
    subjects: List<SubjectInfo>,
    onDismiss: () -> Unit,
    onSave: (String, String, String, String) -> Unit
) {
    val days = listOf("Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday", "Sunday")
    var selectedDay by remember { mutableStateOf(days.first()) }
    var timeSlot by remember { mutableStateOf("07:00 - 08:30 AM") }
    var selectedSubject by remember { mutableStateOf(subjects.firstOrNull()?.id ?: "hematology") }
    var topicTitle by remember { mutableStateOf("") }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Add Study Timetable Slot") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    items(days) { day ->
                        FilterChip(
                            selected = selectedDay == day,
                            onClick = { selectedDay = day },
                            label = { Text(day.take(3)) }
                        )
                    }
                }
                OutlinedTextField(
                    value = timeSlot,
                    onValueChange = { timeSlot = it },
                    label = { Text("Time Slot") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
                LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    items(subjects, key = { it.id }) { s ->
                        FilterChip(
                            selected = selectedSubject == s.id,
                            onClick = { selectedSubject = s.id },
                            label = { Text(s.nameEn) }
                        )
                    }
                }
                OutlinedTextField(
                    value = topicTitle,
                    onValueChange = { topicTitle = it },
                    label = { Text("Topic / Revision Goal") },
                    placeholder = { Text("e.g. RBC Maturation & 50 MCQs") },
                    singleLine = true,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("timetable_topic_input")
                )
            }
        },
        confirmButton = {
            Button(
                onClick = { onSave(selectedDay, timeSlot, selectedSubject, topicTitle) },
                enabled = topicTitle.isNotBlank(),
                modifier = Modifier.testTag("timetable_save_btn")
            ) {
                Text("Save")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("Cancel") }
        }
    )
}

@Composable
private fun EditStudyTargetsDialog(
    currentExam: String,
    currentMcqs: Int,
    currentMinutes: Int,
    currentReminderTime: String,
    onDismiss: () -> Unit,
    onSave: (String, Int, Int, String) -> Unit
) {
    var selectedExam by remember { mutableStateOf(currentExam) }
    var mcqGoal by remember { mutableIntStateOf(currentMcqs) }
    var minutesGoal by remember { mutableIntStateOf(currentMinutes) }
    var reminderTime by remember { mutableStateOf(currentReminderTime) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Edit Daily Study Targets") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Text("Target Examination", style = MaterialTheme.typography.labelLarge)
                LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    items(INDIAN_MLT_EXAMS, key = { it.code }) { exam ->
                        FilterChip(
                            selected = selectedExam == exam.code,
                            onClick = { selectedExam = exam.code },
                            label = { Text(exam.nameEn.substringBefore(" Lab")) }
                        )
                    }
                }
                Text("Daily MCQ Target", style = MaterialTheme.typography.labelLarge)
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    listOf(20, 50, 100, 200).forEach { n ->
                        FilterChip(
                            selected = mcqGoal == n,
                            onClick = { mcqGoal = n },
                            label = { Text("$n") }
                        )
                    }
                }
                Text("Daily Study Time (minutes)", style = MaterialTheme.typography.labelLarge)
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    listOf(45, 90, 120, 180).forEach { m ->
                        FilterChip(
                            selected = minutesGoal == m,
                            onClick = { minutesGoal = m },
                            label = { Text("${m}m") }
                        )
                    }
                }
                OutlinedTextField(
                    value = reminderTime,
                    onValueChange = { reminderTime = it },
                    label = { Text("Reminder Time (HH:MM)") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        },
        confirmButton = {
            Button(
                onClick = { onSave(selectedExam, mcqGoal, minutesGoal, reminderTime) },
                modifier = Modifier.testTag("save_targets_btn")
            ) {
                Text("Save Targets")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("Cancel") }
        }
    )
}
