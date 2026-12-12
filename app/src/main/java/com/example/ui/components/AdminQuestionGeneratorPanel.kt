package com.example.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.CloudDone
import androidx.compose.material.icons.filled.CloudOff
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.LockOpen
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.data.model.DifficultyLevel
import com.example.data.model.SubjectInfo
import com.example.data.repository.SupabaseMcqRepository
import com.example.ui.theme.StatusError
import com.example.ui.theme.StatusSuccess
import com.example.viewmodel.AdminBulkGenState
import com.example.viewmodel.AiTutorViewModel
import kotlinx.coroutines.launch

private val CORE_BULK_SUBJECTS = listOf(
    "hematology" to "Hematology",
    "medical_microbiology" to "Microbiology",
    "clinical_biochemistry" to "Clinical Biochemistry",
    "histopathology_cytology" to "Histopathology",
    "blood_banking" to "Blood Banking",
    "general" to "General"
)

@Composable
fun AdminQuestionGeneratorDialog(
    aiViewModel: AiTutorViewModel,
    subjects: List<SubjectInfo>,
    onDismiss: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Filled.AutoAwesome, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                Spacer(Modifier.width(8.dp))
                Text("Admin Question Generator", fontWeight = FontWeight.Bold)
            }
        },
        text = {
            Column(modifier = Modifier.verticalScroll(rememberScrollState())) {
                AdminQuestionGeneratorContent(
                    aiViewModel = aiViewModel,
                    subjects = subjects,
                    requirePasscode = true
                )
            }
        },
        confirmButton = {
            TextButton(onClick = onDismiss) {
                Text("Close")
            }
        }
    )
}

@Composable
fun AdminQuestionGeneratorCard(
    aiViewModel: AiTutorViewModel,
    subjects: List<SubjectInfo>,
    requirePasscode: Boolean = true
) {
    Card(
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.45f)),
        modifier = Modifier
            .fillMaxWidth()
            .testTag("admin_bulk_generator_card")
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Filled.AutoAwesome, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                Spacer(Modifier.width(8.dp))
                Text(
                    "Bulk AI Question Generator (20–30 MCQs)",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
            }
            Spacer(Modifier.height(6.dp))
            AdminQuestionGeneratorContent(
                aiViewModel = aiViewModel,
                subjects = subjects,
                requirePasscode = requirePasscode
            )
        }
    }
}

@Composable
private fun AdminQuestionGeneratorContent(
    aiViewModel: AiTutorViewModel,
    subjects: List<SubjectInfo>,
    requirePasscode: Boolean
) {
    val scope = rememberCoroutineScope()
    val bulkState by aiViewModel.adminBulkGenState.collectAsStateWithLifecycle()
    val cachedQuestions by aiViewModel.cachedQuestions.collectAsStateWithLifecycle()
    val quota by aiViewModel.doubtQuota.collectAsStateWithLifecycle()

    var hasPasscode by remember { mutableStateOf<Boolean?>(null) }
    var unlocked by remember { mutableStateOf(!requirePasscode) }
    var passcodeInput by remember { mutableStateOf("") }
    var authError by remember { mutableStateOf<String?>(null) }

    LaunchedEffect(Unit) {
        hasPasscode = aiViewModel.hasAdminPasscode()
    }

    val subjectOptions = remember(subjects) {
        val merged = LinkedHashMap<String, String>()
        CORE_BULK_SUBJECTS.forEach { (id, label) -> merged[id] = label }
        subjects.forEach { s ->
            if (!merged.containsKey(s.id)) {
                merged[s.id] = s.nameEn
            }
        }
        merged.entries.map { it.key to it.value }
    }

    var selectedSubjectId by remember { mutableStateOf(subjectOptions.first().first) }
    var topicInput by remember { mutableStateOf("") }
    var difficulty by remember { mutableStateOf(DifficultyLevel.EXAM_LEVEL) }
    var bulkCount by remember { mutableIntStateOf(25) }

    val subjectCounts = remember(cachedQuestions) {
        cachedQuestions.groupingBy { it.subjectId }.eachCount()
    }

    // Storage badge
    Surface(
        color = MaterialTheme.colorScheme.surface,
        shape = RoundedCornerShape(10.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier.padding(10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = if (aiViewModel.isSupabaseConnected) Icons.Filled.CloudDone else Icons.Filled.CloudOff,
                contentDescription = null,
                tint = if (aiViewModel.isSupabaseConnected) StatusSuccess else MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(18.dp)
            )
            Spacer(Modifier.width(8.dp))
            Text(
                text = if (aiViewModel.isSupabaseConnected) {
                    "Supabase `mcqs` Connected • ${cachedQuestions.size} cached MCQs"
                } else {
                    "Local Cache Fallback Active • ${cachedQuestions.size} cached MCQs (Add SUPABASE_URL & SUPABASE_ANON_KEY in Secrets)"
                },
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }

    Spacer(Modifier.height(10.dp))

    if (!unlocked) {
        val isFirstTimeClaim = hasPasscode == false
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Filled.Lock, contentDescription = null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(18.dp))
                Spacer(Modifier.width(6.dp))
                Text(
                    text = if (isFirstTimeClaim) {
                        "Set Admin Generator Passcode (min 4 chars)"
                    } else {
                        "Enter Admin Passcode to Unlock Bulk Generator"
                    },
                    style = MaterialTheme.typography.labelLarge,
                    fontWeight = FontWeight.SemiBold
                )
            }
            OutlinedTextField(
                value = passcodeInput,
                onValueChange = {
                    passcodeInput = it
                    authError = null
                },
                label = { Text(if (isFirstTimeClaim) "Create Passcode" else "Admin Passcode") },
                singleLine = true,
                visualTransformation = PasswordVisualTransformation(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("admin_gen_passcode_input")
            )
            if (authError != null) {
                Text(authError.orEmpty(), style = MaterialTheme.typography.bodySmall, color = StatusError)
            }
            Button(
                onClick = {
                    scope.launch {
                        if (isFirstTimeClaim) {
                            val ok = aiViewModel.claimAdminPasscode(passcodeInput)
                            if (ok) {
                                hasPasscode = true
                                unlocked = true
                                passcodeInput = ""
                            } else {
                                authError = "Passcode must be at least 4 characters."
                            }
                        } else {
                            val ok = aiViewModel.verifyAdminPasscode(passcodeInput)
                            if (ok) {
                                unlocked = true
                                passcodeInput = ""
                            } else {
                                authError = "Incorrect admin passcode."
                            }
                        }
                    }
                },
                enabled = passcodeInput.length >= 4,
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("admin_gen_unlock_btn")
            ) {
                Icon(Icons.Filled.LockOpen, contentDescription = null, modifier = Modifier.size(18.dp))
                Spacer(Modifier.width(6.dp))
                Text(if (isFirstTimeClaim) "Set Passcode & Unlock" else "Unlock Bulk Generator")
            }
        }
        return
    }

    // Unlocked Bulk Generator Controls
    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Text(
            "Pre-generate 20–30 MCQs per subject using gemini-3.5-flash-lite & save directly into the `mcqs` table so students load from DB with 0 Gemini calls.",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Text("1. Select Subject", style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.SemiBold)
        LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
            items(subjectOptions, key = { it.first }) { (id, label) ->
                val count = subjectCounts[id] ?: 0
                FilterChip(
                    selected = selectedSubjectId == id,
                    onClick = { selectedSubjectId = id },
                    label = { Text("$label ($count)") },
                    modifier = Modifier.testTag("bulk_subj_$id")
                )
            }
        }

        OutlinedTextField(
            value = topicInput,
            onValueChange = { topicInput = it },
            label = { Text("Optional Specific Topic (blank = full subject)") },
            singleLine = true,
            modifier = Modifier
                .fillMaxWidth()
                .testTag("bulk_topic_input")
        )

        Text("2. Difficulty", style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.SemiBold)
        LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
            items(DifficultyLevel.entries) { level ->
                FilterChip(
                    selected = difficulty == level,
                    onClick = { difficulty = level },
                    label = { Text(level.labelEn) }
                )
            }
        }

        Text("3. Bulk Batch Size", style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.SemiBold)
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            listOf(20, 25, 30).forEach { qty ->
                FilterChip(
                    selected = bulkCount == qty,
                    onClick = { bulkCount = qty },
                    label = { Text("$qty MCQs") },
                    modifier = Modifier.testTag("bulk_count_$qty")
                )
            }
        }

        Button(
            onClick = {
                aiViewModel.adminBulkGenerateMcqs(
                    subjectId = selectedSubjectId,
                    topicTitle = topicInput,
                    difficulty = difficulty,
                    targetCount = bulkCount
                )
            },
            enabled = bulkState !is AdminBulkGenState.Generating,
            modifier = Modifier
                .fillMaxWidth()
                .testTag("admin_bulk_generate_btn")
        ) {
            if (bulkState is AdminBulkGenState.Generating) {
                CircularProgressIndicator(modifier = Modifier.size(18.dp), strokeWidth = 2.dp)
                Spacer(Modifier.width(8.dp))
                Text("Generating & Saving...")
            } else {
                Icon(Icons.Filled.AutoAwesome, contentDescription = null, modifier = Modifier.size(18.dp))
                Spacer(Modifier.width(6.dp))
                val subjectName = SupabaseMcqRepository.toCanonicalSubjectName(selectedSubjectId)
                Text("Bulk Generate $bulkCount $subjectName MCQs")
            }
        }

        when (val st = bulkState) {
            is AdminBulkGenState.Generating -> {
                val progress = if (st.targetCount > 0) {
                    (st.generatedSoFar.toFloat() / st.targetCount.toFloat()).coerceIn(0f, 1f)
                } else 0f
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    LinearProgressIndicator(progress = { progress }, modifier = Modifier.fillMaxWidth())
                    Text(
                        "Generating ${st.subject}: ${st.generatedSoFar}/${st.targetCount} MCQs saved...",
                        style = MaterialTheme.typography.bodySmall
                    )
                }
            }

            is AdminBulkGenState.Success -> {
                Surface(
                    color = StatusSuccess.copy(alpha = 0.14f),
                    shape = RoundedCornerShape(10.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.padding(10.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(Icons.Filled.CheckCircle, contentDescription = null, tint = StatusSuccess, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.width(8.dp))
                        Text(
                            "Saved ${st.savedCount} ${st.subject} MCQs to ${st.storageLabel}.",
                            style = MaterialTheme.typography.bodySmall,
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                }
            }

            is AdminBulkGenState.Error -> {
                Text(st.message, style = MaterialTheme.typography.bodySmall, color = StatusError)
            }

            AdminBulkGenState.Idle -> Unit
        }

        // Pro vs Free Doubt Quota Toggle (Admin testing/management control)
        Surface(
            color = MaterialTheme.colorScheme.surface,
            shape = RoundedCornerShape(10.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(
                modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text("Account AI Doubt Tier: ${quota.planLabel}", style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold)
                    Text(
                        "Free = 3 doubts/day • Pro = 25 doubts/day (${quota.remaining}/${quota.dailyLimit} left)",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                Switch(
                    checked = quota.isPro,
                    onCheckedChange = { aiViewModel.setCurrentUserProPlan(it) },
                    modifier = Modifier.testTag("admin_pro_plan_switch")
                )
            }
        }
    }
}
