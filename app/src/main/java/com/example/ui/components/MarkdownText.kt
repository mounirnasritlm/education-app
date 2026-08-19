package com.example.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.selection.SelectionContainer
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.screens.isMainlyArabic
import com.example.ui.theme.*

/**
 * Parses markdown inline text (**bold**, *italic*, `code`) into a styled Compose AnnotatedString.
 */
fun parseMarkdownToAnnotatedString(
    text: String,
    baseColor: Color,
    boldColor: Color = baseColor,
    codeBackgroundColor: Color = Color(0x2964748B)
): AnnotatedString {
    return buildAnnotatedString {
        var i = 0
        val length = text.length

        while (i < length) {
            when {
                // Bold: **text** or __text__
                (text.startsWith("**", i) || text.startsWith("__", i)) -> {
                    val marker = text.substring(i, i + 2)
                    val end = text.indexOf(marker, i + 2)
                    if (end != -1) {
                        withStyle(SpanStyle(fontWeight = FontWeight.Bold, color = boldColor)) {
                            append(text.substring(i + 2, end))
                        }
                        i = end + 2
                    } else {
                        append(marker)
                        i += 2
                    }
                }
                // Inline code: `text`
                text.startsWith("`", i) -> {
                    val end = text.indexOf("`", i + 1)
                    if (end != -1) {
                        withStyle(
                            SpanStyle(
                                fontFamily = FontFamily.Monospace,
                                fontWeight = FontWeight.SemiBold,
                                background = codeBackgroundColor,
                                color = AcrylicEmeraldDark
                            )
                        ) {
                            append(" " + text.substring(i + 1, end) + " ")
                        }
                        i = end + 1
                    } else {
                        append("`")
                        i += 1
                    }
                }
                // Italic: *text* (single asterisk, not double) or _text_
                (text[i] == '*' || text[i] == '_') && (i + 1 < length && text[i + 1] != '*' && text[i + 1] != '_') -> {
                    val marker = text[i].toString()
                    val end = text.indexOf(marker, i + 1)
                    if (end != -1 && end > i + 1) {
                        withStyle(SpanStyle(fontStyle = FontStyle.Italic)) {
                            append(text.substring(i + 1, end))
                        }
                        i = end + 1
                    } else {
                        append(marker)
                        i += 1
                    }
                }
                else -> {
                    append(text[i])
                    i += 1
                }
            }
        }
    }
}

/**
 * Production-ready Markdown Composable for Android:
 * - Parses and formats Headers (#, ##, ###, ####) without leaving raw # symbols
 * - Parses bold (**text**), italics (*text*), inline code (`code`)
 * - Parses bullet lists (- item, * item, • item, 1. item) with proper bullet indicators
 * - Detects Arabic (RTL) vs French/English (LTR) automatically per paragraph
 */
@Composable
fun MarkdownFormattedText(
    markdownText: String,
    modifier: Modifier = Modifier,
    baseColor: Color = AcrylicTextPrimary,
    baseFontSize: TextUnit = 14.sp,
    lineHeight: TextUnit = 22.sp
) {
    val lines = markdownText.split("\n")

    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        var inCodeBlock = false
        val codeBlockLines = mutableListOf<String>()

        lines.forEach { line ->
            val trimmed = line.trim()

            // Code block toggle (```)
            if (trimmed.startsWith("```")) {
                if (inCodeBlock) {
                    // Render accumulated code block
                    val codeContent = codeBlockLines.joinToString("\n")
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 4.dp)
                            .acrylicSunken(shape = RoundedCornerShape(8.dp), backgroundColor = Color(0x2E0F172A))
                            .padding(10.dp)
                    ) {
                        Text(
                            text = codeContent,
                            fontFamily = FontFamily.Monospace,
                            fontSize = (baseFontSize.value - 2).sp,
                            color = AcrylicTextPrimary,
                            lineHeight = 18.sp
                        )
                    }
                    codeBlockLines.clear()
                    inCodeBlock = false
                } else {
                    inCodeBlock = true
                }
                return@forEach
            }

            if (inCodeBlock) {
                codeBlockLines.add(line)
                return@forEach
            }

            if (trimmed.isEmpty()) {
                Spacer(modifier = Modifier.height(4.dp))
                return@forEach
            }

            val isArabic = isMainlyArabic(trimmed)
            CompositionLocalProvider(
                LocalLayoutDirection provides if (isArabic) LayoutDirection.Rtl else LayoutDirection.Ltr
            ) {
                when {
                    // Header 1 (# Heading)
                    trimmed.startsWith("# ") -> {
                        val headerText = trimmed.removePrefix("# ").trim()
                        Text(
                            text = parseMarkdownToAnnotatedString(headerText, baseColor = AcrylicEmeraldDark, boldColor = AcrylicEmeraldDark),
                            style = MaterialTheme.typography.titleLarge.copy(
                                fontWeight = FontWeight.Bold,
                                color = AcrylicEmeraldDark,
                                fontSize = (baseFontSize.value + 5).sp
                            ),
                            textAlign = if (isArabic) TextAlign.Right else TextAlign.Left,
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(top = 8.dp, bottom = 2.dp)
                        )
                    }

                    // Header 2 (## Heading)
                    trimmed.startsWith("## ") || trimmed.startsWith("##") -> {
                        val headerText = trimmed.replace(Regex("^#{2,}\\s*"), "").trim()
                        Text(
                            text = parseMarkdownToAnnotatedString(headerText, baseColor = AcrylicEmerald, boldColor = AcrylicEmerald),
                            style = MaterialTheme.typography.titleMedium.copy(
                                fontWeight = FontWeight.Bold,
                                color = AcrylicEmerald,
                                fontSize = (baseFontSize.value + 3).sp
                            ),
                            textAlign = if (isArabic) TextAlign.Right else TextAlign.Left,
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(top = 6.dp, bottom = 2.dp)
                        )
                    }

                    // Header 3 (### Heading)
                    trimmed.startsWith("### ") || trimmed.startsWith("###") -> {
                        val headerText = trimmed.replace(Regex("^#{3,}\\s*"), "").trim()
                        Text(
                            text = parseMarkdownToAnnotatedString(headerText, baseColor = AcrylicTextPrimary, boldColor = AcrylicEmeraldDark),
                            style = MaterialTheme.typography.titleSmall.copy(
                                fontWeight = FontWeight.Bold,
                                color = AcrylicTextPrimary,
                                fontSize = (baseFontSize.value + 1.5).sp
                            ),
                            textAlign = if (isArabic) TextAlign.Right else TextAlign.Left,
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(top = 4.dp, bottom = 1.dp)
                        )
                    }

                    // Bullet items (- item, * item, • item)
                    trimmed.startsWith("- ") || (trimmed.startsWith("* ") && !trimmed.startsWith("**")) || trimmed.startsWith("• ") -> {
                        val bulletContent = trimmed.removePrefix("- ").removePrefix("* ").removePrefix("• ").trim()
                        Row(
                            verticalAlignment = Alignment.Top,
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 2.dp)
                        ) {
                            Text(
                                text = "• ",
                                color = AcrylicEmerald,
                                fontWeight = FontWeight.Bold,
                                fontSize = baseFontSize,
                                modifier = Modifier.padding(end = 4.dp)
                            )
                            Text(
                                text = parseMarkdownToAnnotatedString(bulletContent, baseColor = baseColor),
                                color = baseColor,
                                fontSize = baseFontSize,
                                lineHeight = lineHeight,
                                textAlign = if (isArabic) TextAlign.Right else TextAlign.Left,
                                modifier = Modifier.fillMaxWidth()
                            )
                        }
                    }

                    // Numbered items (1. item, 2. item)
                    Regex("^(\\d+)[.)]\\s+(.+)").matches(trimmed) -> {
                        val match = Regex("^(\\d+)[.)]\\s+(.+)").find(trimmed)
                        val num = match?.groupValues?.get(1) ?: "1"
                        val content = match?.groupValues?.get(2) ?: trimmed
                        Row(
                            verticalAlignment = Alignment.Top,
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 2.dp)
                        ) {
                            Text(
                                text = "$num. ",
                                color = AcrylicEmerald,
                                fontWeight = FontWeight.Bold,
                                fontSize = baseFontSize,
                                modifier = Modifier.padding(end = 4.dp)
                            )
                            Text(
                                text = parseMarkdownToAnnotatedString(content, baseColor = baseColor),
                                color = baseColor,
                                fontSize = baseFontSize,
                                lineHeight = lineHeight,
                                textAlign = if (isArabic) TextAlign.Right else TextAlign.Left,
                                modifier = Modifier.fillMaxWidth()
                            )
                        }
                    }

                    // Regular Paragraph Text
                    else -> {
                        Text(
                            text = parseMarkdownToAnnotatedString(trimmed, baseColor = baseColor),
                            color = baseColor,
                            fontSize = baseFontSize,
                            lineHeight = lineHeight,
                            textAlign = if (isArabic) TextAlign.Right else TextAlign.Left,
                            modifier = Modifier.fillMaxWidth()
                        )
                    }
                }
            }
        }
    }
}
