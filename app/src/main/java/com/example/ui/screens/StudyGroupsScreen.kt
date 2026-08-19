package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.Group
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.db.entities.GroupMessageEntity
import com.example.domain.models.StudyGroup
import com.example.ui.theme.*

@Composable
fun StudyGroupsScreen(
    groups: List<StudyGroup>,
    onSelectGroup: (StudyGroup) -> Unit
) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(NeuCanvas)
            .padding(horizontal = 20.dp)
            .testTag("screen_study_groups"),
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
                                imageVector = Icons.Default.Groups,
                                contentDescription = null,
                                tint = NeuPrimary,
                                modifier = Modifier.size(22.dp)
                            )
                        }
                        Spacer(modifier = Modifier.width(10.dp))
                        Text(
                            text = "مجموعات المذاكرة والتعاون لبكالوريا 3AS 🇩🇿",
                            style = MaterialTheme.typography.titleMedium.copy(
                                fontWeight = FontWeight.Bold,
                                color = NeuTextPrimary
                            )
                        )
                    }
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = "تبادل المناقشات والأسئلة مع تلاميذ الشعبة في كافة ولايات الوطن، مع تواجد دائم للأستاذ الذكي للإجابة والتوجيه.",
                        style = MaterialTheme.typography.bodySmall.copy(color = NeuTextSecondary),
                        lineHeight = 20.sp
                    )
                }
            }
        }

        items(groups) { group ->
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .neumorphicExtruded(shape = RoundedCornerShape(22.dp), elevation = 4.dp)
                    .clickable { onSelectGroup(group) }
                    .padding(16.dp)
                    .testTag("group_card_${group.id}")
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        contentAlignment = Alignment.Center,
                        modifier = Modifier
                            .size(50.dp)
                            .neumorphicSunken(shape = RoundedCornerShape(16.dp))
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.Group,
                            contentDescription = null,
                            tint = NeuPrimary
                        )
                    }

                    Spacer(modifier = Modifier.width(14.dp))

                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = group.arabicName,
                            style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                            color = NeuTextPrimary
                        )

                        Text(
                            text = group.name,
                            style = MaterialTheme.typography.labelSmall.copy(
                                color = NeuPrimary,
                                fontWeight = FontWeight.SemiBold
                            )
                        )

                        Spacer(modifier = Modifier.height(4.dp))

                        Text(
                            text = group.description,
                            style = MaterialTheme.typography.bodySmall.copy(color = NeuTextSecondary),
                            maxLines = 2
                        )

                        Spacer(modifier = Modifier.height(6.dp))

                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Box(
                                modifier = Modifier
                                    .neumorphicSunken(shape = RoundedCornerShape(6.dp))
                                    .padding(horizontal = 6.dp, vertical = 2.dp)
                            ) {
                                Text(
                                    text = "${group.activeMembersCount} مترشح نشط",
                                    style = MaterialTheme.typography.labelSmall.copy(
                                        color = NeuTextMuted,
                                        fontSize = 10.sp
                                    )
                                )
                            }

                            if (group.isTeacherAssisted) {
                                Box(
                                    modifier = Modifier
                                        .neumorphicExtruded(shape = RoundedCornerShape(6.dp), elevation = 1.dp)
                                        .padding(horizontal = 6.dp, vertical = 2.dp)
                                ) {
                                    Text(
                                        text = "الأستاذ الذكي متواجد",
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

                    Icon(
                        imageVector = Icons.Default.ChevronRight,
                        contentDescription = null,
                        tint = NeuTextMuted
                    )
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GroupChatScreen(
    group: StudyGroup,
    messages: List<GroupMessageEntity>,
    onBack: () -> Unit,
    onSendMessage: (String) -> Unit
) {
    var messageText by remember { mutableStateOf("") }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(
                            text = group.arabicName,
                            style = MaterialTheme.typography.titleMedium.copy(
                                fontWeight = FontWeight.Bold,
                                color = NeuTextPrimary
                            ),
                            maxLines = 1
                        )
                        Text(
                            text = "${group.activeMembersCount} عضو نشط • ${group.topicCategory}",
                            style = MaterialTheme.typography.bodySmall.copy(color = NeuPrimary)
                        )
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(imageVector = Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "رجوع")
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
                    .padding(horizontal = 16.dp, vertical = 10.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .neumorphicSunken(shape = RoundedCornerShape(20.dp))
                            .padding(horizontal = 14.dp, vertical = 10.dp)
                    ) {
                        if (messageText.isEmpty()) {
                            Text(
                                text = "اكتب رسالتك أو استفسارك للزملاء والأستاذ...",
                                style = MaterialTheme.typography.bodySmall.copy(color = NeuTextMuted)
                            )
                        }
                        BasicTextField(
                            value = messageText,
                            onValueChange = { messageText = it },
                            textStyle = TextStyle(color = NeuTextPrimary, fontSize = 14.sp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("input_group_message"),
                            maxLines = 3
                        )
                    }

                    Spacer(modifier = Modifier.width(10.dp))

                    Box(
                        contentAlignment = Alignment.Center,
                        modifier = Modifier
                            .size(44.dp)
                            .neumorphicExtruded(
                                shape = CircleShape,
                                backgroundColor = if (messageText.isNotBlank()) NeuPrimary else NeuSurface,
                                elevation = 3.dp
                            )
                            .clickable(enabled = messageText.isNotBlank()) {
                                if (messageText.isNotBlank()) {
                                    onSendMessage(messageText)
                                    messageText = ""
                                }
                            }
                            .testTag("btn_send_group_msg")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.Send,
                            contentDescription = "إرسال",
                            tint = if (messageText.isNotBlank()) Color.White else NeuTextMuted,
                            modifier = Modifier.size(18.dp)
                        )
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
            contentPadding = PaddingValues(top = 16.dp, bottom = 16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(messages) { msg ->
                val isProf = msg.isTeacher

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .neumorphicExtruded(
                            shape = RoundedCornerShape(20.dp),
                            backgroundColor = if (isProf) NeuSurface else NeuSurfaceSunken,
                            elevation = if (isProf) 4.dp else 2.dp
                        )
                        .padding(16.dp)
                ) {
                    Column {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Box(
                                    contentAlignment = Alignment.Center,
                                    modifier = Modifier
                                        .size(28.dp)
                                        .then(
                                            if (isProf) Modifier.neumorphicExtruded(shape = CircleShape, backgroundColor = NeuPrimary, elevation = 1.dp)
                                            else Modifier.neumorphicSunken(shape = CircleShape)
                                        )
                                ) {
                                    Text(
                                        text = msg.senderName.take(1),
                                        style = MaterialTheme.typography.labelSmall.copy(
                                            fontWeight = FontWeight.Bold,
                                            color = if (isProf) Color.White else NeuTextPrimary
                                        )
                                    )
                                }
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    text = msg.senderName,
                                    style = MaterialTheme.typography.labelMedium.copy(
                                        fontWeight = FontWeight.Bold,
                                        color = NeuTextPrimary
                                    )
                                )
                            }

                            Box(
                                modifier = Modifier
                                    .neumorphicSunken(shape = RoundedCornerShape(6.dp))
                                    .padding(horizontal = 6.dp, vertical = 2.dp)
                            ) {
                                Text(
                                    text = msg.senderRole,
                                    style = MaterialTheme.typography.labelSmall.copy(
                                        color = if (isProf) NeuPrimary else NeuTextMuted,
                                        fontSize = 10.sp
                                    )
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(8.dp))

                        Text(
                            text = msg.content,
                            style = MaterialTheme.typography.bodyMedium,
                            color = NeuTextPrimary,
                            lineHeight = 22.sp
                        )
                    }
                }
            }
        }
    }
}
