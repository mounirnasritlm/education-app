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
import androidx.compose.material.icons.outlined.Timer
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
import com.example.domain.models.Quiz
import com.example.domain.models.QuizSessionState
import com.example.ui.theme.*

@Composable
fun QuizListScreen(
    quizzes: List<Quiz>,
    onStartQuiz: (Quiz) -> Unit
) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(NeuCanvas)
            .padding(horizontal = 20.dp)
            .testTag("screen_quiz_list"),
        contentPadding = PaddingValues(top = 16.dp, bottom = 96.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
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
                            contentAlignment = Alignment.Center,
                            modifier = Modifier
                                .size(40.dp)
                                .neumorphicSunken(shape = CircleShape)
                        ) {
                            Icon(
                                imageVector = Icons.Default.EmojiEvents,
                                contentDescription = null,
                                tint = NeuGold,
                                modifier = Modifier.size(22.dp)
                            )
                        }
                        Spacer(modifier = Modifier.width(10.dp))
                        Text(
                            text = "التقييم الذاتي والتشخيص الرسمي للبكالوريا",
                            style = MaterialTheme.typography.titleMedium.copy(
                                fontWeight = FontWeight.Bold,
                                color = NeuTextPrimary
                            )
                        )
                    }
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = "أسئلة تفاعلية مستخرجة من مواضيع البكالوريا الجزائرية الرسمية مع تحليل فوري للنقاط القوية والثغرات المعرفية.",
                        style = MaterialTheme.typography.bodySmall.copy(color = NeuTextSecondary),
                        lineHeight = 20.sp
                    )
                }
            }
        }

        items(quizzes) { quiz ->
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .neumorphicExtruded(shape = RoundedCornerShape(22.dp), elevation = 4.dp)
                    .clickable { onStartQuiz(quiz) }
                    .padding(18.dp)
                    .testTag("quiz_item_${quiz.id}")
            ) {
                Column {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Box(
                            modifier = Modifier
                                .neumorphicSunken(shape = RoundedCornerShape(8.dp))
                                .padding(horizontal = 8.dp, vertical = 3.dp)
                        ) {
                            Text(
                                text = "المشروع ${quiz.projectNumber} (Projet ${quiz.projectNumber})",
                                style = MaterialTheme.typography.labelSmall.copy(
                                    fontWeight = FontWeight.Bold,
                                    color = NeuPrimary
                                )
                            )
                        }

                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Outlined.Timer,
                                contentDescription = null,
                                tint = NeuTextMuted,
                                modifier = Modifier.size(14.dp)
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(
                                text = "~${quiz.estimatedMinutes} دقيقة",
                                style = MaterialTheme.typography.labelSmall.copy(color = NeuTextMuted)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = quiz.arabicTitle,
                        style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                        color = NeuTextPrimary
                    )

                    Text(
                        text = quiz.title,
                        style = MaterialTheme.typography.bodySmall.copy(
                            color = NeuPrimary,
                            fontWeight = FontWeight.SemiBold
                        )
                    )

                    Spacer(modifier = Modifier.height(4.dp))

                    Text(
                        text = quiz.description,
                        style = MaterialTheme.typography.bodySmall.copy(color = NeuTextSecondary)
                    )

                    Spacer(modifier = Modifier.height(14.dp))

                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = "${quiz.questions.size} أسئلة باختيارات متعددة",
                            style = MaterialTheme.typography.labelSmall.copy(color = NeuTextMuted)
                        )

                        Box(
                            contentAlignment = Alignment.Center,
                            modifier = Modifier
                                .neumorphicExtruded(
                                    shape = RoundedCornerShape(12.dp),
                                    backgroundColor = NeuPrimary,
                                    elevation = 2.dp
                                )
                                .clickable { onStartQuiz(quiz) }
                                .padding(horizontal = 16.dp, vertical = 8.dp)
                        ) {
                            Text(
                                text = "بدء الاختبار",
                                style = MaterialTheme.typography.labelMedium.copy(
                                    fontWeight = FontWeight.Bold,
                                    color = Color.White
                                )
                            )
                        }
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ActiveQuizScreen(
    sessionState: QuizSessionState,
    onSelectOption: (Int) -> Unit,
    onSubmitAnswer: () -> Unit,
    onNextQuestion: () -> Unit,
    onBackToList: () -> Unit,
    onAskTeacherAboutWeakness: (String) -> Unit
) {
    val quiz = sessionState.quiz

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = quiz.arabicTitle.ifBlank { quiz.title },
                        style = MaterialTheme.typography.titleMedium.copy(
                            fontWeight = FontWeight.Bold,
                            color = NeuTextPrimary
                        ),
                        maxLines = 1
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onBackToList) {
                        Icon(imageVector = Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "رجوع")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = NeuSurface)
            )
        }
    ) { padding ->
        if (sessionState.isCompleted) {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                .padding(padding)
                .background(NeuCanvas)
                .padding(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                item {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .neumorphicExtruded(shape = RoundedCornerShape(26.dp), elevation = 6.dp)
                            .padding(24.dp)
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.fillMaxWidth()) {
                            Box(
                                contentAlignment = Alignment.Center,
                                modifier = Modifier
                                    .size(72.dp)
                                    .neumorphicSunken(shape = CircleShape)
                            ) {
                                Icon(
                                    imageVector = if (sessionState.score >= quiz.questions.size / 2) Icons.Default.CheckCircle else Icons.Default.EmojiEvents,
                                    contentDescription = null,
                                    tint = if (sessionState.score >= quiz.questions.size / 2) NeuPrimary else NeuCoral,
                                    modifier = Modifier.size(36.dp)
                                )
                            }

                            Spacer(modifier = Modifier.height(14.dp))

                            Text(
                                text = "النتيجة النهائية : ${sessionState.score} من ${quiz.questions.size}",
                                style = MaterialTheme.typography.titleLarge.copy(
                                    fontWeight = FontWeight.Bold,
                                    color = NeuTextPrimary
                                )
                            )

                            val percentage = (sessionState.score * 100) / quiz.questions.size
                            Text(
                                text = "نسبة الإجابات الصحيحة : $percentage%",
                                style = MaterialTheme.typography.bodyMedium.copy(
                                    fontWeight = FontWeight.SemiBold,
                                    color = if (percentage >= 70) NeuPrimary else NeuGold
                                )
                            )
                        }
                    }
                }

                if (sessionState.strongPoints.isNotEmpty()) {
                    item {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .neumorphicExtruded(shape = RoundedCornerShape(20.dp), elevation = 4.dp)
                                .padding(18.dp)
                        ) {
                            Column {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(Icons.Default.Check, contentDescription = null, tint = NeuPrimary)
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text(
                                        text = "المفاهيم المتقنة بنجاح :",
                                        style = MaterialTheme.typography.titleSmall.copy(
                                            fontWeight = FontWeight.Bold,
                                            color = NeuTextPrimary
                                        )
                                    )
                                }
                                sessionState.strongPoints.distinct().forEach { strong ->
                                    Text(
                                        text = "• $strong",
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = NeuPrimaryDark,
                                        modifier = Modifier.padding(top = 4.dp, start = 8.dp)
                                    )
                                }
                            }
                        }
                    }
                }

                if (sessionState.weakPoints.isNotEmpty()) {
                    item {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .neumorphicExtruded(shape = RoundedCornerShape(20.dp), elevation = 4.dp)
                                .padding(18.dp)
                        ) {
                            Column {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(Icons.Default.Warning, contentDescription = null, tint = NeuGold)
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text(
                                        text = "نقاط تحتاج للمراجعة (توجيهات الأستاذ الذكي) :",
                                        style = MaterialTheme.typography.titleSmall.copy(
                                            fontWeight = FontWeight.Bold,
                                            color = NeuTextPrimary
                                        )
                                    )
                                }
                                sessionState.weakPoints.distinct().forEach { weak ->
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(top = 8.dp)
                                    ) {
                                        Text(
                                            text = "• $weak",
                                            style = MaterialTheme.typography.bodyMedium,
                                            color = NeuTextPrimary,
                                            modifier = Modifier.weight(1f)
                                        )
                                        Box(
                                            contentAlignment = Alignment.Center,
                                            modifier = Modifier
                                                .neumorphicExtruded(shape = RoundedCornerShape(8.dp), elevation = 1.dp)
                                                .clickable { onAskTeacherAboutWeakness(weak) }
                                                .padding(horizontal = 10.dp, vertical = 4.dp)
                                        ) {
                                            Text("مراجعة", color = NeuPrimary, fontWeight = FontWeight.Bold, fontSize = 12.sp)
                                        }
                                    }
                                }
                            }
                        }
                    }
                }

                item {
                    Box(
                        contentAlignment = Alignment.Center,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(50.dp)
                            .neumorphicExtruded(shape = RoundedCornerShape(16.dp), backgroundColor = NeuPrimary, elevation = 4.dp)
                            .clickable { onBackToList() }
                    ) {
                        Text("العودة إلى قائمة الكويزات", fontWeight = FontWeight.Bold, color = Color.White)
                    }
                }
            }
        } else {
            val currentQuestion = quiz.questions[sessionState.currentQuestionIndex]

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .background(NeuCanvas)
                    .padding(20.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = "السؤال ${sessionState.currentQuestionIndex + 1} من ${quiz.questions.size}",
                        style = MaterialTheme.typography.labelMedium.copy(
                            fontWeight = FontWeight.Bold,
                            color = NeuPrimary
                        )
                    )
                    Text(
                        text = currentQuestion.topic,
                        style = MaterialTheme.typography.labelSmall.copy(color = NeuTextMuted)
                    )
                }

                Spacer(modifier = Modifier.height(8.dp))

                val progress = (sessionState.currentQuestionIndex + 1).toFloat() / quiz.questions.size
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(10.dp)
                        .neumorphicSunken(shape = RoundedCornerShape(5.dp))
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth(fraction = progress)
                            .fillMaxHeight()
                            .clip(RoundedCornerShape(5.dp))
                            .background(NeuPrimary)
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))

                LazyColumn(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    item {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .neumorphicExtruded(shape = RoundedCornerShape(22.dp), elevation = 4.dp)
                                .padding(18.dp)
                        ) {
                            Column {
                                Text(
                                    text = currentQuestion.questionText,
                                    style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                                    color = NeuTextPrimary,
                                    lineHeight = 22.sp
                                )

                                currentQuestion.questionArabic?.let { arabic ->
                                    Spacer(modifier = Modifier.height(6.dp))
                                    Text(
                                        text = arabic,
                                        style = MaterialTheme.typography.bodySmall.copy(color = NeuPrimary),
                                        lineHeight = 20.sp
                                    )
                                }
                            }
                        }
                    }

                    items(currentQuestion.options.size) { index ->
                        val optionText = currentQuestion.options[index]
                        val isSelected = sessionState.selectedOptionIndex == index
                        val isCorrect = index == currentQuestion.correctOptionIndex

                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .then(
                                    when {
                                        sessionState.isAnswerSubmitted && isCorrect -> Modifier.neumorphicExtruded(
                                            shape = RoundedCornerShape(16.dp),
                                            backgroundColor = NeuPrimarySoft,
                                            elevation = 2.dp
                                        )
                                        sessionState.isAnswerSubmitted && isSelected && !isCorrect -> Modifier.neumorphicExtruded(
                                            shape = RoundedCornerShape(16.dp),
                                            backgroundColor = NeuCoralSoft,
                                            elevation = 2.dp
                                        )
                                        isSelected -> Modifier.neumorphicSunken(shape = RoundedCornerShape(16.dp))
                                        else -> Modifier.neumorphicExtruded(shape = RoundedCornerShape(16.dp), elevation = 3.dp)
                                    }
                                )
                                .clickable(enabled = !sessionState.isAnswerSubmitted) {
                                    onSelectOption(index)
                                }
                                .padding(14.dp)
                                .testTag("quiz_option_$index")
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Box(
                                    contentAlignment = Alignment.Center,
                                    modifier = Modifier
                                        .size(30.dp)
                                        .then(
                                            if (isSelected) Modifier.neumorphicExtruded(shape = CircleShape, backgroundColor = NeuPrimary, elevation = 2.dp)
                                            else Modifier.neumorphicSunken(shape = CircleShape)
                                        )
                                ) {
                                    Text(
                                        text = ('A' + index).toString(),
                                        style = MaterialTheme.typography.labelSmall.copy(
                                            fontWeight = FontWeight.Bold,
                                            color = if (isSelected) Color.White else NeuTextPrimary
                                        )
                                    )
                                }

                                Spacer(modifier = Modifier.width(12.dp))

                                Text(
                                    text = optionText,
                                    style = MaterialTheme.typography.bodyMedium.copy(
                                        fontWeight = if (isSelected) FontWeight.SemiBold else FontWeight.Normal
                                    ),
                                    color = NeuTextPrimary,
                                    modifier = Modifier.weight(1f)
                                )

                                if (sessionState.isAnswerSubmitted) {
                                    if (isCorrect) {
                                        Icon(Icons.Default.CheckCircle, contentDescription = null, tint = NeuPrimary)
                                    } else if (isSelected) {
                                        Icon(Icons.Default.Cancel, contentDescription = null, tint = NeuCoral)
                                    }
                                }
                            }
                        }
                    }

                    if (sessionState.isAnswerSubmitted) {
                        item {
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(top = 4.dp)
                                    .neumorphicSunken(shape = RoundedCornerShape(18.dp))
                                    .padding(16.dp)
                            ) {
                                Column {
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Icon(
                                            imageVector = Icons.Default.Lightbulb,
                                            contentDescription = null,
                                            tint = NeuGold,
                                            modifier = Modifier.size(18.dp)
                                        )
                                        Spacer(modifier = Modifier.width(6.dp))
                                        Text(
                                            text = "الشرح البيداغوجي وفق سلم التنقيط الوزاري :",
                                            style = MaterialTheme.typography.labelMedium.copy(
                                                fontWeight = FontWeight.Bold,
                                                color = NeuTextPrimary
                                            )
                                        )
                                    }
                                    Spacer(modifier = Modifier.height(6.dp))
                                    Text(
                                        text = currentQuestion.explanation,
                                        style = MaterialTheme.typography.bodySmall.copy(color = NeuTextPrimary),
                                        lineHeight = 20.sp
                                    )
                                    currentQuestion.explanationArabic?.let { ar ->
                                        Spacer(modifier = Modifier.height(4.dp))
                                        Text(
                                            text = ar,
                                            style = MaterialTheme.typography.bodySmall.copy(color = NeuPrimary),
                                            lineHeight = 20.sp
                                        )
                                    }
                                }
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(10.dp))
                if (!sessionState.isAnswerSubmitted) {
                    Box(
                        contentAlignment = Alignment.Center,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(48.dp)
                            .then(
                                if (sessionState.selectedOptionIndex != null) {
                                    Modifier.neumorphicExtruded(shape = RoundedCornerShape(14.dp), backgroundColor = NeuPrimary, elevation = 4.dp)
                                } else {
                                    Modifier.neumorphicSunken(shape = RoundedCornerShape(14.dp))
                                }
                            )
                            .clickable(enabled = sessionState.selectedOptionIndex != null) { onSubmitAnswer() }
                            .testTag("btn_submit_quiz_answer")
                    ) {
                        Text(
                            text = "تأكيد الإجابة",
                            fontWeight = FontWeight.Bold,
                            color = if (sessionState.selectedOptionIndex != null) Color.White else NeuTextMuted
                        )
                    }
                } else {
                    Box(
                        contentAlignment = Alignment.Center,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(48.dp)
                            .neumorphicExtruded(shape = RoundedCornerShape(14.dp), backgroundColor = NeuPrimary, elevation = 4.dp)
                            .clickable { onNextQuestion() }
                            .testTag("btn_next_quiz_question")
                    ) {
                        Text(
                            text = if (sessionState.currentQuestionIndex + 1 < quiz.questions.size) "السؤال الموالي" else "عرض نتيجة الاختبار",
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                    }
                }
            }
        }
    }
}
