package com.example.ui.theme

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

// Acrylic Glass Palette (Frosted Glass, Modern Translucency & Emerald Gradients)
val AcrylicCanvas = Color(0xFFF1F5F9)           // Soft cool luminous canvas
val AcrylicGlassWhite = Color(0xEBFFFFFF)       // High-opacity frosted acrylic surface
val AcrylicGlassSubtle = Color(0xD9FFFFFF)      // Medium frosted glass
val AcrylicGlassDark = Color(0x1F0F172A)        // Subtle glass tint for dark elements
val AcrylicBorderLight = Color(0x80FFFFFF)      // Specular frosted glass rim
val AcrylicBorderSubtle = Color(0x3364748B)     // Defined glass contour
val AcrylicShadow = Color(0x1A0F172A)          // Ambient soft diffusion shadow

// Vivid Acrylic Accents
val AcrylicEmerald = Color(0xFF0D9488)         // Luminous Algerian Emerald
val AcrylicEmeraldDark = Color(0xFF115E59)
val AcrylicEmeraldLight = Color(0xFF14B8A6)
val AcrylicEmeraldSoft = Color(0xFFCCFBF1)

val AcrylicIndigo = Color(0xFF4F46E5)          // Deep Acrylic Indigo
val AcrylicIndigoSoft = Color(0xFFE0E7FF)

val AcrylicAmber = Color(0xFFD97706)           // Warm Amber Glass
val AcrylicAmberSoft = Color(0xFFFEF3C7)

val AcrylicRose = Color(0xFFE11D48)            // Vibrant Coral Rose
val AcrylicRoseSoft = Color(0xFFFFE4E6)

val AcrylicCyan = Color(0xFF0284C7)            // Ice Cyan
val AcrylicCyanSoft = Color(0xFFE0F2FE)

// Typography Palette
val AcrylicTextPrimary = Color(0xFF0F172A)     // Deep Slate Ink
val AcrylicTextSecondary = Color(0xFF475569)   // Cool Slate
val AcrylicTextMuted = Color(0xFF94A3B8)       // Light Slate Muted

// Ambient Background Gradient
val AcrylicBackgroundBrush = Brush.verticalGradient(
    colors = listOf(
        Color(0xFFE2E8F0),
        Color(0xFFF1F5F9),
        Color(0xFFEBF4FF),
        Color(0xFFF0FDF4)
    )
)

val AcrylicHeroBrush = Brush.linearGradient(
    colors = listOf(
        Color(0xFF0D9488),
        Color(0xFF0F766E),
        Color(0xFF1E3A8A)
    )
)

val AcrylicGlassGradient = Brush.verticalGradient(
    colors = listOf(
        Color(0xF5FFFFFF),
        Color(0xD9F8FAFC)
    )
)

/**
 * Modifier for Acrylic Frosted Glass Cards
 */
fun Modifier.acrylicCard(
    shape: Shape = RoundedCornerShape(22.dp),
    elevation: Dp = 4.dp,
    borderWidth: Dp = 1.dp,
    backgroundColor: Color = AcrylicGlassWhite
): Modifier = this
    .shadow(
        elevation = elevation,
        shape = shape,
        ambientColor = AcrylicShadow,
        spotColor = AcrylicShadow
    )
    .clip(shape)
    .background(
        brush = Brush.verticalGradient(
            colors = listOf(backgroundColor, backgroundColor.copy(alpha = 0.88f))
        ),
        shape = shape
    )
    .border(
        width = borderWidth,
        brush = Brush.verticalGradient(
            colors = listOf(AcrylicBorderLight, AcrylicBorderSubtle)
        ),
        shape = shape
    )

/**
 * Modifier for Glowing Acrylic Action Buttons
 */
fun Modifier.acrylicButton(
    shape: Shape = RoundedCornerShape(16.dp),
    color: Color = AcrylicEmerald,
    elevation: Dp = 4.dp
): Modifier = this
    .shadow(
        elevation = elevation,
        shape = shape,
        ambientColor = color.copy(alpha = 0.35f),
        spotColor = color.copy(alpha = 0.45f)
    )
    .clip(shape)
    .background(
        brush = Brush.linearGradient(
            colors = listOf(color, color.copy(alpha = 0.85f))
        ),
        shape = shape
    )
    .border(1.dp, Color.White.copy(alpha = 0.35f), shape)

/**
 * Modifier for Acrylic Sunken / Recessed Elements (Search fields, badges, code blocks)
 */
fun Modifier.acrylicSunken(
    shape: Shape = RoundedCornerShape(16.dp),
    backgroundColor: Color = Color(0x33E2E8F0)
): Modifier = this
    .clip(shape)
    .background(backgroundColor, shape = shape)
    .border(1.dp, Color(0x1F64748B), shape)
