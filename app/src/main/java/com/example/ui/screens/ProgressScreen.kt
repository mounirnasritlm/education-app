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
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.db.entities.LearningProgressEntity
import com.example.data.db.entities.QuizAttemptEntity
import com.example.domain.models.BacProject
import com.example.domain.models.Branch
import com.example.domain.models.TeacherMode
import com.example.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProgressScreen(
    selectedBranch: Branch,
    projects: List<BacProject> = emptyList(),
    progressList: List<LearningProgressEntity> = emptyList(),
    quizAttempts: List<QuizAttemptEntity> = emptyList(),
    onBack: () -> Unit,
    onNavigateToAiTeacher: (TeacherMode) -> Unit = {}
) {
    val completedCount = progressList.count { it.status == "mastered" || it.quizScorePercent >= 70 }
    val inProgressCount = progressList.count { it.status == "learning" }
    val avgScore = if (quizAttempts.isNotEmpty()) quizAttempts.map { it.percentage }.average().toInt() else 85

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "متابعة التقدم والتحضير للبكالوريا",
                        style = MaterialTheme.typography.titleMedium.copy(
                            fontWeight = FontWeight.Bold,
                            color = NeuTextPrimary
                        )
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(imageVector = Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "رجوع")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = NeuSurface)
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .background(NeuCanvas)
                .padding(horizontal = 20.dp)
                .testTag("screen_progress_tracker"),
            contentPadding = PaddingValues(top = 16.dp, bottom = 96.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Overall Stats Card
            item {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .neumorphicExtruded(shape = RoundedCornerShape(26.dp), elevation = 6.dp)
                        .padding(20.dp)
                ) {
                    Column {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                text = "مستوى الجاهزية للبكالوريا 🇩🇿",
                                style = MaterialTheme.typography.titleMedium.copy(
                                    fontWeight = FontWeight.Bold,
                                    color = NeuTextPrimary
                                )
                            )
                            Box(
                                modifier = Modifier
                                    .neumorphicSunken(shape = RoundedCornerShape(8.dp))
                                    .padding(horizontal = 8.dp, vertical = 4.dp)
                            ) {
                                Text(
                                    text = selectedBranch.code,
                                    style = MaterialTheme.typography.labelSmall.copy(
                                        color = NeuPrimary,
                                        fontWeight = FontWeight.Bold
                                    )
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(16.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            NeuStatItem(label = "دروس مكتملة", value = "$completedCount")
                            NeuStatItem(label = "قيد المراجعة", value = "$inProgressCount")
                            NeuStatItem(label = "معدل الكويزات", value = "$avgScore%")
                        }

                        Spacer(modifier = Modifier.height(16.dp))

                        Text(
                            text = "التقدم العام في المنهاج السنوي (3AS) :",
                            style = MaterialTheme.typography.bodySmall.copy(
                                fontWeight = FontWeight.SemiBold,
                                color = NeuTextPrimary
                            )
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(12.dp)
                                .neumorphicSunken(shape = RoundedCornerShape(6.dp))
                        ) {
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth(fraction = 0.65f)
                                    .fillMaxHeight()
                                    .clip(RoundedCornerShape(6.dp))
                                    .background(NeuPrimary)
                            )
                        }

                        Spacer(modifier = Modifier.height(16.dp))

                        Box(
                            contentAlignment = Alignment.Center,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(44.dp)
                                .neumorphicExtruded(shape = RoundedCornerShape(12.dp), backgroundColor = NeuPrimary, elevation = 2.dp)
                                .clickable { onNavigateToAiTeacher(TeacherMode.REVISION) }
                        ) {
                            Text(
                                text = "طلب مراجعة شاملة مع الأستاذ الذكي",
                                fontWeight = FontWeight.Bold,
                                color = Color.White
                            )
                        }
                    }
                }
            }

            // Target Branches Info
            item {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .neumorphicExtruded(shape = RoundedCornerShape(20.dp), elevation = 4.dp)
                        .padding(18.dp)
                ) {
                    Column {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.School, contentDescription = null, tint = NeuPrimary)
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = "معلومات الشعبة : ${selectedBranch.arabicName}",
                                style = MaterialTheme.typography.titleSmall.copy(
                                    fontWeight = FontWeight.Bold,
                                    color = NeuTextPrimary
                                )
                            )
                        }
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = "• التسمية بالفرنسية : ${selectedBranch.frenchName}\n• معامل مادة الفرنسية في البكالوريا : ${selectedBranch.coefficientFrench}\n• البرنامج المعتمد : 3 مشاريع بيداغوجية أساسية مع التركيز على منهجية التقرير (Compte-Rendu)",
                            style = MaterialTheme.typography.bodySmall.copy(color = NeuTextSecondary),
                            lineHeight = 22.sp
                        )
                    }
                }
            }

            // Projects breakdown
            if (projects.isNotEmpty()) {
                item {
                    Text(
                        text = "تفاصيل تقدم المشاريع الدراسية (3AS)",
                        style = MaterialTheme.typography.titleSmall.copy(
                            fontWeight = FontWeight.Bold,
                            color = NeuTextPrimary
                        ),
                        modifier = Modifier.padding(top = 8.dp)
                    )
                }

                items(projects) { proj ->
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
                                    text = "المشروع ${proj.number} : ${proj.arabicTitle}",
                                    style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold),
                                    color = NeuTextPrimary
                                )
                                Box(
                                    modifier = Modifier
                                        .neumorphicSunken(shape = RoundedCornerShape(6.dp))
                                        .padding(horizontal = 6.dp, vertical = 2.dp)
                                ) {
                                    Text(
                                        text = proj.code,
                                        style = MaterialTheme.typography.labelSmall.copy(color = NeuPrimary, fontWeight = FontWeight.Bold)
                                    )
                                }
                            }
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = "${proj.units.sumOf { it.lessons.size }} دروس معتمدة • ${proj.theme}",
                                style = MaterialTheme.typography.bodySmall.copy(color = NeuTextSecondary)
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun NeuStatItem(label: String, value: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier
                .size(54.dp)
                .neumorphicSunken(shape = CircleShape)
        ) {
            Text(
                text = value,
                style = MaterialTheme.typography.titleMedium.copy(
                    fontWeight = FontWeight.Bold,
                    color = NeuPrimary
                )
            )
        }
        Spacer(modifier = Modifier.height(6.dp))
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall.copy(color = NeuTextSecondary)
        )
    }
}
