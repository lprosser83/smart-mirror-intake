package com.smartmirror.intake.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable

private val DarkColorScheme = darkColorScheme(
    primary = CardBorderSelected,
    onPrimary = SurfaceBlack,
    surface = SurfaceBlack,
    onSurface = TextPrimary,
    surfaceVariant = CardBackground,
    onSurfaceVariant = TextSecondary,
    outline = CardBorderDefault,
    outlineVariant = CardBorderFocused,
    background = SurfaceBlack,
    onBackground = TextPrimary
)

@Composable
fun SmartMirrorIntakeTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = DarkColorScheme,
        typography = IntakeTypography,
        content = content
    )
}
