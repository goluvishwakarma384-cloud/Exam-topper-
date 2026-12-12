package com.example

import com.example.core.AI_DOUBT_RESET_WINDOW_MS
import com.example.core.AiDoubtQuotaStatus
import com.example.core.FREE_DAILY_AI_DOUBT_LIMIT
import com.example.core.PRO_DAILY_AI_DOUBT_LIMIT
import com.example.data.model.DifficultyLevel
import com.example.data.model.QuestionItem
import com.example.data.repository.AiTutorRepository
import com.example.data.repository.CachedMcqRecord
import com.example.data.repository.SupabaseMcqRepository
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TemporaryFolder
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import java.io.File

@RunWith(RobolectricTestRunner::class)
class AiCostOptimizationTest {

    @get:Rule
    val tempFolder = TemporaryFolder()

    @Test
    fun geminiModelIsFlashLiteWithExpectedBatchAndWordLimits() {
        assertEquals("gemini-3.5-flash-lite", AiTutorRepository.LIGHTWEIGHT_MODEL_NAME)
        assertEquals(15, AiTutorRepository.DEFAULT_MCQ_BATCH_SIZE)
        assertEquals(120, AiTutorRepository.MAX_DOUBT_WORDS)
        assertEquals(10, SupabaseMcqRepository.MIN_DB_MCQS_BEFORE_AI)
        assertEquals(3, FREE_DAILY_AI_DOUBT_LIMIT)
        assertEquals(25, PRO_DAILY_AI_DOUBT_LIMIT)
    }

    @Test
    fun supabaseUrlValidationRejectsPlaceholdersHttpAndPrivateHosts() {
        assertFalse(SupabaseMcqRepository.isSafeRemoteSupabaseUrl("SUPABASE_URL_DEFAULT_VALUE"))
        assertFalse(SupabaseMcqRepository.isSafeRemoteSupabaseUrl("http://example.supabase.co"))
        assertFalse(SupabaseMcqRepository.isSafeRemoteSupabaseUrl("https://localhost:54321"))
        assertFalse(SupabaseMcqRepository.isSafeRemoteSupabaseUrl("https://127.0.0.1"))
        assertFalse(SupabaseMcqRepository.isSafeRemoteSupabaseUrl("https://192.168.1.5"))
        assertTrue(SupabaseMcqRepository.isSafeRemoteSupabaseUrl("https://abcdefg.supabase.co"))
    }

    @Test
    fun localFallbackCacheSavesAndFetchesMcqsWithoutCrashingWhenUnconfigured() = runTest {
        val cacheFile = File(tempFolder.root, "test_mcqs_cache.json")
        val repo = SupabaseMcqRepository(
            cacheFile = cacheFile,
            supabaseUrl = "SUPABASE_URL_DEFAULT_VALUE",
            supabaseAnonKey = "SUPABASE_ANON_KEY_DEFAULT_VALUE"
        )
        assertFalse(repo.isSupabaseConfigured)

        val initial = repo.fetchMcqs("hematology", "Coagulation")
        assertTrue(initial.questions.isEmpty())
        assertFalse(initial.fromRemoteSupabase)

        val sampleBatch = (1..15).map { idx ->
            QuestionItem(
                id = "q_$idx",
                subjectId = "hematology",
                chapterId = "Coagulation",
                difficulty = DifficultyLevel.EXAM_LEVEL,
                questionEn = "Coagulation test question #$idx?",
                questionHi = "कोएगुलेशन प्रश्न #$idx?",
                optionsEn = listOf("Factor I", "Factor VIII", "Factor IX", "Factor X"),
                optionsHi = listOf("फैक्टर I", "फैक्टर VIII", "फैक्टर IX", "फैक्टर X"),
                correctIndex = 1,
                explanationEn = "Factor VIII deficiency causes Hemophilia A.",
                explanationHi = "फैक्टर VIII की कमी से हीमोफीलिया A होता है।"
            )
        }

        val saved = repo.saveMcqs("hematology", "Coagulation", sampleBatch)
        assertTrue(saved.isSuccess)
        assertEquals(15, saved.getOrNull())

        val fetched = repo.fetchMcqs("hematology", "Coagulation")
        assertEquals(15, fetched.questions.size)
        assertEquals(1, fetched.questions.first().correctIndex)
        assertTrue(fetched.questions.size >= SupabaseMcqRepository.MIN_DB_MCQS_BEFORE_AI)
    }

    @Test
    fun correctAnswerResolverHandlesTextLetterAndNumericIndex() {
        val opts = listOf("EDTA", "Heparin", "Sodium Citrate", "Sodium Fluoride")
        assertEquals(2, CachedMcqRecord.resolveCorrectIndex(opts, "Sodium Citrate"))
        assertEquals(2, CachedMcqRecord.resolveCorrectIndex(opts, "C"))
        assertEquals(3, CachedMcqRecord.resolveCorrectIndex(opts, "3"))
    }

    @Test
    fun dailyDoubtQuotaCalculatesFreeAndProLimitsAndResetTime() {
        val now = 1_700_000_000_000L
        val freeLimitReached = AiDoubtQuotaStatus(
            usedToday = 3,
            dailyLimit = FREE_DAILY_AI_DOUBT_LIMIT,
            isPro = false,
            windowStartMs = now - (2L * 60 * 60 * 1000),
            nowMs = now
        )
        assertEquals(0, freeLimitReached.remaining)
        assertTrue(freeLimitReached.isLimitReached)
        assertEquals("22h 0m", freeLimitReached.resetTimeLabel())

        val proActive = AiDoubtQuotaStatus(
            usedToday = 3,
            dailyLimit = PRO_DAILY_AI_DOUBT_LIMIT,
            isPro = true,
            windowStartMs = now - (1L * 60 * 60 * 1000),
            nowMs = now
        )
        assertEquals(22, proActive.remaining)
        assertFalse(proActive.isLimitReached)
        assertEquals(24L * 60 * 60 * 1000, AI_DOUBT_RESET_WINDOW_MS)
    }
}
