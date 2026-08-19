package com.example.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val AcrylicColorScheme = lightColorScheme(
    primary = AcrylicEmerald,
    onPrimary = Color.White,
    primaryContainer = AcrylicEmeraldSoft,
    onPrimaryContainer = AcrylicEmeraldDark,
    secondary = AcrylicIndigo,
    onSecondary = Color.White,
    secondaryContainer = AcrylicIndigoSoft,
    onSecondaryContainer = AcrylicIndigo,
    tertiary = AcrylicAmber,
    onTertiary = Color.White,
    tertiaryContainer = AcrylicAmberSoft,
    onTertiaryContainer = AcrylicAmber,
    background = AcrylicCanvas,
    onBackground = AcrylicTextPrimary,
    surface = AcrylicGlassWhite,
    onSurface = AcrylicTextPrimary,
    surfaceVariant = Color(0xFFE2E8F0),
    onSurfaceVariant = AcrylicTextSecondary,
    outline = Color(0x3364748B),
    outlineVariant = AcrylicBorderLight,
    error = AcrylicRose,
    onError = Color.White
)

private val AcrylicDarkColorScheme = darkColorScheme(
    primary = AcrylicEmeraldLight,
    onPrimary = Color(0xFF003822),
    primaryContainer = Color(0xFF115E59),
    onPrimaryContainer = AcrylicEmeraldSoft,
    secondary = Color(0xFF818CF8),
    onSecondary = Color(0xFF1E1B4B),
    secondaryContainer = Color(0xFF312E81),
    onSecondaryContainer = AcrylicIndigoSoft,
    tertiary = AcrylicAmber,
    onTertiary = Color.White,
    background = Color(0xFF0F172A),
    onBackground = Color(0xFFF8FAFC),
    surface = Color(0xFF1E293B),
    onSurface = Color(0xFFF8FAFC),
    surfaceVariant = Color(0xFF334155),
    onSurfaceVariant = Color(0xFFCBD5E1),
    outline = Color(0xFF475569),
    outlineVariant = Color(0xFF334155),
    error = AcrylicRose,
    onError = Color.White
)

@Composable
fun MyApplicationTheme(
    darkTheme: Boolean = false,
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit,
) {
    val colorScheme = if (darkTheme) AcrylicDarkColorScheme else AcrylicColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
