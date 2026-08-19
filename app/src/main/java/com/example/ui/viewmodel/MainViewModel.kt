package com.example.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.db.entities.ChatMessageEntity
import com.example.data.db.entities.GroupMessageEntity
import com.example.data.db.entities.LearningProgressEntity
import com.example.data.db.entities.SavedModuleEntity
import com.example.data.repository.BacRepository
import com.example.data.repository.StudyGroupRepository
import com.example.data.repository.TeacherResponse
import com.example.data.eddirasa.BacArchiveAndStudyDataset
import com.example.data.eddirasa.EddirasaPortalDataset
import com.example.domain.models.*
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

sealed class ScreenDestination {
    object Home : ScreenDestination()
    object Curriculum : ScreenDestination()
    data class LessonDetail(val lesson: Lesson) : ScreenDestination()
    object AiTeacherChat : ScreenDestination()
    object Quizzes : ScreenDestination()
    data class ActiveQuiz(val quiz: Quiz) : ScreenDestination()
    object StudyGroups : ScreenDestination()
    data class StudyGroupChat(val group: StudyGroup) : ScreenDestination()
    object LearningProgress : ScreenDestination()
    object OfflineModules : ScreenDestination()
    object BacArchive : ScreenDestination()
    object StudyPlanner : ScreenDestination()
    object Flashcards : ScreenDestination()
    object EddirasaLibrary : ScreenDestination()
    data class DocumentViewer(val document: EddirasaDocument) : ScreenDestination()
}

data class UiState(
    val currentDestination: ScreenDestination = ScreenDestination.Home,
    val selectedBranch: Branch = Branch.SCIENTIFIC,
    val selectedSubject: BacSubjectId = BacSubjectId.FRENCH,
    val preferArabicExplanation: Boolean = true,
    val currentTeacherMode: TeacherMode = TeacherMode.TEACH,
    val activeLessonForContext: Lesson? = null,
    val isAiThinking: Boolean = false,
    val lastTeacherResponse: TeacherResponse? = null,
    val activeQuizSession: QuizSessionState? = null,
    val activeStudyGroup: StudyGroup? = null,
    val userStudentName: String = "مترشح بكالوريا 2026",
    val snackbarMessage: String? = null
)

class MainViewModel(
    private val bacRepository: BacRepository,
    private val studyGroupRepository: StudyGroupRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(UiState())
    val uiState: StateFlow<UiState> = _uiState.asStateFlow()

    val savedModules: StateFlow<List<SavedModuleEntity>> = bacRepository.savedModules
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val learningProgress: StateFlow<List<LearningProgressEntity>> = bacRepository.learningProgress
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val chatMessages: StateFlow<List<ChatMessageEntity>> = bacRepository.chatMessages
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val projects: List<BacProject> = bacRepository.projects
    val allQuizzes: List<Quiz> = bacRepository.quizzes
    val studyGroups: List<StudyGroup> = studyGroupRepository.groups
    val bacArchiveSubjects: List<BacArchiveSubject> = BacArchiveAndStudyDataset.bacArchiveSubjects
    val flashcardDecks: List<FlashcardDeck> = BacArchiveAndStudyDataset.flashcardDecks
    val eddirasaDocuments: List<EddirasaDocument> = EddirasaPortalDataset.allDocuments

    private val _savedOfflineDocumentIds = MutableStateFlow<Set<String>>(setOf("eddirasa_exam_t1_01", "eddirasa_lesson_01"))
    val savedOfflineDocumentIds: StateFlow<Set<String>> = _savedOfflineDocumentIds.asStateFlow()

    private val _dailyTasks = MutableStateFlow(BacArchiveAndStudyDataset.initialDailyTasks)
    val dailyTasks: StateFlow<List<DailyRevisionTask>> = _dailyTasks.asStateFlow()

    fun toggleDailyTask(taskId: String) {
        _dailyTasks.update { list ->
            list.map { if (it.id == taskId) it.copy(isCompleted = !it.isCompleted) else it }
        }
    }

    fun toggleSaveDocumentOffline(document: EddirasaDocument) {
        viewModelScope.launch {
            val currentlySaved = _savedOfflineDocumentIds.value.contains(document.id)
            if (currentlySaved) {
                _savedOfflineDocumentIds.update { it - document.id }
                bacRepository.removeOfflineModule(document.id)
                _uiState.update { it.copy(snackbarMessage = "تمت إزالة الوثيقة من الذاكرة المحلية") }
            } else {
                _savedOfflineDocumentIds.update { it + document.id }
                bacRepository.saveEddirasaDocumentForOffline(document)
                _uiState.update { it.copy(snackbarMessage = "تم حفظ الوثيقة بنجاح للمراجعة بدون إنترنت 📥") }
            }
        }
    }

    fun askAiTeacherAboutDocument(document: EddirasaDocument) {
        setTeacherMode(TeacherMode.TEACH)
        navigateTo(ScreenDestination.AiTeacherChat)
        val prompt = "أريد مراجعة وتحليل وثيقة موقع eddirasa.com: « ${document.titleFrench} » (${document.titleArabic}). اشرح لي أهم الأفكار، الأسئلة المتوقعة وكيفية صياغة الإجابة النموذجية."
        sendPromptToTeacher(prompt)
    }

    init {
        // Initialize default study group messages if needed
        viewModelScope.launch {
            studyGroups.firstOrNull()?.let {
                studyGroupRepository.populateInitialMessagesIfEmpty(it.id)
            }
        }
    }

    fun navigateTo(destination: ScreenDestination) {
        _uiState.update { it.copy(currentDestination = destination) }
    }

    fun setSelectedBranch(branch: Branch) {
        _uiState.update { it.copy(selectedBranch = branch) }
    }

    fun setSelectedSubject(subject: BacSubjectId) {
        _uiState.update { it.copy(selectedSubject = subject) }
    }

    fun askAiTeacherAboutSubject(subject: BacSubjectId) {
        setSelectedSubject(subject)
        setTeacherMode(TeacherMode.TEACH)
        navigateTo(ScreenDestination.AiTeacherChat)
        val prompt = "مرحباً يا أستاذ! أريد مراجعة والتحضير لمادة « ${subject.arabicName} » (${subject.frenchName}) لبكالوريا 2026. ما هي أهم الوحدات المقررة ومنهجية نيل العلامة الكاملة؟"
        sendPromptToTeacher(prompt)
    }

    fun toggleLanguagePreference() {
        _uiState.update { it.copy(preferArabicExplanation = !it.preferArabicExplanation) }
    }

    fun setTeacherMode(mode: TeacherMode) {
        _uiState.update { it.copy(currentTeacherMode = mode) }
    }

    fun setContextLesson(lesson: Lesson?) {
        _uiState.update { it.copy(activeLessonForContext = lesson) }
    }

    fun clearSnackbar() {
        _uiState.update { it.copy(snackbarMessage = null) }
    }

    // AI Teacher Message Handling
    fun sendPromptToTeacher(prompt: String) {
        if (prompt.isBlank()) return

        val state = _uiState.value
        _uiState.update { it.copy(isAiThinking = true) }

        viewModelScope.launch {
            try {
                val response = bacRepository.askTeacher(
                    prompt = prompt,
                    mode = state.currentTeacherMode,
                    branch = state.selectedBranch,
                    selectedLesson = state.activeLessonForContext,
                    preferArabic = state.preferArabicExplanation,
                    subject = state.selectedSubject
                )
                _uiState.update {
                    it.copy(
                        isAiThinking = false,
                        lastTeacherResponse = response
                    )
                }

                // If a lesson was studied, mark it in learning progress
                state.activeLessonForContext?.let { lesson ->
                    bacRepository.updateLessonProgress(
                        lessonId = lesson.id,
                        projectId = lesson.projectId,
                        status = "learning"
                    )
                }
            } catch (e: Exception) {
                _uiState.update {
                    it.copy(
                        isAiThinking = false,
                        snackbarMessage = "Erreur de connexion : ${e.message}"
                    )
                }
            }
        }
    }

    // Offline Module Management
    fun toggleSaveLessonOffline(lesson: Lesson) {
        viewModelScope.launch {
            val isSaved = bacRepository.isModuleSaved(lesson.id)
            if (isSaved) {
                bacRepository.removeOfflineModule(lesson.id)
                _uiState.update { it.copy(snackbarMessage = "Module retiré du mode hors-ligne") }
            } else {
                bacRepository.saveModuleForOfflineStudy(lesson)
                _uiState.update { it.copy(snackbarMessage = "Module sauvegardé pour étude hors-ligne !") }
            }
        }
    }

    fun removeSavedModule(moduleId: String) {
        viewModelScope.launch {
            bacRepository.removeOfflineModule(moduleId)
            _uiState.update { it.copy(snackbarMessage = "Module supprimé de la mémoire locale") }
        }
    }

    // Quiz Management
    fun startQuiz(quiz: Quiz) {
        _uiState.update {
            it.copy(
                currentDestination = ScreenDestination.ActiveQuiz(quiz),
                activeQuizSession = QuizSessionState(quiz = quiz)
            )
        }
    }

    fun selectQuizOption(optionIndex: Int) {
        val session = _uiState.value.activeQuizSession ?: return
        if (session.isAnswerSubmitted) return

        _uiState.update {
            it.copy(
                activeQuizSession = session.copy(selectedOptionIndex = optionIndex)
            )
        }
    }

    fun submitQuizAnswer() {
        val session = _uiState.value.activeQuizSession ?: return
        val selected = session.selectedOptionIndex ?: return
        val currentQ = session.quiz.questions[session.currentQuestionIndex]

        val isCorrect = selected == currentQ.correctOptionIndex
        val updatedAnswers = session.userAnswers + (session.currentQuestionIndex to selected)
        val newScore = if (isCorrect) session.score + 1 else session.score

        val updatedWeakPoints = if (!isCorrect) {
            session.weakPoints + currentQ.topic
        } else session.weakPoints

        val updatedStrongPoints = if (isCorrect) {
            session.strongPoints + currentQ.topic
        } else session.strongPoints

        _uiState.update {
            it.copy(
                activeQuizSession = session.copy(
                    isAnswerSubmitted = true,
                    userAnswers = updatedAnswers,
                    score = newScore,
                    weakPoints = updatedWeakPoints,
                    strongPoints = updatedStrongPoints
                )
            )
        }
    }

    fun nextQuizQuestion() {
        val session = _uiState.value.activeQuizSession ?: return
        val nextIndex = session.currentQuestionIndex + 1

        if (nextIndex < session.quiz.questions.size) {
            _uiState.update {
                it.copy(
                    activeQuizSession = session.copy(
                        currentQuestionIndex = nextIndex,
                        selectedOptionIndex = null,
                        isAnswerSubmitted = false
                    )
                )
            }
        } else {
            // Quiz completed
            val total = session.quiz.questions.size
            val finalScore = session.score
            viewModelScope.launch {
                bacRepository.recordQuizAttempt(session.quiz, finalScore, total)
            }

            _uiState.update {
                it.copy(
                    activeQuizSession = session.copy(
                        isCompleted = true,
                        isAnswerSubmitted = true
                    )
                )
            }
        }
    }

    // Study Groups
    fun openStudyGroup(group: StudyGroup) {
        viewModelScope.launch {
            studyGroupRepository.populateInitialMessagesIfEmpty(group.id)
        }
        _uiState.update {
            it.copy(
                activeStudyGroup = group,
                currentDestination = ScreenDestination.StudyGroupChat(group)
            )
        }
    }

    fun getGroupMessagesFlow(groupId: String): Flow<List<GroupMessageEntity>> {
        return studyGroupRepository.getGroupMessages(groupId)
    }

    fun postStudyGroupMessage(groupId: String, messageText: String) {
        if (messageText.isBlank()) return
        val sender = _uiState.value.userStudentName

        viewModelScope.launch {
            studyGroupRepository.postMessage(groupId, sender, messageText, isTeacher = false)

            // If question has 'prof' or 'bac' or 'aide', simulate teacher response
            if (messageText.lowercase().contains("prof") || messageText.contains("?") || messageText.lowercase().contains("bac")) {
                kotlinx.coroutines.delay(1200)
                studyGroupRepository.postMessage(
                    groupId = groupId,
                    senderName = "Professeur IA (Eddirasa)",
                    content = "Bien noté ! Pour cette question, consultez la fiche méthode sur le compte-rendu ou posez-moi la question directement dans l'onglet Professeur IA.",
                    isTeacher = true
                )
            }
        }
    }

    fun clearChat() {
        viewModelScope.launch {
            bacRepository.clearChatHistory()
        }
    }
}
