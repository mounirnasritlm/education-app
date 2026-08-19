package com.example.ui.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.domain.models.Branch
import com.example.domain.models.TeacherMode
import com.example.ui.theme.*

@Composable
fun AppTopBar(
    currentBranch: Branch,
    preferArabic: Boolean,
    onBranchClick: () -> Unit,
    onToggleLanguage: () -> Unit,
    onOfflineClick: () -> Unit,
    onProgressClick: () -> Unit
) {
    Surface(
        color = AcrylicGlassWhite,
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 18.dp, vertical = 10.dp)
        ) {
            // Student greeting & Portal Title in Arabic / Algerian
            Column(
                modifier = Modifier
                    .weight(1f)
                    .clickable { onBranchClick() }
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = if (preferArabic) "سلام، بالتوفيق في البكالوريا 🇩🇿" else "Salam, Candidat BAC 👋",
                        style = MaterialTheme.typography.bodySmall.copy(
                            color = AcrylicTextSecondary,
                            fontWeight = FontWeight.Medium
                        )
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Box(
                        modifier = Modifier
                            .acrylicSunken(shape = RoundedCornerShape(8.dp), backgroundColor = AcrylicEmeraldSoft)
                            .padding(horizontal = 6.dp, vertical = 2.dp)
                    ) {
                        Text(
                            text = "3AS",
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontWeight = FontWeight.Bold,
                                color = AcrylicEmeraldDark,
                                fontSize = 10.sp
                            )
                        )
                    }
                }

                Spacer(modifier = Modifier.height(2.dp))

                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = if (preferArabic) "بوابة بكالوريا 2026" else "BAC 2026 Portal",
                        style = MaterialTheme.typography.titleLarge.copy(
                            fontWeight = FontWeight.Bold,
                            color = AcrylicTextPrimary,
                            letterSpacing = (-0.5).sp
                        )
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Box(
                        modifier = Modifier
                            .acrylicButton(shape = RoundedCornerShape(8.dp), color = AcrylicEmerald, elevation = 1.dp)
                            .padding(horizontal = 8.dp, vertical = 2.dp)
                    ) {
                        Text(
                            text = currentBranch.code,
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontWeight = FontWeight.Bold,
                                color = Color.White
                            )
                        )
                    }
                }
            }

            // Acrylic Frosted Action Buttons
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                // Language Toggle FR / عربي
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier
                        .height(36.dp)
                        .acrylicButton(shape = RoundedCornerShape(12.dp), color = AcrylicEmerald, elevation = 2.dp)
                        .clickable { onToggleLanguage() }
                        .padding(horizontal = 12.dp)
                        .testTag("btn_language_toggle")
                ) {
                    Text(
                        text = if (preferArabic) "عربي 🇩🇿" else "FR 🇫🇷",
                        style = MaterialTheme.typography.labelMedium.copy(
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                    )
                }

                // Offline Modules Button
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier
                        .size(36.dp)
                        .acrylicCard(shape = CircleShape, elevation = 2.dp)
                        .clickable { onOfflineClick() }
                        .testTag("btn_offline_modules")
                ) {
                    Icon(
                        imageVector = Icons.Outlined.CloudDownload,
                        contentDescription = "الدروس المحفوظة",
                        tint = AcrylicCyan,
                        modifier = Modifier.size(18.dp)
                    )
                }

                // Progress Stats Button
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier
                        .size(36.dp)
                        .acrylicCard(shape = CircleShape, elevation = 2.dp)
                        .clickable { onProgressClick() }
                        .testTag("btn_progress_stats")
                ) {
                    Icon(
                        imageVector = Icons.Outlined.Analytics,
                        contentDescription = "المستوى والتقدم",
                        tint = AcrylicEmerald,
                        modifier = Modifier.size(18.dp)
                    )
                }

                // Acrylic Avatar Badge
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier
                        .size(38.dp)
                        .acrylicButton(shape = CircleShape, color = AcrylicIndigo, elevation = 2.dp)
                        .clickable { onBranchClick() }
                ) {
                    Text(
                        text = "BAC",
                        style = MaterialTheme.typography.labelSmall.copy(
                            fontWeight = FontWeight.Bold,
                            color = Color.White,
                            fontSize = 11.sp
                        )
                    )
                }
            }
        }
    }
}

@Composable
fun ModeSelectorChips(
    selectedMode: TeacherMode,
    onModeSelected: (TeacherMode) -> Unit,
    modifier: Modifier = Modifier
) {
    androidx.compose.foundation.lazy.LazyRow(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        contentPadding = PaddingValues(horizontal = 18.dp, vertical = 6.dp)
    ) {
        items(TeacherMode.entries.size) { index ->
            val mode = TeacherMode.entries[index]
            val isSelected = mode == selectedMode

            Box(
                modifier = if (isSelected) {
                    Modifier
                        .acrylicButton(shape = RoundedCornerShape(14.dp), color = AcrylicEmerald, elevation = 2.dp)
                        .clickable { onModeSelected(mode) }
                        .padding(horizontal = 12.dp, vertical = 8.dp)
                } else {
                    Modifier
                        .acrylicCard(shape = RoundedCornerShape(14.dp), elevation = 1.dp, backgroundColor = Color(0xF5FFFFFF))
                        .clickable { onModeSelected(mode) }
                        .padding(horizontal = 12.dp, vertical = 8.dp)
                }
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    val icon = when (mode) {
                        TeacherMode.TEACH -> Icons.Default.School
                        TeacherMode.EXPLAIN -> Icons.Default.Lightbulb
                        TeacherMode.PRACTICE -> Icons.Default.Assignment
                        TeacherMode.CORRECT -> Icons.Default.FactCheck
                        TeacherMode.QUIZ -> Icons.Default.Quiz
                        TeacherMode.EXAM -> Icons.Default.Article
                        TeacherMode.BAC_PREPARATION -> Icons.Default.EmojiEvents
                        TeacherMode.REVISION -> Icons.Default.Bolt
                    }
                    Icon(
                        imageVector = icon,
                        contentDescription = null,
                        tint = if (isSelected) Color.White else AcrylicTextSecondary,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = "${mode.arabicTitle} (${mode.title})",
                        style = MaterialTheme.typography.bodySmall.copy(
                            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                            color = if (isSelected) Color.White else AcrylicTextPrimary
                        )
                    )
                }
            }
        }
    }
}
