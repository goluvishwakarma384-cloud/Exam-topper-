package com.example.core

import android.content.Context
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.longPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.BuildConfig
import com.example.data.model.LanguageMode
import com.example.data.model.ThemeMode
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import java.security.MessageDigest
import java.security.SecureRandom

private val Context.dataStore by preferencesDataStore(name = "examprep_prefs")

const val FREE_DAILY_AI_DOUBT_LIMIT = 3
const val PRO_DAILY_AI_DOUBT_LIMIT = 25
const val AI_DOUBT_RESET_WINDOW_MS = 24L * 60L * 60L * 1000L

data class AiDoubtQuotaStatus(
    val usedToday: Int,
    val dailyLimit: Int,
    val isPro: Boolean,
    val windowStartMs: Long,
    val nowMs: Long = System.currentTimeMillis()
) {
    val remaining: Int get() = (dailyLimit - usedToday).coerceAtLeast(0)
    val isLimitReached: Boolean get() = remaining <= 0
    val planLabel: String get() = if (isPro) "Pro" else "Free"

    fun resetTimeLabel(referenceNowMs: Long = nowMs): String {
        if (windowStartMs <= 0L) return "24h"
        val remainingMs = (windowStartMs + AI_DOUBT_RESET_WINDOW_MS - referenceNowMs).coerceAtLeast(0L)
        val hours = remainingMs / (60L * 60L * 1000L)
        val minutes = (remainingMs % (60L * 60L * 1000L)) / (60L * 1000L)
        return "${hours}h ${minutes}m"
    }
}

class AppPreferences(private val context: Context) {
    private val languageKey = stringPreferencesKey("language_mode")
    private val themeKey = stringPreferencesKey("theme_mode")
    private val adminPassHashKey = stringPreferencesKey("admin_gen_pass_hash")
    private val adminPassSaltKey = stringPreferencesKey("admin_gen_pass_salt")

    private fun doubtCountKey(userId: String) = intPreferencesKey("ai_doubt_count_${userId.take(48)}")
    private fun doubtWindowKey(userId: String) = longPreferencesKey("ai_doubt_window_${userId.take(48)}")
    private fun proPlanKey(userId: String) = booleanPreferencesKey("user_pro_plan_${userId.take(48)}")

    val languageModeFlow: Flow<LanguageMode> = context.dataStore.data.map { prefs ->
        val raw = prefs[languageKey] ?: LanguageMode.BILINGUAL.name
        LanguageMode.entries.firstOrNull { it.name == raw } ?: LanguageMode.BILINGUAL
    }

    val themeModeFlow: Flow<ThemeMode> = context.dataStore.data.map { prefs ->
        val raw = prefs[themeKey] ?: ThemeMode.LIGHT.name
        ThemeMode.entries.firstOrNull { it.name == raw } ?: ThemeMode.LIGHT
    }

    suspend fun setLanguageMode(mode: LanguageMode) {
        context.dataStore.edit { prefs ->
            prefs[languageKey] = mode.name
        }
    }

    suspend fun setThemeMode(mode: ThemeMode) {
        context.dataStore.edit { prefs ->
            prefs[themeKey] = mode.name
        }
    }

    /**
     * Observes the per-user daily AI doubt quota with automatic 24-hour window reset.
     * Free users: 3 doubts/day | Pro/Paid users: 25 doubts/day.
     */
    fun aiDoubtQuotaFlow(
        userId: String,
        clockMs: () -> Long = { System.currentTimeMillis() }
    ): Flow<AiDoubtQuotaStatus> = context.dataStore.data.map { prefs ->
        val now = clockMs()
        val isPro = prefs[proPlanKey(userId)] ?: false
        val limit = if (isPro) PRO_DAILY_AI_DOUBT_LIMIT else FREE_DAILY_AI_DOUBT_LIMIT
        val windowStart = prefs[doubtWindowKey(userId)] ?: 0L
        val rawCount = prefs[doubtCountKey(userId)] ?: 0
        val expired = windowStart == 0L || (now - windowStart) >= AI_DOUBT_RESET_WINDOW_MS
        AiDoubtQuotaStatus(
            usedToday = if (expired) 0 else rawCount.coerceAtLeast(0),
            dailyLimit = limit,
            isPro = isPro,
            windowStartMs = if (expired) 0L else windowStart,
            nowMs = now
        )
    }

    /**
     * Checks and atomically records 1 live AI doubt usage if within the 24-hour quota.
     * Returns updated [AiDoubtQuotaStatus] and whether usage was permitted.
     */
    suspend fun tryConsumeAiDoubt(
        userId: String,
        clockMs: () -> Long = { System.currentTimeMillis() }
    ): Pair<Boolean, AiDoubtQuotaStatus> {
        var allowed = false
        var latestStatus = AiDoubtQuotaStatus(0, FREE_DAILY_AI_DOUBT_LIMIT, false, 0L)
        context.dataStore.edit { prefs ->
            val now = clockMs()
            val isPro = prefs[proPlanKey(userId)] ?: false
            val limit = if (isPro) PRO_DAILY_AI_DOUBT_LIMIT else FREE_DAILY_AI_DOUBT_LIMIT
            val existingStart = prefs[doubtWindowKey(userId)] ?: 0L
            val existingCount = prefs[doubtCountKey(userId)] ?: 0
            val expired = existingStart == 0L || (now - existingStart) >= AI_DOUBT_RESET_WINDOW_MS

            val currentCount = if (expired) 0 else existingCount.coerceAtLeast(0)
            val activeStart = if (expired) now else existingStart

            if (currentCount < limit) {
                val updatedCount = currentCount + 1
                prefs[doubtCountKey(userId)] = updatedCount
                prefs[doubtWindowKey(userId)] = activeStart
                allowed = true
                latestStatus = AiDoubtQuotaStatus(
                    usedToday = updatedCount,
                    dailyLimit = limit,
                    isPro = isPro,
                    windowStartMs = activeStart,
                    nowMs = now
                )
            } else {
                allowed = false
                latestStatus = AiDoubtQuotaStatus(
                    usedToday = currentCount,
                    dailyLimit = limit,
                    isPro = isPro,
                    windowStartMs = activeStart,
                    nowMs = now
                )
            }
        }
        return allowed to latestStatus
    }

    suspend fun refundOneAiDoubt(userId: String) {
        context.dataStore.edit { prefs ->
            val current = prefs[doubtCountKey(userId)] ?: 0
            if (current > 0) {
                prefs[doubtCountKey(userId)] = current - 1
            }
        }
    }

    suspend fun setUserProPlan(userId: String, isPro: Boolean) {
        context.dataStore.edit { prefs ->
            prefs[proPlanKey(userId)] = isPro
        }
    }

    // --- Admin Question Generator Passcode (Secrets override OR first-run salted SHA-256 claim) ---

    private fun configuredEnvPasscode(): String {
        val raw = BuildConfig.ADMIN_GENERATOR_PASSCODE.trim()
        return if (raw.isNotBlank() && !raw.contains("DEFAULT_VALUE", ignoreCase = true)) raw else ""
    }

    suspend fun hasConfiguredAdminPasscode(): Boolean {
        if (configuredEnvPasscode().isNotEmpty()) return true
        val prefs = context.dataStore.data.first()
        return !prefs[adminPassHashKey].isNullOrBlank()
    }

    suspend fun claimAdminPasscode(newPasscode: String): Boolean {
        val trimmed = newPasscode.trim()
        if (trimmed.length < 4) return false
        val saltBytes = ByteArray(16).also { SecureRandom().nextBytes(it) }
        val saltHex = saltBytes.joinToString("") { "%02x".format(it) }
        val hashHex = sha256Hex("$saltHex:$trimmed")
        context.dataStore.edit { prefs ->
            prefs[adminPassSaltKey] = saltHex
            prefs[adminPassHashKey] = hashHex
        }
        return true
    }

    suspend fun verifyAdminPasscode(candidate: String): Boolean {
        val trimmed = candidate.trim()
        if (trimmed.isEmpty()) return false
        val envSecret = configuredEnvPasscode()
        if (envSecret.isNotEmpty()) {
            return constantTimeEquals(trimmed, envSecret)
        }
        val prefs = context.dataStore.data.first()
        val storedSalt = prefs[adminPassSaltKey].orEmpty()
        val storedHash = prefs[adminPassHashKey].orEmpty()
        if (storedSalt.isBlank() || storedHash.isBlank()) return false
        val candidateHash = sha256Hex("$storedSalt:$trimmed")
        return constantTimeEquals(candidateHash, storedHash)
    }

    private fun sha256Hex(input: String): String {
        val digest = MessageDigest.getInstance("SHA-256").digest(input.toByteArray(Charsets.UTF_8))
        return digest.joinToString("") { "%02x".format(it) }
    }

    private fun constantTimeEquals(a: String, b: String): Boolean {
        val aBytes = a.toByteArray(Charsets.UTF_8)
        val bBytes = b.toByteArray(Charsets.UTF_8)
        return MessageDigest.isEqual(aBytes, bBytes)
    }
}
