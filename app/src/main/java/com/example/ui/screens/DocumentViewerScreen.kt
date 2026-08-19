package com.example.ui.screens

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.domain.models.EddirasaDocument
import com.example.ui.components.MarkdownFormattedText
import com.example.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DocumentViewerScreen(
    document: EddirasaDocument,
    isSavedOffline: Boolean,
    onToggleSaveOffline: (EddirasaDocument) -> Unit,
    onAskAiTeacher: (EddirasaDocument) -> Unit,
    onBack: () -> Unit
) {
    val context = LocalContext.current
    var fontSizeMultiplier by remember { mutableFloatStateOf(1f) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(
                            text = document.titleArabic,
                            style = MaterialTheme.typography.titleSmall.copy(
                                fontWeight = FontWeight.Bold,
                                color = AcrylicTextPrimary
                            ),
                            maxLines = 1
                        )
                        Text(
                            text = "${document.category.arabicTitle} • ${document.fileSizeFormatted}",
                            style = MaterialTheme.typography.labelSmall.copy(
                                color = AcrylicEmerald,
                                fontSize = 11.sp
                            )
                        )
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(imageVector = Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "رجوع", tint = AcrylicTextPrimary)
                    }
                },
                actions = {
                    // Zoom In / Out text size buttons
                    IconButton(onClick = { fontSizeMultiplier = (fontSizeMultiplier - 0.15f).coerceAtLeast(0.8f) }) {
                        Icon(Icons.Default.TextDecrease, contentDescription = "تصغير الخط", tint = AcrylicTextSecondary)
                    }
                    IconButton(onClick = { fontSizeMultiplier = (fontSizeMultiplier + 0.15f).coerceAtMost(1.6f) }) {
                        Icon(Icons.Default.TextIncrease, contentDescription = "تكبير الخط", tint = AcrylicTextSecondary)
                    }
                    // Offline download toggle
                    IconButton(
                        onClick = { onToggleSaveOffline(document) },
                        modifier = Modifier.testTag("btn_document_download_offline")
                    ) {
                        Icon(
                            imageVector = if (isSavedOffline) Icons.Default.CheckCircle else Icons.Outlined.CloudDownload,
                            contentDescription = if (isSavedOffline) "محفوظ بدون إنترنت" else "تحميل بدون إنترنت",
                            tint = if (isSavedOffline) AcrylicEmerald else AcrylicTextPrimary
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = AcrylicGlassWhite
                )
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .background(AcrylicBackgroundBrush)
                .padding(horizontal = 18.dp)
                .testTag("screen_document_viewer"),
            contentPadding = PaddingValues(top = 14.dp, bottom = 96.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Acrylic Header Card with Document Metadata
            item {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .acrylicCard(elevation = 5.dp)
                        .padding(18.dp)
                ) {
                    Column {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Box(
                                modifier = Modifier
                                    .acrylicSunken(shape = RoundedCornerShape(8.dp), backgroundColor = AcrylicEmeraldSoft)
                                    .padding(horizontal = 10.dp, vertical = 4.dp)
                            ) {
                                Text(
                                    text = document.category.frenchTitle,
                                    style = MaterialTheme.typography.labelSmall.copy(
                                        color = AcrylicEmeraldDark,
                                        fontWeight = FontWeight.Bold
                                    )
                                )
                            }

                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(Icons.Default.Description, contentDescription = null, tint = AcrylicTextMuted, modifier = Modifier.size(16.dp))
                                Spacer(modifier = Modifier.width(4.dp))
                                Text(
                                    text = "${document.pageCount} صفحات",
                                    style = MaterialTheme.typography.labelSmall.copy(color = AcrylicTextSecondary)
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(10.dp))

                        Text(
                            text = document.titleFrench,
                            style = MaterialTheme.typography.titleMedium.copy(
                                fontWeight = FontWeight.Bold,
                                color = AcrylicTextPrimary
                            )
                        )

                        Text(
                            text = "المصدر : ${document.authorOrSource}",
                            style = MaterialTheme.typography.bodySmall.copy(color = AcrylicTextSecondary),
                            modifier = Modifier.padding(top = 4.dp)
                        )

                        Spacer(modifier = Modifier.height(14.dp))

                        // Action Buttons: AI Teacher Consultation & Eddirasa Direct PDF
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            // Ask AI Teacher Button
                            Box(
                                contentAlignment = Alignment.Center,
                                modifier = Modifier
                                    .weight(1.2f)
                                    .height(46.dp)
                                    .acrylicButton(color = AcrylicEmerald, elevation = 4.dp)
                                    .clickable { onAskAiTeacher(document) }
                                    .testTag("btn_ask_teacher_about_pdf")
                            ) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(Icons.Default.Psychology, contentDescription = null, tint = Color.White, modifier = Modifier.size(18.dp))
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text(
                                        text = "اسأل الأستاذ حول الوثيقة",
                                        fontWeight = FontWeight.Bold,
                                        color = Color.White,
                                        fontSize = 12.sp
                                    )
                                }
                            }

                            // Open PDF on Eddirasa.com
                            Box(
                                contentAlignment = Alignment.Center,
                                modifier = Modifier
                                    .weight(1f)
                                    .height(46.dp)
                                    .acrylicCard(elevation = 2.dp, backgroundColor = Color(0xF5FFFFFF))
                                    .clickable {
                                        try {
                                            val intent = Intent(Intent.ACTION_VIEW, Uri.parse(document.pdfUrl))
                                            context.startActivity(intent)
                                        } catch (e: Exception) {
                                            // Handle error
                                        }
                                    }
                            ) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(Icons.Default.OpenInNew, contentDescription = null, tint = AcrylicCyan, modifier = Modifier.size(16.dp))
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text(
                                        text = "فتح ملف PDF الأصلي",
                                        fontWeight = FontWeight.SemiBold,
                                        color = AcrylicCyan,
                                        fontSize = 11.sp
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // Summary Highlights Box
            if (document.keySummaryPoints.isNotEmpty()) {
                item {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .acrylicCard(elevation = 3.dp)
                            .padding(16.dp)
                    ) {
                        Column {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(Icons.Default.Lightbulb, contentDescription = null, tint = AcrylicAmber, modifier = Modifier.size(20.dp))
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    text = "أبرز محاور الوثيقة وسلم التقييم :",
                                    style = MaterialTheme.typography.titleSmall.copy(
                                        fontWeight = FontWeight.Bold,
                                        color = AcrylicTextPrimary
                                    )
                                )
                            }
                            Spacer(modifier = Modifier.height(8.dp))
                            document.keySummaryPoints.forEach { point ->
                                Row(
                                    verticalAlignment = Alignment.Top,
                                    modifier = Modifier.padding(vertical = 3.dp)
                                ) {
                                    Text(
                                        text = "• ",
                                        style = MaterialTheme.typography.bodyMedium.copy(
                                            color = AcrylicEmerald,
                                            fontWeight = FontWeight.Bold
                                        )
                                    )
                                    Text(
                                        text = point,
                                        style = MaterialTheme.typography.bodySmall.copy(
                                            color = AcrylicTextSecondary,
                                            lineHeight = 20.sp
                                        )
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // Full In-App Document Text Reader
            item {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .acrylicCard(elevation = 4.dp, backgroundColor = Color(0xF5FFFFFF))
                        .padding(20.dp)
                ) {
                    Column {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                text = "محتوى الوثيقة الكامل (Document Preview) :",
                                style = MaterialTheme.typography.labelMedium.copy(
                                    fontWeight = FontWeight.Bold,
                                    color = AcrylicEmerald
                                )
                            )
                            Box(
                                modifier = Modifier
                                    .acrylicSunken(shape = RoundedCornerShape(6.dp))
                                    .padding(horizontal = 6.dp, vertical = 2.dp)
                            ) {
                                Text(
                                    text = if (isSavedOffline) "جاهز بدون إنترنت" else "متصل بالشبكة",
                                    style = MaterialTheme.typography.labelSmall.copy(
                                        color = if (isSavedOffline) AcrylicEmerald else AcrylicTextMuted,
                                        fontSize = 10.sp
                                    )
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(14.dp))

                        // Extracted Document Text with Clean Markdown formatting
                        MarkdownFormattedText(
                            markdownText = document.fullTextContent,
                            baseColor = AcrylicTextPrimary,
                            baseFontSize = (14 * fontSizeMultiplier).sp,
                            lineHeight = (22 * fontSizeMultiplier).sp,
                            modifier = Modifier.fillMaxWidth()
                        )
                    }
                }
            }
        }
    }
}
