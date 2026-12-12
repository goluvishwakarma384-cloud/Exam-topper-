package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp

private val LightColorScheme = lightColorScheme(
    primary = MedicalBluePrimary,
    onPrimary = MedicalBlueOnPrimary,
    primaryContainer = MedicalBlueContainer,
    onPrimaryContainer = MedicalBlueOnContainer,
    secondary = ClinicalTealSecondary,
    onSecondary = ClinicalTealOnSecondary,
    secondaryContainer = ClinicalTealContainer,
    onSecondaryContainer = ClinicalTealOnContainer,
    tertiary = LabEmeraldTertiary,
    onTertiary = LabEmeraldOnTertiary,
    tertiaryContainer = LabEmeraldContainer,
    onTertiaryContainer = LabEmeraldOnContainer,
    background = ClinicalBackgroundLight,
    onBackground = ClinicalOnSurfaceLight,
    surface = ClinicalSurfaceLight,
    onSurface = ClinicalOnSurfaceLight,
    surfaceVariant = ClinicalSurfaceVariantLight,
    onSurfaceVariant = ClinicalOnSurfaceVariantLight,
    outline = ClinicalOutlineLight,
    error = StatusError,
    errorContainer = StatusErrorContainer
)

private val DarkColorScheme = darkColorScheme(
    primary = MedicalBluePrimaryDark,
    onPrimary = MedicalBlueOnPrimaryDark,
    primaryContainer = MedicalBlueContainerDark,
    onPrimaryContainer = MedicalBlueOnContainerDark,
    secondary = ClinicalTealSecondaryDark,
    onSecondary = ClinicalTealOnSecondaryDark,
    secondaryContainer = ClinicalTealContainerDark,
    onSecondaryContainer = ClinicalTealOnContainerDark,
    tertiary = LabEmeraldTertiaryDark,
    onTertiary = LabEmeraldOnTertiaryDark,
    tertiaryContainer = LabEmeraldContainerDark,
    onTertiaryContainer = LabEmeraldOnContainerDark,
    background = ClinicalBackgroundDark,
    onBackground = ClinicalOnSurfaceDark,
    surface = ClinicalSurfaceDark,
    onSurface = ClinicalOnSurfaceDark,
    surfaceVariant = ClinicalSurfaceVariantDark,
    onSurfaceVariant = ClinicalOnSurfaceVariantDark,
    outline = ClinicalOutlineDark,
    error = StatusErrorOnDark,
    onError = StatusOnErrorContainer,
    errorContainer = StatusErrorContainer,
    onErrorContainer = StatusOnErrorContainer
)

val LocalIsDarkTheme = androidx.compose.runtime.staticCompositionLocalOf { false }

val ExamPrepShapes = Shapes(
    extraSmall = RoundedCornerShape(6.dp),
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(22.dp),
    extraLarge = RoundedCornerShape(28.dp)
)

@Composable
fun ExamPrepTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    androidx.compose.runtime.CompositionLocalProvider(
        LocalIsDarkTheme provides darkTheme
    ) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = Typography,
            shapes = ExamPrepShapes,
            content = content
        )
    }
}
