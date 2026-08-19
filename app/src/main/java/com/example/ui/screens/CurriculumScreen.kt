package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.db.entities.SavedModuleEntity
import com.example.domain.models.*
import com.example.ui.theme.*

@Composable
fun CurriculumScreen(
    projects: List<BacProject>,
    savedModules: List<SavedModuleEntity>,
    onLessonClick: (Lesson) -> Unit,
    onToggleSaveOffline: (Lesson) -> Unit
) {
    var selectedProjectIndex by remember { mutableIntStateOf(0) }
    val currentProject = projects.getOrNull(selectedProjectIndex) ?: projects.first()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(NeuCanvas)
            .testTag("screen_curriculum")
    ) {
        // Neumorphic Project Selector Bar
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp, vertical = 12.dp),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            projects.forEachIndexed { index, project ->
                val isSelected = selectedProjectIndex == index
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier
                        .weight(1f)
                        .height(44.dp)
                        .then(
                            if (isSelected) Modifier.neumorphicSunken(shape = RoundedCornerShape(14.dp))
                            else Modifier.neumorphicExtruded(shape = RoundedCornerShape(14.dp), elevation = 3.dp)
                        )
                        .clickable { selectedProjectIndex = index }
                ) {
                    Text(
                        text = "المشروع ${project.number}",
                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                        color = if (isSelected) NeuPrimary else NeuTextSecondary,
                        fontSize = 13.sp
                    )
                }
            }
        }

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 20.dp),
            contentPadding = PaddingValues(top = 8.dp, bottom = 96.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Project Header Card
            item {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .neumorphicExtruded(
                            shape = RoundedCornerShape(24.dp),
                            elevation = 5.dp,
                            backgroundColor = NeuSurface
                        )
                        .padding(18.dp)
                ) {
                    Column {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Box(
                                modifier = Modifier
                                    .neumorphicExtruded(
                                        shape = RoundedCornerShape(8.dp),
                                        backgroundColor = NeuPrimary,
                                        elevation = 2.dp
                                    )
                                    .padding(horizontal = 8.dp, vertical = 3.dp)
                            ) {
                                Text(
                                    text = currentProject.code,
                                    style = MaterialTheme.typography.labelSmall.copy(
                                        color = Color.White,
                                        fontWeight = FontWeight.Bold
                                    )
                                )
                            }
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = currentProject.arabicTitle,
                                style = MaterialTheme.typography.titleMedium.copy(
                                    fontWeight = FontWeight.Bold,
                                    color = NeuTextPrimary
                                )
                            )
                        }
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = currentProject.title,
                            style = MaterialTheme.typography.bodySmall.copy(
                                fontWeight = FontWeight.SemiBold,
                                color = NeuPrimary
                            )
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = currentProject.description,
                            style = MaterialTheme.typography.bodySmall.copy(color = NeuTextSecondary),
                            lineHeight = 20.sp
                        )
                    }
                }
            }

            // Units and Lessons
            currentProject.units.forEach { unit ->
                item {
                    Text(
                        text = "المحور ${unit.number} : ${unit.arabicTitle} (${unit.title})",
                        style = MaterialTheme.typography.titleSmall.copy(
                            fontWeight = FontWeight.Bold,
                            color = NeuTextPrimary
                        ),
                        modifier = Modifier.padding(top = 8.dp, bottom = 2.dp)
                    )
                }

                items(unit.lessons) { lesson ->
                    val isSaved = savedModules.any { it.moduleId == lesson.id }

                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .neumorphicExtruded(shape = RoundedCornerShape(20.dp), elevation = 4.dp)
                            .clickable { onLessonClick(lesson) }
                            .padding(16.dp)
                            .testTag("lesson_card_${lesson.id}")
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Box(
                                contentAlignment = Alignment.Center,
                                modifier = Modifier
                                    .size(44.dp)
                                    .then(
                                        if (isSaved) Modifier.neumorphicExtruded(shape = CircleShape, backgroundColor = NeuPrimarySoft, elevation = 2.dp)
                                        else Modifier.neumorphicSunken(shape = CircleShape)
                                    )
                            ) {
                                Text(
                                    text = "${lesson.order}",
                                    style = MaterialTheme.typography.titleSmall.copy(
                                        fontWeight = FontWeight.Bold,
                                        color = if (isSaved) NeuPrimaryDark else NeuTextSecondary
                                    )
                                )
                            }

                            Spacer(modifier = Modifier.width(14.dp))

                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = lesson.arabicTitle,
                                    style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold),
                                    color = NeuTextPrimary
                                )
                                Text(
                                    text = lesson.title,
                                    style = MaterialTheme.typography.labelMedium.copy(
                                        color = NeuPrimary,
                                        fontWeight = FontWeight.SemiBold
                                    )
                                )
                                Text(
                                    text = lesson.subtitle,
                                    style = MaterialTheme.typography.bodySmall.copy(color = NeuTextSecondary),
                                    maxLines = 2
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    Box(
                                        modifier = Modifier
                                            .neumorphicSunken(shape = RoundedCornerShape(6.dp))
                                            .padding(horizontal = 6.dp, vertical = 2.dp)
                                    ) {
                                        Text(
                                            text = "${lesson.sampleExercises.size} تمارين نموذجية",
                                            style = MaterialTheme.typography.labelSmall.copy(
                                                color = NeuTextMuted,
                                                fontSize = 10.sp
                                            )
                                        )
                                    }
                                    if (isSaved) {
                                        Box(
                                            modifier = Modifier
                                                .neumorphicExtruded(shape = RoundedCornerShape(6.dp), elevation = 1.dp)
                                                .padding(horizontal = 6.dp, vertical = 2.dp)
                                        ) {
                                            Text(
                                                text = "محفوظ بدون نت",
                                                style = MaterialTheme.typography.labelSmall.copy(
                                                    color = NeuPrimary,
                                                    fontWeight = FontWeight.Bold,
                                                    fontSize = 10.sp
                                                )
                                            )
                                        }
                                    }
                                }
                            }

                            Box(
                                contentAlignment = Alignment.Center,
                                modifier = Modifier
                                    .size(38.dp)
                                    .then(
                                        if (isSaved) Modifier.neumorphicSunken(shape = CircleShape)
                                        else Modifier.neumorphicExtruded(shape = CircleShape, elevation = 2.dp)
                                    )
                                    .clickable { onToggleSaveOffline(lesson) }
                                    .testTag("btn_save_offline_${lesson.id}")
                            ) {
                                Icon(
                                    imageVector = if (isSaved) Icons.Filled.CheckCircle else Icons.Outlined.CloudDownload,
                                    contentDescription = "حفظ بدون إنترنت",
                                    tint = if (isSaved) NeuPrimary else NeuTextMuted,
                                    modifier = Modifier.size(20.dp)
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
