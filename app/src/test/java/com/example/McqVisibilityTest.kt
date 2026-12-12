package com.example

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.luminance
import com.example.data.curriculum.FlashcardsAndDiagramsSeedData
import com.example.data.curriculum.QuestionBankSeedData
import com.example.data.model.LanguageMode
import com.example.data.model.QuestionItem
import com.example.ui.components.McqOptionVisualState
import com.example.ui.components.resolveMcqOptionPalette
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import kotlin.math.max
import kotlin.math.min

class McqVisibilityTest {

    private fun contrastRatio(foreground: Color, background: Color): Double {
        val l1 = foreground.luminance().toDouble()
        val l2 = background.luminance().toDouble()
        return (max(l1, l2) + 0.05) / (min(l1, l2) + 0.05)
    }

    @Test
    fun allBundledAndDiagramQuestionsHaveFourNonEmptyBilingualOptions() {
        val allQuestions = QuestionBankSeedData.questions +
            FlashcardsAndDiagramsSeedData.diagrams.flatMap { it.diagramMcqs }

        assertTrue("Expected non-empty bundled question bank", allQuestions.isNotEmpty())
        allQuestions.forEach { q ->
            assertTrue("Question ${q.id} must have complete options", q.hasCompleteOptions())
            assertEquals("Question ${q.id} must have 4 English options", 4, q.optionsEn.size)
            assertEquals("Question ${q.id} must have 4 Hindi options", 4, q.optionsHi.size)
            assertTrue("Question ${q.id} correctIndex out of range", q.correctIndex in 0..3)
            (0 until 4).forEach { idx ->
                assertTrue("Blank EN option $idx in ${q.id}", q.optionsEn[idx].isNotBlank())
                assertTrue("Blank HI option $idx in ${q.id}", q.optionsHi[idx].isNotBlank())
                assertTrue(
                    "Blank bilingual text for option $idx in ${q.id}",
                    q.optionText(idx, LanguageMode.BILINGUAL).isNotBlank()
                )
            }
        }
    }

    @Test
    fun optionTextPreservesBilingualAndFallsBackSafely() {
        val partial = QuestionItem(
            id = "test_fallback",
            subjectId = "hematology",
            questionEn = "Test?",
            questionHi = "परीक्षण?",
            optionsEn = listOf("EDTA", "Fluoride", "Citrate", "Heparin"),
            optionsHi = listOf("", "फ्लोराइड", "", "हेपरिन"),
            correctIndex = 0,
            explanationEn = "Exp",
            explanationHi = "व्याख्या"
        )
        assertEquals("EDTA", partial.optionText(0, LanguageMode.HINDI))
        assertEquals("Citrate", partial.optionText(2, LanguageMode.BILINGUAL))
        assertEquals("Fluoride\nफ्लोराइड", partial.optionText(1, LanguageMode.BILINGUAL))
        assertEquals("Fluoride", partial.optionText(1, LanguageMode.ENGLISH))
        assertEquals("फ्लोराइड", partial.optionText(1, LanguageMode.HINDI))
    }

    @Test
    fun allMcqOptionStatesMeetStrictWcagContrastAndOpaqueAlphaInLightAndDarkModes() {
        listOf(false, true).forEach { isDark ->
            McqOptionVisualState.entries.forEach { state ->
                val palette = resolveMcqOptionPalette(state, isDark)

                // Never hide or fade option text with alpha < 1.0
                assertEquals(1f, palette.containerColor.alpha, 0.001f)
                assertEquals(1f, palette.textColor.alpha, 0.001f)
                assertEquals(1f, palette.secondaryTextColor.alpha, 0.001f)
                assertEquals(1f, palette.badgeTextColor.alpha, 0.001f)
                assertEquals(1f, palette.iconTint.alpha, 0.001f)

                val primaryContrast = contrastRatio(palette.textColor, palette.containerColor)
                val secondaryContrast = contrastRatio(palette.secondaryTextColor, palette.containerColor)
                val badgeContrast = contrastRatio(palette.badgeTextColor, palette.badgeBackground)

                assertTrue(
                    "Primary text contrast too low for state=$state dark=$isDark: $primaryContrast",
                    primaryContrast >= 7.0
                )
                assertTrue(
                    "Secondary text contrast too low for state=$state dark=$isDark: $secondaryContrast",
                    secondaryContrast >= 4.5
                )
                assertTrue(
                    "Badge contrast too low for state=$state dark=$isDark: $badgeContrast",
                    badgeContrast >= 4.5
                )
            }
        }
    }

    @Test
    fun correctIsGreenWithDarkTextAndIncorrectIsRedWithDarkTextInBothThemes() {
        listOf(false, true).forEach { isDark ->
            val correct = resolveMcqOptionPalette(McqOptionVisualState.CORRECT, isDark)
            assertTrue("Correct background must be green-dominant", correct.containerColor.green > correct.containerColor.red)
            assertTrue("Correct text must be dark and readable", correct.textColor.luminance() < 0.1f)
            assertTrue("Correct checkmark icon must contrast with green background", contrastRatio(correct.iconTint, correct.containerColor) >= 4.0)

            val incorrect = resolveMcqOptionPalette(McqOptionVisualState.INCORRECT, isDark)
            assertTrue("Incorrect background must be red-dominant", incorrect.containerColor.red > incorrect.containerColor.green)
            assertTrue("Incorrect text must be dark and readable", incorrect.textColor.luminance() < 0.1f)
            assertTrue("Incorrect icon must contrast with red background", contrastRatio(incorrect.iconTint, incorrect.containerColor) >= 4.0)
        }
    }
}
