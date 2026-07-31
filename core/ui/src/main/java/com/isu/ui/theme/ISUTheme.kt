// ISU - Integrated System UI
// ISUTheme.kt: Dark-only Material3 theme with purple/cyan accent palette and console-inspired colors
// Depends on: Material3, Type.kt, Shapes.kt

package com.isu.ui.theme

import android.app.Activity
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

private val DarkColorScheme = darkColorScheme(
    primary = Color(0xFF7C3AED),
    onPrimary = Color(0xFFFFFFFF),
    primaryContainer = Color(0xFF4C1D95),
    onPrimaryContainer = Color(0xFFEDE9FE),
    secondary = Color(0xFF06B6D4),
    onSecondary = Color(0xFF042F2E),
    secondaryContainer = Color(0xFF155E75),
    onSecondaryContainer = Color(0xFFCFFAFE),
    tertiary = Color(0xFF22C55E),
    onTertiary = Color(0xFF052E16),
    background = Color(0xFF0A0A0F),
    onBackground = Color(0xFFE2E8F0),
    surface = Color(0xFF111118),
    onSurface = Color(0xFFE2E8F0),
    surfaceVariant = Color(0xFF1E1E2A),
    onSurfaceVariant = Color(0xFFA1A1AA),
    outline = Color(0xFF3F3F46),
    outlineVariant = Color(0xFF27272A),
    error = Color(0xFFEF4444),
    onError = Color(0xFFFFFFFF)
)

// Semantic color tokens used across all screens
val SurfaceLight = Color(0xFF111118)
val SurfaceCard = Color(0xFF1A1A26)
val SurfaceCardHover = Color(0xFF24243A)
val AccentGlow = Color(0xFF7C3AED)
val AccentSecondary = Color(0xFF06B6D4)
val TextPrimary = Color(0xFFE2E8F0)
val TextSecondary = Color(0xFFA1A1AA)
val TextMuted = Color(0xFF52525B)
val GradientStart = Color(0xFF7C3AED)
val GradientEnd = Color(0xFF06B6D4)

@Composable
fun ISUTheme(
    content: @Composable () -> Unit
) {
    val colorScheme = DarkColorScheme
    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            window.statusBarColor = Color(0xFF0A0A0F).toArgb()
            window.navigationBarColor = Color(0xFF0A0A0F).toArgb()
            WindowCompat.getInsetsController(window, view).apply {
                isAppearanceLightStatusBars = false
                isAppearanceLightNavigationBars = false
            }
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = ISUTypography,
        shapes = ISUShapes,
        content = content
    )
}
