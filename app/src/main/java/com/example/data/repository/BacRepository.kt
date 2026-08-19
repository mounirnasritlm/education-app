package com.example.data.repository

import com.example.data.db.AppDatabase
import com.example.data.db.entities.*
import com.example.data.eddirasa.EddirasaDataset
import com.example.domain.models.*
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class BacRepository(
    private val database: AppDatabase,
    private val aiTeacherProvider: AiTeacherProvider = GeminiAiTeacherProvider()
) {
    // Curriculum & Resources
    val projects: List<BacProject> = EddirasaDataset.curriculumProjects
    val allResources: List<EddirasaResource> = EddirasaDataset.eddirasaResources
    val quizzes: List<Quiz> = EddirasaDataset.sampleQuizzes

    // Room DB Flows
    val savedModules: Flow<List<SavedModuleEntity>> = database.savedModuleDao().getAllSavedModules()
    val learningProgress: Flow<List<LearningProgressEntity>> = database.learningProgressDao().getAllProgress()
    val quizAttempts: Flow<List<QuizAttemptEntity>> = database.quizAttemptDao().getAllAttempts()
    val chatMessages: Flow<List<ChatMessageEntity>> = database.chatDao().getAllChatMessages()

    // Offline Module Saving
    suspend fun saveModuleForOfflineStudy(lesson: Lesson) {
        val entity = SavedModuleEntity(
            moduleId = lesson.id,
            projectNumber = when {
                lesson.projectId.contains("1") -> 1
                lesson.projectId.contains("2") -> 2
                else -> 3
            },
            title = lesson.title,
            arabicTitle = lesson.arabicTitle,
            summaryText = lesson.summaryContent,
            fullContent = lesson.comprehensiveCourseContent,
            eddirasaPdfUrl = lesson.relatedResources.firstOrNull()?.sourceUrl
                ?: "https://eddirasa.com/ens-sec/3as/francais/",
            savedAtTimestamp = System.currentTimeMillis(),
            sizeKilobytes = 150 + (lesson.title.length * 2),
            isDownloaded = true
        )
        database.savedModuleDao().insertModule(entity)
    }

    suspend fun saveEddirasaDocumentForOffline(document: EddirasaDocument) {
        val entity = SavedModuleEntity(
            moduleId = document.id,
            projectNumber = when (document.trimester) {
                1 -> 1
                2 -> 2
                3 -> 3
                else -> 1
            },
            title = document.titleFrench,
            arabicTitle = document.titleArabic,
            summaryText = document.keySummaryPoints.joinToString(" • "),
            fullContent = document.fullTextContent,
            eddirasaPdfUrl = document.pdfUrl,
            savedAtTimestamp = System.currentTimeMillis(),
            sizeKilobytes = document.pageCount * 220,
            isDownloaded = true
        )
        database.savedModuleDao().insertModule(entity)
    }

    suspend fun removeOfflineModule(moduleId: String) {
        database.savedModuleDao().deleteModule(moduleId)
    }

    suspend fun isModuleSaved(moduleId: String): Boolean {
        return database.savedModuleDao().getModuleById(moduleId) != null
    }

    // Learning Progress Updates
    suspend fun updateLessonProgress(lessonId: String, projectId: String, status: String, quizScore: Int = 0) {
        val existing = database.learningProgressDao().getProgressForLesson(lessonId)
        val attempts = (existing?.attemptsCount ?: 0) + 1
        val maxScore = maxOf(existing?.quizScorePercent ?: 0, quizScore)

        val updated = LearningProgressEntity(
            lessonId = lessonId,
            projectId = projectId,
            status = status,
            quizScorePercent = maxScore,
            attemptsCount = attempts,
            lastStudiedTimestamp = System.currentTimeMillis()
        )
        database.learningProgressDao().insertOrUpdateProgress(updated)
    }

    // Quiz Recording
    suspend fun recordQuizAttempt(quiz: Quiz, score: Int, total: Int) {
        val percentage = if (total > 0) (score * 100) / total else 0
        database.quizAttemptDao().recordAttempt(
            QuizAttemptEntity(
                quizId = quiz.id,
                quizTitle = quiz.title,
                score = score,
                totalQuestions = total,
                percentage = percentage,
                timestamp = System.currentTimeMillis()
            )
        )
    }

    // AI Teacher Interactions
    suspend fun askTeacher(
        prompt: String,
        mode: TeacherMode,
        branch: Branch,
        selectedLesson: Lesson? = null,
        preferArabic: Boolean = false,
        subject: BacSubjectId = BacSubjectId.FRENCH
    ): TeacherResponse {
        // Save user message to chat DB
        database.chatDao().insertMessage(
            ChatMessageEntity(
                sender = "user",
                mode = mode.code,
                text = prompt,
                timestamp = System.currentTimeMillis()
            )
        )

        // Generate response
        val response = aiTeacherProvider.getResponse(prompt, mode, branch, selectedLesson, preferArabic, subject)

        // Save teacher response to chat DB
        database.chatDao().insertMessage(
            ChatMessageEntity(
                sender = "teacher",
                mode = mode.code,
                text = response.answer,
                timestamp = System.currentTimeMillis(),
                sourceTitle = response.sources.firstOrNull()?.title,
                sourceUrl = response.sources.firstOrNull()?.url,
                sourcePage = response.sources.firstOrNull()?.pageNumber
            )
        )

        return response
    }

    suspend fun clearChatHistory() {
        database.chatDao().clearHistory()
    }
}
