package com.example.ui.theme

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

// Neumorphism Colors for Algerian 3AS Portal (Soft Clay & Tactile Slate Canvas)
val NeuCanvas = Color(0xFFE6ECF4)          // Soft tactile neumorphic base canvas
val NeuSurface = Color(0xFFE9EFF7)         // Primary extruded surface
val NeuSurfaceSunken = Color(0xFFDCE3ED)   // Sunken / Pressed / Inset surface
val NeuHighlight = Color(0xFFFFFFFF)       // Top-left light reflection (Pure white)
val NeuShadow = Color(0xFFB8C4D6)          // Bottom-right ambient shadow
val NeuShadowDark = Color(0xFFA6B6CC)      // Deeper shadow for elevation
val NeuBorderLight = Color(0xFFF4F7FB)     // Subtle specular edge highlight
val NeuBorderDark = Color(0xFFCBD5E1)      // Subtle soft edge contour

// Accent & Branding for Neumorphic Algerian UI
val NeuPrimary = Color(0xFF1B6B4D)         // Algerian Academic Emerald
val NeuPrimaryDark = Color(0xFF0F4A34)
val NeuPrimaryLight = Color(0xFF34A377)
val NeuPrimarySoft = Color(0xFFD3EBE1)

val NeuGold = Color(0xFFB8860B)            // Neumorphic Amber Gold
val NeuGoldSoft = Color(0xFFFFF3D6)

val NeuBlue = Color(0xFF2B5B84)            // Tactile Slate Blue
val NeuBlueSoft = Color(0xFFD8E5F2)

val NeuCoral = Color(0xFFD9534F)           // Tactile Coral / Red
val NeuCoralSoft = Color(0xFFFFE5E3)

// Text Colors (High contrast & readable against soft neumorphic clay)
val NeuTextPrimary = Color(0xFF1C2733)     // Deep Ink
val NeuTextSecondary = Color(0xFF475569)   // Slate Gray
val NeuTextMuted = Color(0xFF78889B)       // Muted Slate

/**
 * Reusable Neumorphic Extruded Shadow Modifier
 * Creates clean, GPU-accelerated tactile elevated surfaces
 */
fun Modifier.neumorphicExtruded(
    shape: Shape = RoundedCornerShape(20.dp),
    backgroundColor: Color = NeuSurface,
    lightColor: Color = NeuHighlight,
    shadowColor: Color = NeuShadow,
    elevation: Dp = 5.dp,
    borderWidth: Dp = 1.dp
): Modifier = this
    .shadow(
        elevation = elevation,
        shape = shape,
        ambientColor = shadowColor,
        spotColor = shadowColor
    )
    .clip(shape)
    .background(backgroundColor, shape = shape)
    .border(borderWidth, NeuBorderLight.copy(alpha = 0.8f), shape = shape)

/**
 * Reusable Neumorphic Sunken (Inset / Pressed) Modifier
 * For text fields, pressed buttons, progress grooves, and active indicators
 */
fun Modifier.neumorphicSunken(
    shape: Shape = RoundedCornerShape(16.dp),
    backgroundColor: Color = NeuSurfaceSunken,
    darkShadow: Color = NeuShadowDark,
    lightHighlight: Color = NeuHighlight
): Modifier = this
    .clip(shape)
    .background(backgroundColor, shape = shape)
    .drawBehind {
        // Clean inner shadow accents
        val stroke = 1.5.dp.toPx()
        drawLine(
            color = darkShadow.copy(alpha = 0.5f),
            start = Offset(0f, 0f),
            end = Offset(size.width, 0f),
            strokeWidth = stroke
        )
        drawLine(
            color = darkShadow.copy(alpha = 0.5f),
            start = Offset(0f, 0f),
            end = Offset(0f, size.height),
            strokeWidth = stroke
        )
        drawLine(
            color = lightHighlight.copy(alpha = 0.85f),
            start = Offset(0f, size.height),
            end = Offset(size.width, size.height),
            strokeWidth = stroke
        )
        drawLine(
            color = lightHighlight.copy(alpha = 0.85f),
            start = Offset(size.width, 0f),
            end = Offset(size.width, size.height),
            strokeWidth = stroke
        )
    }
