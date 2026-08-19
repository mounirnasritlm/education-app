package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.unit.LayoutDirection
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.domain.models.TeacherMode
import com.example.ui.components.*
import com.example.ui.screens.*
import com.example.ui.theme.MyApplicationTheme
import com.example.ui.theme.NeuCanvas
import com.example.ui.viewmodel.MainViewModel
import com.example.ui.viewmodel.MainViewModelFactory
import com.example.ui.viewmodel.ScreenDestination

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                BacTeacherApp()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BacTeacherApp() {
    val context = LocalContext.current
    val viewModel: MainViewModel = viewModel(factory = MainViewModelFactory(context))

    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val savedModules by viewModel.savedModules.collectAsStateWithLifecycle()
    val learningProgress by viewModel.learningProgress.collectAsStateWithLifecycle()
    val chatMessages by viewModel.chatMessages.collectAsStateWithLifecycle()

    var showBranchSheet by remember { mutableStateOf(false) }
    val snackbarHostState = remember { SnackbarHostState() }

    // Snackbar notifications
    LaunchedEffect(uiState.snackbarMessage) {
        uiState.snackbarMessage?.let { message ->
            snackbarHostState.showSnackbar(message)
            viewModel.clearSnackbar()
        }
    }

    // Branch selector modal bottom sheet
    if (showBranchSheet) {
        BranchSelectorSheet(
            currentBranch = uiState.selectedBranch,
            onBranchSelected = { viewModel.setSelectedBranch(it) },
            onDismiss = { showBranchSheet = false }
        )
    }

    val isTopLevelScreen = uiState.currentDestination is ScreenDestination.Home ||
            uiState.currentDestination is ScreenDestination.Curriculum ||
            uiState.currentDestination is ScreenDestination.AiTeacherChat ||
            uiState.currentDestination is ScreenDestination.Quizzes ||
            uiState.currentDestination is ScreenDestination.StudyGroups

    val layoutDirection = if (uiState.preferArabicExplanation) LayoutDirection.Rtl else LayoutDirection.Ltr

    CompositionLocalProvider(LocalLayoutDirection provides layoutDirection) {
        Scaffold(
            containerColor = NeuCanvas,
            snackbarHost = { SnackbarHost(snackbarHostState) },
            topBar = {
                if (isTopLevelScreen) {
                    AppTopBar(
                        currentBranch = uiState.selectedBranch,
                        preferArabic = uiState.preferArabicExplanation,
                        onBranchClick = { showBranchSheet = true },
                        onToggleLanguage = { viewModel.toggleLanguagePreference() },
                        onOfflineClick = { viewModel.navigateTo(ScreenDestination.OfflineModules) },
                        onProgressClick = { viewModel.navigateTo(ScreenDestination.LearningProgress) }
                    )
                }
            },
            bottomBar = {
                if (isTopLevelScreen) {
                    AppBottomNav(
                        currentDestination = uiState.currentDestination,
                        onNavigate = { viewModel.navigateTo(it) }
                    )
                }
            },
            modifier = Modifier.fillMaxSize()
        ) { innerPadding ->
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(if (isTopLevelScreen) innerPadding else PaddingValues())
            ) {
            when (val dest = uiState.currentDestination) {
                is ScreenDestination.Home -> {
                    val totalLessons = viewModel.projects.sumOf { it.units.sumOf { u -> u.lessons.size } }
                    HomeScreen(
                        selectedBranch = uiState.selectedBranch,
                        selectedSubject = uiState.selectedSubject,
                        preferArabic = uiState.preferArabicExplanation,
                        onNavigate = { viewModel.navigateTo(it) },
                        onSelectTeacherMode = { viewModel.setTeacherMode(it) },
                        onSelectLesson = { lesson ->
                            viewModel.setContextLesson(lesson)
                            viewModel.navigateTo(ScreenDestination.LessonDetail(lesson))
                        },
                        onSelectSubject = { viewModel.setSelectedSubject(it) },
                        onAskTeacherAboutSubject = { viewModel.askAiTeacherAboutSubject(it) },
                        savedModulesCount = savedModules.size,
                        completedLessonsCount = learningProgress.count { it.status == "mastered" || it.quizScorePercent >= 70 },
                        totalLessonsCount = totalLessons
                    )
                }

                is ScreenDestination.Curriculum -> {
                    CurriculumScreen(
                        projects = viewModel.projects,
                        savedModules = savedModules,
                        onLessonClick = { lesson ->
                            viewModel.setContextLesson(lesson)
                            viewModel.navigateTo(ScreenDestination.LessonDetail(lesson))
                        },
                        onToggleSaveOffline = { lesson ->
                            viewModel.toggleSaveLessonOffline(lesson)
                        }
                    )
                }

                is ScreenDestination.LessonDetail -> {
                    val isSaved = savedModules.any { it.moduleId == dest.lesson.id }
                    LessonDetailScreen(
                        lesson = dest.lesson,
                        isSavedOffline = isSaved,
                        onBack = { viewModel.navigateTo(ScreenDestination.Curriculum) },
                        onToggleSaveOffline = { viewModel.toggleSaveLessonOffline(dest.lesson) },
                        onAskAiTeacher = { mode ->
                            viewModel.setTeacherMode(mode)
                            viewModel.setContextLesson(dest.lesson)
                            viewModel.navigateTo(ScreenDestination.AiTeacherChat)
                            viewModel.sendPromptToTeacher("Explique-moi la leçon : ${dest.lesson.title}")
                        }
                    )
                }

                is ScreenDestination.AiTeacherChat -> {
                    AiTeacherChatScreen(
                        currentMode = uiState.currentTeacherMode,
                        selectedSubject = uiState.selectedSubject,
                        activeLesson = uiState.activeLessonForContext,
                        selectedBranch = uiState.selectedBranch,
                        preferArabic = uiState.preferArabicExplanation,
                        isThinking = uiState.isAiThinking,
                        chatMessages = chatMessages,
                        onModeChange = { viewModel.setTeacherMode(it) },
                        onSubjectChange = { viewModel.setSelectedSubject(it) },
                        onSendMessage = { viewModel.sendPromptToTeacher(it) },
                        onClearChat = { viewModel.clearChat() },
                        onClearActiveLesson = { viewModel.setContextLesson(null) }
                    )
                }

                is ScreenDestination.Quizzes -> {
                    QuizListScreen(
                        quizzes = viewModel.allQuizzes,
                        onStartQuiz = { quiz -> viewModel.startQuiz(quiz) }
                    )
                }

                is ScreenDestination.ActiveQuiz -> {
                    uiState.activeQuizSession?.let { session ->
                        ActiveQuizScreen(
                            sessionState = session,
                            onSelectOption = { viewModel.selectQuizOption(it) },
                            onSubmitAnswer = { viewModel.submitQuizAnswer() },
                            onNextQuestion = { viewModel.nextQuizQuestion() },
                            onBackToList = { viewModel.navigateTo(ScreenDestination.Quizzes) },
                            onAskTeacherAboutWeakness = { weakTopic ->
                                viewModel.setTeacherMode(TeacherMode.EXPLAIN)
                                viewModel.navigateTo(ScreenDestination.AiTeacherChat)
                                viewModel.sendPromptToTeacher("Je veux réviser et comprendre le concept suivant : $weakTopic")
                            }
                        )
                    }
                }

                is ScreenDestination.StudyGroups -> {
                    StudyGroupsScreen(
                        groups = viewModel.studyGroups,
                        onSelectGroup = { group -> viewModel.openStudyGroup(group) }
                    )
                }

                is ScreenDestination.StudyGroupChat -> {
                    val groupMessages by viewModel.getGroupMessagesFlow(dest.group.id)
                        .collectAsStateWithLifecycle(emptyList())
                    GroupChatScreen(
                        group = dest.group,
                        messages = groupMessages,
                        onBack = { viewModel.navigateTo(ScreenDestination.StudyGroups) },
                        onSendMessage = { text -> viewModel.postStudyGroupMessage(dest.group.id, text) }
                    )
                }

                is ScreenDestination.LearningProgress -> {
                    ProgressScreen(
                        projects = viewModel.projects,
                        progressList = learningProgress,
                        selectedBranch = uiState.selectedBranch,
                        onBack = { viewModel.navigateTo(ScreenDestination.Home) },
                        onNavigateToAiTeacher = { mode ->
                            viewModel.setTeacherMode(mode)
                            viewModel.navigateTo(ScreenDestination.AiTeacherChat)
                            viewModel.sendPromptToTeacher("Aide-moi à réviser la méthodologie complète pour le BAC de français 3AS.")
                        }
                    )
                }

                is ScreenDestination.OfflineModules -> {
                    OfflineModulesScreen(
                        savedModules = savedModules,
                        onBack = { viewModel.navigateTo(ScreenDestination.Home) },
                        onRemoveModule = { moduleId -> viewModel.removeSavedModule(moduleId) },
                        onBrowseCurriculum = { viewModel.navigateTo(ScreenDestination.Curriculum) }
                    )
                }

                is ScreenDestination.BacArchive -> {
                    BacArchiveScreen(
                        subjects = viewModel.bacArchiveSubjects,
                        onBack = { viewModel.navigateTo(ScreenDestination.Home) },
                        onAskTeacherAboutSubject = { prompt ->
                            viewModel.setTeacherMode(TeacherMode.PRACTICE)
                            viewModel.navigateTo(ScreenDestination.AiTeacherChat)
                            viewModel.sendPromptToTeacher(prompt)
                        }
                    )
                }

                is ScreenDestination.StudyPlanner -> {
                    val dailyTasks by viewModel.dailyTasks.collectAsStateWithLifecycle()
                    StudyPlannerScreen(
                        tasks = dailyTasks,
                        onToggleTask = { taskId -> viewModel.toggleDailyTask(taskId) },
                        onBack = { viewModel.navigateTo(ScreenDestination.Home) }
                    )
                }

                is ScreenDestination.Flashcards -> {
                    FlashcardsScreen(
                        decks = viewModel.flashcardDecks,
                        onBack = { viewModel.navigateTo(ScreenDestination.Home) }
                    )
                }

                is ScreenDestination.EddirasaLibrary -> {
                    val savedOfflineIds by viewModel.savedOfflineDocumentIds.collectAsStateWithLifecycle()
                    EddirasaLibraryScreen(
                        documents = viewModel.eddirasaDocuments,
                        savedOfflineIds = savedOfflineIds,
                        onSelectDocument = { doc -> viewModel.navigateTo(ScreenDestination.DocumentViewer(doc)) },
                        onToggleSaveOffline = { doc -> viewModel.toggleSaveDocumentOffline(doc) },
                        onAskTeacherAboutDoc = { doc -> viewModel.askAiTeacherAboutDocument(doc) },
                        onBack = { viewModel.navigateTo(ScreenDestination.Home) }
                    )
                }

                is ScreenDestination.DocumentViewer -> {
                    val savedOfflineIds by viewModel.savedOfflineDocumentIds.collectAsStateWithLifecycle()
                    val isSaved = savedOfflineIds.contains(dest.document.id)
                    DocumentViewerScreen(
                        document = dest.document,
                        isSavedOffline = isSaved,
                        onToggleSaveOffline = { doc -> viewModel.toggleSaveDocumentOffline(doc) },
                        onAskAiTeacher = { doc -> viewModel.askAiTeacherAboutDocument(doc) },
                        onBack = { viewModel.navigateTo(ScreenDestination.EddirasaLibrary) }
                    )
                }
            }
        }
    }
}
}
