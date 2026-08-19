package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.selection.SelectionContainer
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.DeleteOutline
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.db.entities.ChatMessageEntity
import com.example.data.repository.SourceCitation
import com.example.domain.models.BacSubjectId
import com.example.domain.models.Branch
import com.example.domain.models.Lesson
import com.example.domain.models.TeacherMode
import com.example.ui.components.ModeSelectorChips
import com.example.ui.components.SourceCitationCard
import com.example.ui.components.MarkdownFormattedText
import com.example.ui.theme.*

fun isMainlyArabic(text: String): Boolean {
    val arabicCount = text.count { it in '\u0600'..'\u06FF' || it in '\u0750'..'\u077F' }
    val latinCount = text.count { it in 'a'..'z' || it in 'A'..'Z' || it in 'À'..'ÿ' }
    return arabicCount >= latinCount
}

@Composable
fun AiTeacherChatScreen(
    currentMode: TeacherMode,
    selectedSubject: BacSubjectId = BacSubjectId.FRENCH,
    activeLesson: Lesson?,
    selectedBranch: Branch,
    preferArabic: Boolean,
    isThinking: Boolean,
    chatMessages: List<ChatMessageEntity>,
    onModeChange: (TeacherMode) -> Unit,
    onSubjectChange: (BacSubjectId) -> Unit = {},
    onSendMessage: (String) -> Unit,
    onClearChat: () -> Unit,
    onClearActiveLesson: () -> Unit
) {
    var inputText by remember { mutableStateOf("") }
    val listState = rememberLazyListState()
    var lastKnownMessageCount by remember { mutableIntStateOf(0) }

    // Smart Scroll: Scroll to the START/TOP of the new AI Teacher response
    LaunchedEffect(chatMessages.size, isThinking) {
        if (chatMessages.size > lastKnownMessageCount) {
            val lastMsgIndex = chatMessages.size - 1
            if (lastMsgIndex >= 0) {
                // If it's a teacher response, scroll to the top of that message (scrollOffset = 0)
                listState.animateScrollToItem(index = lastMsgIndex, scrollOffset = 0)
            }
            lastKnownMessageCount = chatMessages.size
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(AcrylicBackgroundBrush)
            .testTag("screen_ai_teacher_chat")
    ) {
        // Top Acrylic Subject Selector Row (باقي المواد)
        LazyRow(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 14.dp, vertical = 6.dp),
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            items(BacSubjectId.entries.toList()) { subj ->
                val isSelected = subj == selectedSubject
                Box(
                    modifier = Modifier
                        .then(
                            if (isSelected) Modifier.acrylicButton(shape = RoundedCornerShape(12.dp), color = AcrylicEmeraldDark, elevation = 2.dp)
                            else Modifier.acrylicCard(shape = RoundedCornerShape(12.dp), elevation = 1.dp, backgroundColor = Color(0xF2FFFFFF))
                        )
                        .clickable { onSubjectChange(subj) }
                        .padding(horizontal = 12.dp, vertical = 6.dp)
                ) {
                    Text(
                        text = subj.arabicName,
                        style = MaterialTheme.typography.labelSmall.copy(
                            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                            color = if (isSelected) Color.White else AcrylicTextPrimary,
                            fontSize = 11.sp
                        )
                    )
                }
            }
        }

        // Top Acrylic Glass Mode Selector
        ModeSelectorChips(
            selectedMode = currentMode,
            onModeSelected = onModeChange,
            modifier = Modifier.padding(vertical = 4.dp)
        )

        // Active Lesson Context Banner (Acrylic Glass)
        if (activeLesson != null) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 18.dp, vertical = 4.dp)
                    .acrylicCard(elevation = 2.dp, backgroundColor = AcrylicGlassWhite)
                    .padding(horizontal = 14.dp, vertical = 8.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.weight(1f)
                    ) {
                        Icon(
                            imageVector = Icons.Default.MenuBook,
                            contentDescription = null,
                            tint = AcrylicEmerald,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "الدرس النشط : ${activeLesson.arabicTitle} (${activeLesson.title})",
                            style = MaterialTheme.typography.labelMedium.copy(
                                fontWeight = FontWeight.Bold,
                                color = AcrylicTextPrimary
                            ),
                            maxLines = 1
                        )
                    }
                    IconButton(
                        onClick = onClearActiveLesson,
                        modifier = Modifier.size(24.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Close,
                            contentDescription = "إلغاء التحديد",
                            tint = AcrylicTextMuted,
                            modifier = Modifier.size(16.dp)
                        )
                    }
                }
            }
        }

        // Messages List (Acrylic Floating Canvas)
        LazyColumn(
            state = listState,
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .padding(horizontal = 18.dp),
            contentPadding = PaddingValues(top = 8.dp, bottom = 16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // Welcome teacher message if chat is empty
            if (chatMessages.isEmpty()) {
                item {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 8.dp)
                            .acrylicCard(elevation = 5.dp)
                            .padding(20.dp)
                    ) {
                        Column {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Box(
                                    contentAlignment = Alignment.Center,
                                    modifier = Modifier
                                        .size(46.dp)
                                        .acrylicSunken(shape = CircleShape, backgroundColor = AcrylicEmeraldSoft)
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.Psychology,
                                        contentDescription = null,
                                        tint = AcrylicEmeraldDark,
                                        modifier = Modifier.size(26.dp)
                                    )
                                }
                                Spacer(modifier = Modifier.width(12.dp))
                                Column {
                                    Text(
                                        text = "الأستاذ الذكي لمادة الفرنسية 3AS 🇩🇿",
                                        style = MaterialTheme.typography.titleSmall.copy(
                                            fontWeight = FontWeight.Bold,
                                            color = AcrylicTextPrimary
                                        )
                                    )
                                    Text(
                                        text = "الشعبة : ${selectedBranch.arabicName} (مناهج eddirasa.com الرسمية)",
                                        style = MaterialTheme.typography.labelSmall.copy(color = AcrylicEmerald)
                                    )
                                }
                            }

                            Spacer(modifier = Modifier.height(14.dp))

                            Text(
                                text = """
                                    مرحباً بك! أستاذك الذكي جاهز لمساعدتك في اجتياز بكالوريا 2026 بأعلى الدرجات.
                                    
                                    أنا متصل بوثائق وفروض موقع الدراسة الجزائري eddirasa.com ومستعد لـ:
                                    • تصحيح وشرح فروض الفصول الثلاثة والامتحانات التجريبية
                                    • كتابة وتدقيق التقرير الموضوعي والنقدي (Le Compte-Rendu)
                                    • تدريبك على حل أسئلة البكالوريا السابقة مع السلم الوزاري
                                    • الإجابة بالعربية أو بالفرنسية حسب اختيارك
                                """.trimIndent(),
                                style = MaterialTheme.typography.bodyMedium,
                                color = AcrylicTextPrimary,
                                lineHeight = 22.sp
                            )
                        }
                    }
                }
            }

            // Message Items with Auto-Detected Text Direction
            itemsIndexed(chatMessages) { index, message ->
                val isUser = message.sender == "user"
                val isArabic = isMainlyArabic(message.text)

                Column(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = if (isUser) Alignment.End else Alignment.Start
                ) {
                    Text(
                        text = if (isUser) "أنت (التلميذ)" else "الأستاذ الذكي (Eddirasa 3AS)",
                        style = MaterialTheme.typography.labelSmall.copy(
                            fontWeight = FontWeight.Bold,
                            color = if (isUser) AcrylicEmeraldDark else AcrylicIndigo
                        ),
                        modifier = Modifier.padding(bottom = 3.dp, start = 6.dp, end = 6.dp)
                    )

                    Box(
                        modifier = Modifier
                            .widthIn(max = 330.dp)
                            .then(
                                if (isUser) {
                                    Modifier.acrylicButton(
                                        shape = RoundedCornerShape(topStart = 20.dp, topEnd = 20.dp, bottomStart = 20.dp, bottomEnd = 4.dp),
                                        color = AcrylicEmeraldDark,
                                        elevation = 3.dp
                                    )
                                } else {
                                    Modifier.acrylicCard(
                                        shape = RoundedCornerShape(topStart = 20.dp, topEnd = 20.dp, bottomStart = 4.dp, bottomEnd = 20.dp),
                                        elevation = 4.dp,
                                        backgroundColor = AcrylicGlassWhite
                                    )
                                }
                            )
                            .padding(16.dp)
                    ) {
                        Column {
                            // Text Direction Provider (RTL for Arabic, LTR for French) & Clean Markdown Formatter
                            SelectionContainer {
                                MarkdownFormattedText(
                                    markdownText = message.text,
                                    baseColor = if (isUser) Color.White else AcrylicTextPrimary,
                                    baseFontSize = 14.sp,
                                    lineHeight = 23.sp,
                                    modifier = Modifier.fillMaxWidth()
                                )
                            }

                            // Source Citation from eddirasa.com
                            if (!message.sourceTitle.isNullOrBlank() && !isUser) {
                                Spacer(modifier = Modifier.height(10.dp))
                                SourceCitationCard(
                                    citation = SourceCitation(
                                        title = message.sourceTitle,
                                        url = message.sourceUrl ?: "https://eddirasa.com/en/ens-sec/3as/french-language/",
                                        pageNumber = message.sourcePage ?: 1
                                    )
                                )
                            }
                        }
                    }
                }
            }

            // Thinking Indicator
            if (isThinking) {
                item {
                    Box(
                        modifier = Modifier
                            .acrylicCard(elevation = 2.dp, shape = RoundedCornerShape(16.dp))
                            .padding(horizontal = 16.dp, vertical = 10.dp)
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            CircularProgressIndicator(
                                modifier = Modifier.size(18.dp),
                                color = AcrylicEmerald,
                                strokeWidth = 2.dp
                            )
                            Spacer(modifier = Modifier.width(10.dp))
                            Text(
                                text = "الأستاذ الذكي يحلل الوثائق ومصادر eddirasa.com...",
                                style = MaterialTheme.typography.bodySmall.copy(color = AcrylicTextSecondary)
                            )
                        }
                    }
                }
            }
        }

        // Acrylic Quick Suggestion Pills
        LazyRow(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 18.dp, vertical = 6.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            item {
                Box(
                    modifier = Modifier
                        .acrylicSunken(shape = RoundedCornerShape(12.dp), backgroundColor = AcrylicGlassWhite)
                        .clickable {
                            inputText = "اشرح لي باختصار منهجية التقرير الموضوعي (Compte-Rendu Objectif)."
                            onSendMessage(inputText)
                            inputText = ""
                        }
                        .padding(horizontal = 12.dp, vertical = 6.dp)
                ) {
                    Text("منهجية Compte-Rendu", color = AcrylicTextPrimary, fontSize = 11.sp, fontWeight = FontWeight.SemiBold)
                }
            }
            item {
                Box(
                    modifier = Modifier
                        .acrylicSunken(shape = RoundedCornerShape(12.dp), backgroundColor = AcrylicGlassWhite)
                        .clickable {
                            inputText = "ما هي أهم الروابط المنطقية للتعبير عن التعارض والتنازل (Opposition / Concession) ؟"
                            onSendMessage(inputText)
                            inputText = ""
                        }
                        .padding(horizontal = 12.dp, vertical = 6.dp)
                ) {
                    Text("الروابط المنطقية", color = AcrylicTextPrimary, fontSize = 11.sp, fontWeight = FontWeight.SemiBold)
                }
            }
            item {
                Box(
                    modifier = Modifier
                        .acrylicSunken(shape = RoundedCornerShape(12.dp), backgroundColor = AcrylicGlassWhite)
                        .clickable {
                            inputText = "كيف أفرق بين النص التاريخي والنص الحجاجي في أسئلة البكالوريا ؟"
                            onSendMessage(inputText)
                            inputText = ""
                        }
                        .padding(horizontal = 12.dp, vertical = 6.dp)
                ) {
                    Text("أنواع النصوص 3AS", color = AcrylicTextPrimary, fontSize = 11.sp, fontWeight = FontWeight.SemiBold)
                }
            }
        }

        // Acrylic Frosted Input Bar
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 18.dp, vertical = 8.dp)
                .acrylicCard(elevation = 6.dp, shape = RoundedCornerShape(26.dp), backgroundColor = Color.White)
                .padding(horizontal = 14.dp, vertical = 6.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                IconButton(
                    onClick = onClearChat,
                    modifier = Modifier.size(36.dp)
                ) {
                    Icon(
                        imageVector = Icons.Outlined.DeleteOutline,
                        contentDescription = "مسح المحادثة",
                        tint = AcrylicTextMuted,
                        modifier = Modifier.size(20.dp)
                    )
                }

                // Input Field (Auto-detects typed direction)
                val inputIsArabic = isMainlyArabic(inputText)
                CompositionLocalProvider(
                    LocalLayoutDirection provides if (inputIsArabic) LayoutDirection.Rtl else LayoutDirection.Ltr
                ) {
                    BasicTextField(
                        value = inputText,
                        onValueChange = { inputText = it },
                        textStyle = TextStyle(
                            color = AcrylicTextPrimary,
                            fontSize = 14.sp,
                            textAlign = if (inputIsArabic) TextAlign.Right else TextAlign.Left
                        ),
                        cursorBrush = SolidColor(AcrylicEmerald),
                        modifier = Modifier
                            .weight(1f)
                            .padding(horizontal = 8.dp, vertical = 10.dp)
                            .testTag("input_ai_chat"),
                        decorationBox = { innerTextField ->
                            if (inputText.isEmpty()) {
                                Text(
                                    text = if (preferArabic) "اسأل أستاذك الذكي بالعربية أو الفرنسية..." else "Posez votre question à l'enseignant...",
                                    style = MaterialTheme.typography.bodyMedium.copy(color = AcrylicTextMuted),
                                    textAlign = if (preferArabic) TextAlign.Right else TextAlign.Left
                                )
                            }
                            innerTextField()
                        }
                    )
                }

                // Send Button (Glowing Acrylic Emerald)
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier
                        .size(42.dp)
                        .acrylicButton(shape = CircleShape, color = AcrylicEmerald, elevation = 2.dp)
                        .clickable(enabled = inputText.isNotBlank() && !isThinking) {
                            if (inputText.isNotBlank()) {
                                onSendMessage(inputText)
                                inputText = ""
                            }
                        }
                        .testTag("btn_send_message")
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.Send,
                        contentDescription = "إرسال",
                        tint = Color.White,
                        modifier = Modifier.size(18.dp)
                    )
                }
            }
        }
    }
}
