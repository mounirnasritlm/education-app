package com.example.ui.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.*
import com.example.ui.viewmodel.ScreenDestination

@Composable
fun AppBottomNav(
    currentDestination: ScreenDestination,
    onNavigate: (ScreenDestination) -> Unit
) {
    val isHome = currentDestination is ScreenDestination.Home
    val isCurriculum = currentDestination is ScreenDestination.Curriculum || currentDestination is ScreenDestination.LessonDetail
    val isAiChat = currentDestination is ScreenDestination.AiTeacherChat
    val isQuiz = currentDestination is ScreenDestination.Quizzes || currentDestination is ScreenDestination.ActiveQuiz
    val isGroups = currentDestination is ScreenDestination.StudyGroups || currentDestination is ScreenDestination.StudyGroupChat

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .acrylicCard(
                shape = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp),
                elevation = 8.dp,
                backgroundColor = AcrylicGlassWhite
            )
            .navigationBarsPadding()
            .padding(horizontal = 8.dp, vertical = 8.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceAround,
            verticalAlignment = Alignment.CenterVertically
        ) {
            AcrylicNavItem(
                label = "الرئيسية",
                iconFilled = Icons.Filled.Home,
                iconOutlined = Icons.Outlined.Home,
                isSelected = isHome,
                testTag = "nav_item_home",
                onClick = { onNavigate(ScreenDestination.Home) }
            )

            AcrylicNavItem(
                label = "البرنامج",
                iconFilled = Icons.Filled.MenuBook,
                iconOutlined = Icons.Outlined.MenuBook,
                isSelected = isCurriculum,
                testTag = "nav_item_curriculum",
                onClick = { onNavigate(ScreenDestination.Curriculum) }
            )

            AcrylicNavItem(
                label = "أستاذ BAC",
                iconFilled = Icons.Filled.Psychology,
                iconOutlined = Icons.Outlined.Psychology,
                isSelected = isAiChat,
                testTag = "nav_item_ai_teacher",
                onClick = { onNavigate(ScreenDestination.AiTeacherChat) }
            )

            AcrylicNavItem(
                label = "الكويزات",
                iconFilled = Icons.Filled.Quiz,
                iconOutlined = Icons.Outlined.Quiz,
                isSelected = isQuiz,
                testTag = "nav_item_quiz",
                onClick = { onNavigate(ScreenDestination.Quizzes) }
            )

            AcrylicNavItem(
                label = "المجموعات",
                iconFilled = Icons.Filled.Groups,
                iconOutlined = Icons.Outlined.Groups,
                isSelected = isGroups,
                testTag = "nav_item_groups",
                onClick = { onNavigate(ScreenDestination.StudyGroups) }
            )
        }
    }
}

@Composable
private fun AcrylicNavItem(
    label: String,
    iconFilled: ImageVector,
    iconOutlined: ImageVector,
    isSelected: Boolean,
    testTag: String,
    onClick: () -> Unit
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .clickable { onClick() }
            .padding(horizontal = 4.dp, vertical = 2.dp)
            .testTag(testTag)
    ) {
        Box(
            contentAlignment = Alignment.Center,
            modifier = if (isSelected) {
                Modifier
                    .acrylicButton(shape = RoundedCornerShape(14.dp), color = AcrylicEmerald, elevation = 2.dp)
                    .padding(horizontal = 14.dp, vertical = 6.dp)
            } else {
                Modifier.padding(horizontal = 14.dp, vertical = 6.dp)
            }
        ) {
            Icon(
                imageVector = if (isSelected) iconFilled else iconOutlined,
                contentDescription = label,
                tint = if (isSelected) Color.White else AcrylicTextMuted,
                modifier = Modifier.size(22.dp)
            )
        }

        Spacer(modifier = Modifier.height(2.dp))

        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall.copy(
                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                color = if (isSelected) AcrylicEmeraldDark else AcrylicTextMuted,
                fontSize = 11.sp
            )
        )
    }
}
