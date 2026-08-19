package com.example.data.db.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "saved_modules")
data class SavedModuleEntity(
    @PrimaryKey val moduleId: String,
    val projectNumber: Int,
    val title: String,
    val arabicTitle: String,
    val summaryText: String,
    val fullContent: String,
    val eddirasaPdfUrl: String,
    val savedAtTimestamp: Long = System.currentTimeMillis(),
    val sizeKilobytes: Int = 180,
    val isDownloaded: Boolean = true
)

@Entity(tableName = "learning_progress")
data class LearningProgressEntity(
    @PrimaryKey val lessonId: String,
    val projectId: String,
    val status: String = "not_started", // not_started, learning, mastered
    val quizScorePercent: Int = 0,
    val attemptsCount: Int = 0,
    val weakPointsJson: String = "[]",
    val lastStudiedTimestamp: Long = System.currentTimeMillis()
)

@Entity(tableName = "quiz_attempts")
data class QuizAttemptEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val quizId: String,
    val quizTitle: String,
    val score: Int,
    val totalQuestions: Int,
    val percentage: Int,
    val timestamp: Long = System.currentTimeMillis()
)

@Entity(tableName = "chat_messages")
data class ChatMessageEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val conversationId: String = "default_3as",
    val sender: String, // "user" or "teacher"
    val mode: String,
    val text: String,
    val timestamp: Long = System.currentTimeMillis(),
    val sourceTitle: String? = null,
    val sourceUrl: String? = null,
    val sourcePage: Int? = null
)

@Entity(tableName = "group_messages")
data class GroupMessageEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val groupId: String,
    val senderName: String,
    val senderRole: String,
    val content: String,
    val timestamp: Long = System.currentTimeMillis(),
    val isTeacher: Boolean = false,
    val attachedResourceTitle: String? = null
)
