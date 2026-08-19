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
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.domain.models.DailyRevisionTask
import com.example.ui.theme.*
import kotlinx.coroutines.delay
import java.util.*
import java.util.concurrent.TimeUnit

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StudyPlannerScreen(
    tasks: List<DailyRevisionTask>,
    onToggleTask: (String) -> Unit,
    onBack: () -> Unit
) {
    // BAC Exam Countdown (Calculated relative to official June 2026 BAC date)
    var remainingDays by remember { mutableLongStateOf(294L) }
    var remainingHours by remember { mutableLongStateOf(14L) }
    var remainingMinutes by remember { mutableLongStateOf(35L) }
    var remainingSeconds by remember { mutableLongStateOf(50L) }

    LaunchedEffect(Unit) {
        val targetCalendar = Calendar.getInstance().apply {
            set(2027, Calendar.JUNE, 8, 8, 30, 0)
        }
        while (true) {
            val now = System.currentTimeMillis()
            val diff = (targetCalendar.timeInMillis - now).coerceAtLeast(0L)
            remainingDays = TimeUnit.MILLISECONDS.toDays(diff)
            remainingHours = TimeUnit.MILLISECONDS.toHours(diff) % 24
            remainingMinutes = TimeUnit.MILLISECONDS.toMinutes(diff) % 60
            remainingSeconds = TimeUnit.MILLISECONDS.toSeconds(diff) % 60
            delay(1000L)
        }
    }

    // Pomodoro Focus Timer State
    var isTimerRunning by remember { mutableStateOf(false) }
    var pomodoroSecondsLeft by remember { mutableIntStateOf(25 * 60) }
    var pomodoroCompletedCount by remember { mutableIntStateOf(0) }

    LaunchedEffect(isTimerRunning) {
        while (isTimerRunning && pomodoroSecondsLeft > 0) {
            delay(1000L)
            pomodoroSecondsLeft -= 1
            if (pomodoroSecondsLeft <= 0) {
                isTimerRunning = false
                pomodoroCompletedCount += 1
                pomodoroSecondsLeft = 25 * 60
            }
        }
    }

    val completedTasksCount = tasks.count { it.isCompleted }
    val progressFraction = if (tasks.isNotEmpty()) completedTasksCount.toFloat() / tasks.size else 0f

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "مخطط المذاكرة ومؤقت بومودورو 🇩🇿",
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
                .testTag("screen_study_planner"),
            contentPadding = PaddingValues(top = 14.dp, bottom = 96.dp),
            verticalArrangement = Arrangement.spacedBy(18.dp)
        ) {
            // 1. BAC Countdown Timer Card
            item {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .neumorphicExtruded(shape = RoundedCornerShape(26.dp), elevation = 6.dp)
                        .padding(20.dp)
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.fillMaxWidth()) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.Center
                        ) {
                            Icon(Icons.Default.HourglassTop, contentDescription = null, tint = NeuPrimary, modifier = Modifier.size(20.dp))
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = "العد التنازلي لانطلاق امتحانات بكالوريا 2026 🇩🇿",
                                style = MaterialTheme.typography.titleSmall.copy(
                                    fontWeight = FontWeight.Bold,
                                    color = NeuTextPrimary
                                )
                            )
                        }

                        Spacer(modifier = Modifier.height(16.dp))

                        Row(
                            horizontalArrangement = Arrangement.spacedBy(10.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            CountdownBlock(value = remainingDays.toString(), label = "يوم")
                            CountdownSeparator()
                            CountdownBlock(value = String.format("%02d", remainingHours), label = "ساعة")
                            CountdownSeparator()
                            CountdownBlock(value = String.format("%02d", remainingMinutes), label = "دقيقة")
                            CountdownSeparator()
                            CountdownBlock(value = String.format("%02d", remainingSeconds), label = "ثانية")
                        }

                        Spacer(modifier = Modifier.height(12.dp))

                        Text(
                            text = "« من طلب العلا سهر الليالي .. التوفيق حليفكم إن شاء الله »",
                            style = MaterialTheme.typography.labelSmall.copy(
                                color = NeuPrimary,
                                fontWeight = FontWeight.SemiBold
                            )
                        )
                    }
                }
            }

            // 2. Pomodoro Focus Session Card
            item {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .neumorphicExtruded(shape = RoundedCornerShape(24.dp), elevation = 5.dp)
                        .padding(20.dp)
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.fillMaxWidth()) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(Icons.Default.Timer, contentDescription = null, tint = NeuCoral, modifier = Modifier.size(20.dp))
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    text = "جلسة تركيز بومودورو (Pomodoro 25min)",
                                    style = MaterialTheme.typography.titleSmall.copy(
                                        fontWeight = FontWeight.Bold,
                                        color = NeuTextPrimary
                                    )
                                )
                            }
                            Box(
                                modifier = Modifier
                                    .neumorphicSunken(shape = RoundedCornerShape(8.dp))
                                    .padding(horizontal = 8.dp, vertical = 3.dp)
                            ) {
                                Text(
                                    text = "$pomodoroCompletedCount جلسات مكتملة",
                                    style = MaterialTheme.typography.labelSmall.copy(
                                        color = NeuPrimary,
                                        fontWeight = FontWeight.Bold
                                    )
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(18.dp))

                        // Big Sunken Neumorphic Clock
                        Box(
                            contentAlignment = Alignment.Center,
                            modifier = Modifier
                                .size(140.dp)
                                .neumorphicSunken(shape = CircleShape)
                        ) {
                            val minutes = pomodoroSecondsLeft / 60
                            val seconds = pomodoroSecondsLeft % 60
                            Text(
                                text = String.format("%02d:%02d", minutes, seconds),
                                style = MaterialTheme.typography.headlineMedium.copy(
                                    fontWeight = FontWeight.Bold,
                                    color = NeuTextPrimary,
                                    letterSpacing = 1.sp
                                )
                            )
                        }

                        Spacer(modifier = Modifier.height(18.dp))

                        Row(
                            horizontalArrangement = Arrangement.spacedBy(14.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Box(
                                contentAlignment = Alignment.Center,
                                modifier = Modifier
                                    .width(130.dp)
                                    .height(44.dp)
                                    .neumorphicExtruded(
                                        shape = RoundedCornerShape(14.dp),
                                        backgroundColor = if (isTimerRunning) NeuCoral else NeuPrimary,
                                        elevation = 3.dp
                                    )
                                    .clickable { isTimerRunning = !isTimerRunning }
                            ) {
                                Text(
                                    text = if (isTimerRunning) "إيقاف مؤقت" else "بدء التركيز",
                                    fontWeight = FontWeight.Bold,
                                    color = Color.White
                                )
                            }

                            Box(
                                contentAlignment = Alignment.Center,
                                modifier = Modifier
                                    .width(100.dp)
                                    .height(44.dp)
                                    .neumorphicExtruded(shape = RoundedCornerShape(14.dp), elevation = 2.dp)
                                    .clickable {
                                        isTimerRunning = false
                                        pomodoroSecondsLeft = 25 * 60
                                    }
                            ) {
                                Text(
                                    text = "إعادة ضبط",
                                    fontWeight = FontWeight.SemiBold,
                                    color = NeuTextSecondary
                                )
                            }
                        }
                    }
                }
            }

            // 3. Spaced-Repetition Daily Revision Tasks
            item {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = "مهام المراجعة التراكمية لليوم :",
                        style = MaterialTheme.typography.titleSmall.copy(
                            fontWeight = FontWeight.Bold,
                            color = NeuTextPrimary
                        )
                    )
                    Text(
                        text = "$completedTasksCount من ${tasks.size} مكتملة",
                        style = MaterialTheme.typography.labelSmall.copy(color = NeuPrimary, fontWeight = FontWeight.Bold)
                    )
                }
            }

            item {
                // Sunken Progress Groove
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(10.dp)
                        .neumorphicSunken(shape = RoundedCornerShape(5.dp))
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth(fraction = progressFraction.coerceIn(0.05f, 1f))
                            .fillMaxHeight()
                            .clip(RoundedCornerShape(5.dp))
                            .background(NeuPrimary)
                    )
                }
            }

            items(tasks) { task ->
                val isDone = task.isCompleted

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .then(
                            if (isDone) Modifier.neumorphicSunken(shape = RoundedCornerShape(18.dp))
                            else Modifier.neumorphicExtruded(shape = RoundedCornerShape(18.dp), elevation = 3.dp)
                        )
                        .clickable { onToggleTask(task.id) }
                        .padding(16.dp)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            contentAlignment = Alignment.Center,
                            modifier = Modifier
                                .size(34.dp)
                                .then(
                                    if (isDone) Modifier.neumorphicExtruded(shape = CircleShape, backgroundColor = NeuPrimary, elevation = 1.dp)
                                    else Modifier.neumorphicSunken(shape = CircleShape)
                                )
                        ) {
                            if (isDone) {
                                Icon(Icons.Default.Check, contentDescription = null, tint = Color.White, modifier = Modifier.size(18.dp))
                            }
                        }

                        Spacer(modifier = Modifier.width(12.dp))

                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = task.titleArabic,
                                style = MaterialTheme.typography.bodyMedium.copy(
                                    fontWeight = if (isDone) FontWeight.Normal else FontWeight.Bold,
                                    color = if (isDone) NeuTextMuted else NeuTextPrimary
                                )
                            )
                            Text(
                                text = "${task.titleFrench} • ~${task.estimatedMinutes} دقيقة",
                                style = MaterialTheme.typography.labelSmall.copy(
                                    color = if (isDone) NeuTextMuted else NeuPrimary
                                )
                            )
                        }

                        Box(
                            modifier = Modifier
                                .neumorphicSunken(shape = RoundedCornerShape(6.dp))
                                .padding(horizontal = 6.dp, vertical = 2.dp)
                        ) {
                            Text(
                                text = task.category,
                                style = MaterialTheme.typography.labelSmall.copy(
                                    color = NeuTextSecondary,
                                    fontSize = 10.sp
                                )
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun CountdownBlock(value: String, label: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier
                .size(60.dp)
                .neumorphicSunken(shape = RoundedCornerShape(14.dp))
        ) {
            Text(
                text = value,
                style = MaterialTheme.typography.titleLarge.copy(
                    fontWeight = FontWeight.Bold,
                    color = NeuPrimary
                )
            )
        }
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall.copy(
                fontWeight = FontWeight.SemiBold,
                color = NeuTextSecondary
            )
        )
    }
}

@Composable
private fun CountdownSeparator() {
    Text(
        text = ":",
        style = MaterialTheme.typography.titleMedium.copy(
            fontWeight = FontWeight.Bold,
            color = NeuTextMuted
        ),
        modifier = Modifier.padding(bottom = 18.dp)
    )
}
