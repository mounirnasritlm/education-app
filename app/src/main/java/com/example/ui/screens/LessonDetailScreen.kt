package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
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
import com.example.data.repository.SourceCitation
import com.example.domain.models.Lesson
import com.example.domain.models.TeacherMode
import com.example.ui.components.SourceCitationCard
import com.example.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LessonDetailScreen(
    lesson: Lesson,
    isSavedOffline: Boolean,
    onBack: () -> Unit,
    onToggleSaveOffline: () -> Unit,
    onAskAiTeacher: (TeacherMode) -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = lesson.arabicTitle.ifBlank { lesson.title },
                        style = MaterialTheme.typography.titleMedium.copy(
                            fontWeight = FontWeight.Bold,
                            color = NeuTextPrimary
                        ),
                        maxLines = 1
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(imageVector = Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "رجوع")
                    }
                },
                actions = {
                    IconButton(
                        onClick = onToggleSaveOffline,
                        modifier = Modifier.testTag("btn_toggle_save_lesson")
                    ) {
                        Icon(
                            imageVector = if (isSavedOffline) Icons.Filled.CheckCircle else Icons.Outlined.CloudDownload,
                            contentDescription = "حفظ بدون نت",
                            tint = if (isSavedOffline) NeuPrimary else NeuTextSecondary
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = NeuSurface)
            )
        },
        bottomBar = {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .neumorphicExtruded(
                        shape = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp),
                        elevation = 6.dp,
                        backgroundColor = NeuSurface
                    )
                    .padding(horizontal = 20.dp, vertical = 12.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Box(
                        contentAlignment = Alignment.Center,
                        modifier = Modifier
                            .weight(1f)
                            .height(46.dp)
                            .neumorphicExtruded(
                                shape = RoundedCornerShape(14.dp),
                                backgroundColor = NeuPrimary,
                                elevation = 3.dp
                            )
                            .clickable { onAskAiTeacher(TeacherMode.TEACH) }
                            .testTag("btn_ask_ai_explain")
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.School, contentDescription = null, tint = Color.White, modifier = Modifier.size(18.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("شرح الدرس مع الأستاذ", fontWeight = FontWeight.Bold, color = Color.White)
                        }
                    }

                    Box(
                        contentAlignment = Alignment.Center,
                        modifier = Modifier
                            .weight(1f)
                            .height(46.dp)
                            .neumorphicExtruded(
                                shape = RoundedCornerShape(14.dp),
                                backgroundColor = NeuSurface,
                                elevation = 3.dp
                            )
                            .clickable { onAskAiTeacher(TeacherMode.PRACTICE) }
                            .testTag("btn_ask_ai_practice")
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.Assignment, contentDescription = null, tint = NeuPrimary, modifier = Modifier.size(18.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("تمارين وتطبيقات", fontWeight = FontWeight.Bold, color = NeuPrimary)
                        }
                    }
                }
            }
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .background(NeuCanvas)
                .padding(horizontal = 20.dp),
            contentPadding = PaddingValues(top = 16.dp, bottom = 96.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Lesson Header Card
            item {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .neumorphicExtruded(shape = RoundedCornerShape(24.dp), elevation = 5.dp)
                        .padding(20.dp)
                ) {
                    Column {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Box(
                                modifier = Modifier
                                    .neumorphicExtruded(shape = RoundedCornerShape(8.dp), backgroundColor = NeuPrimary, elevation = 2.dp)
                                    .padding(horizontal = 10.dp, vertical = 4.dp)
                            ) {
                                Text(
                                    text = "الدرس ${lesson.order}",
                                    style = MaterialTheme.typography.labelSmall.copy(
                                        color = Color.White,
                                        fontWeight = FontWeight.Bold
                                    )
                                )
                            }
                            if (isSavedOffline) {
                                Box(
                                    modifier = Modifier
                                        .neumorphicSunken(shape = RoundedCornerShape(8.dp))
                                        .padding(horizontal = 8.dp, vertical = 4.dp)
                                ) {
                                    Text(
                                        text = "محفوظ للمراجعة بدون نت",
                                        style = MaterialTheme.typography.labelSmall.copy(
                                            color = NeuPrimary,
                                            fontWeight = FontWeight.Bold
                                        )
                                    )
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(12.dp))

                        Text(
                            text = lesson.arabicTitle,
                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                            color = NeuTextPrimary
                        )

                        Text(
                            text = lesson.title,
                            style = MaterialTheme.typography.bodyMedium.copy(
                                fontWeight = FontWeight.SemiBold,
                                color = NeuPrimary
                            )
                        )

                        Spacer(modifier = Modifier.height(6.dp))

                        Text(
                            text = lesson.subtitle,
                            style = MaterialTheme.typography.bodySmall.copy(color = NeuTextSecondary)
                        )
                    }
                }
            }

            // Key Objectives Card
            item {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .neumorphicExtruded(shape = RoundedCornerShape(20.dp), elevation = 4.dp)
                        .padding(18.dp)
                ) {
                    Column {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.TrackChanges, contentDescription = null, tint = NeuPrimary)
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = "الأهداف البيداغوجية للدرس",
                                style = MaterialTheme.typography.titleSmall.copy(
                                    fontWeight = FontWeight.Bold,
                                    color = NeuTextPrimary
                                )
                            )
                        }
                        Spacer(modifier = Modifier.height(10.dp))
                        lesson.objectives.forEach { obj ->
                            Row(
                                verticalAlignment = Alignment.Top,
                                modifier = Modifier.padding(vertical = 3.dp)
                            ) {
                                Text(
                                    text = "•",
                                    color = NeuPrimary,
                                    fontWeight = FontWeight.Bold,
                                    modifier = Modifier.padding(end = 8.dp)
                                )
                                Text(
                                    text = obj,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = NeuTextPrimary
                                )
                            }
                        }
                    }
                }
            }

            // Official BAC Tips & Barème
            item {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .neumorphicExtruded(shape = RoundedCornerShape(20.dp), elevation = 4.dp)
                        .padding(18.dp)
                ) {
                    Column {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.Bolt, contentDescription = null, tint = NeuGold)
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = "توجيهات وسلم تنقيط البكالوريا الرسمية 🇩🇿",
                                style = MaterialTheme.typography.titleSmall.copy(
                                    fontWeight = FontWeight.Bold,
                                    color = NeuTextPrimary
                                )
                            )
                        }
                        Spacer(modifier = Modifier.height(10.dp))
                        lesson.bacTips.forEach { tip ->
                            Row(
                                verticalAlignment = Alignment.Top,
                                modifier = Modifier.padding(vertical = 3.dp)
                            ) {
                                Text(
                                    text = "💡",
                                    fontSize = 13.sp,
                                    modifier = Modifier.padding(end = 8.dp)
                                )
                                Text(
                                    text = tip,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = NeuTextPrimary,
                                    lineHeight = 22.sp
                                )
                            }
                        }
                    }
                }
            }

            // Sample Exercises List
            if (lesson.sampleExercises.isNotEmpty()) {
                item {
                    Text(
                        text = "نماذج تمارين وتطبيقات من مواضيع البكالوريا",
                        style = MaterialTheme.typography.titleSmall.copy(
                            fontWeight = FontWeight.Bold,
                            color = NeuTextPrimary
                        ),
                        modifier = Modifier.padding(top = 6.dp)
                    )
                }

                items(lesson.sampleExercises) { exercise ->
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .neumorphicExtruded(shape = RoundedCornerShape(18.dp), elevation = 3.dp)
                            .padding(16.dp)
                    ) {
                        Column {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween,
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text(
                                    text = exercise.prompt,
                                    style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold),
                                    color = NeuTextPrimary,
                                    modifier = Modifier.weight(1f)
                                )
                                Box(
                                    modifier = Modifier
                                        .neumorphicSunken(shape = RoundedCornerShape(6.dp))
                                        .padding(horizontal = 8.dp, vertical = 3.dp)
                                ) {
                                    Text(
                                        text = exercise.bareme,
                                        style = MaterialTheme.typography.labelSmall.copy(
                                            color = NeuPrimary,
                                            fontWeight = FontWeight.Bold
                                        )
                                    )
                                }
                            }

                            Spacer(modifier = Modifier.height(6.dp))

                            Text(
                                text = "💡 إرشاد للحل : ${exercise.hint}",
                                style = MaterialTheme.typography.bodySmall.copy(color = NeuTextSecondary)
                            )
                        }
                    }
                }
            }

            // Eddirasa Source Reference
            item {
                Text(
                    text = "المرجع والوثيقة الأصلية (موقع دراسة)",
                    style = MaterialTheme.typography.titleSmall.copy(
                        fontWeight = FontWeight.Bold,
                        color = NeuTextPrimary
                    ),
                    modifier = Modifier.padding(top = 6.dp)
                )
            }

            item {
                SourceCitationCard(
                    citation = SourceCitation(
                        title = "${lesson.arabicTitle} (${lesson.title}) - دروس وملخصات دراسة 3AS",
                        url = "https://eddirasa.com/ens-sec/3as/francais/",
                        pageNumber = 1,
                        sourceSite = "eddirasa.com (3AS)",
                        resourceType = "دروس وفروض رسمية"
                    )
                )
            }
        }
    }
}
