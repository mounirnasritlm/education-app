package com.example.domain.models

data class StudyGroup(
    val id: String,
    val name: String,
    val arabicName: String,
    val branchCode: String,
    val description: String,
    val memberCount: Int,
    val activeTopic: String,
    val iconEmoji: String = "📚",
    val activeMembersCount: Int = memberCount,
    val isTeacherAssisted: Boolean = true,
    val topicCategory: String = "Français 3AS"
)

data class GroupMessage(
    val id: String,
    val groupId: String,
    val senderName: String,
    val senderRole: String, // "Élève 3AS", "Major de promo", "Professeur IA", "Modérateur"
    val content: String,
    val timestamp: Long,
    val isTeacher: Boolean = false,
    val attachedResourceTitle: String? = null
)
