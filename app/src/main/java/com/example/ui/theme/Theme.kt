package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val Cast4KDarkColorScheme = darkColorScheme(
    primary = GoldAccent,
    onPrimary = Color(0xFF381E72),
    primaryContainer = DarkSurfaceElevated,
    onPrimaryContainer = TextPrimary,
    secondary = NeonCyan,
    onSecondary = Color(0xFF381E72),
    tertiary = LiveRed,
    background = DarkBg,
    onBackground = TextPrimary,
    surface = DarkSurface,
    onSurface = TextPrimary,
    surfaceVariant = DarkSurfaceElevated,
    onSurfaceVariant = TextSecondary,
    outline = CardBorder
)

@Composable
fun Cast4KSportsTheme(
    darkTheme: Boolean = true, // Default dark mode for sports/TV app
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = Cast4KDarkColorScheme,
        typography = Typography,
        content = content
    )
}
