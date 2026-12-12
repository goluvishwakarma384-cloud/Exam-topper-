package com.example.ui

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Insights
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import androidx.credentials.CredentialManager
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.core.AppPreferences
import com.example.core.authStateFlow
import com.example.core.signOutUser
import com.example.data.model.DifficultyLevel
import com.example.data.model.ThemeMode
import com.example.data.repository.AiTutorRepository
import com.example.data.repository.ExamPrepRepository
import com.example.data.repository.SupabaseMcqRepository
import com.example.ui.screens.AdminPanelScreen
import com.example.ui.screens.AiTutorScreen
import com.example.ui.screens.AuthScreen
import com.example.ui.screens.BookmarksScreen
import com.example.ui.screens.ChapterDetailScreen
import com.example.ui.screens.DiagramDetailScreen
import com.example.ui.screens.FlashcardsScreen
import com.example.ui.screens.HomeDashboardScreen
import com.example.ui.screens.InteractivePracticeRunnerScreen
import com.example.ui.screens.MockResultScreen
import com.example.ui.screens.MockTestRunnerScreen
import com.example.ui.screens.MockTestSetupScreen
import com.example.ui.screens.PdfNotesScreen
import com.example.ui.screens.PracticeHubScreen
import com.example.ui.screens.ProgressAndTimetableScreen
import com.example.ui.screens.PyqPapersScreen
import com.example.ui.screens.SubjectChaptersScreen
import com.example.ui.screens.SyllabusSubjectsScreen
import com.example.ui.screens.TopicDetailScreen
import com.example.ui.screens.WrongAnswerNotebookScreen
import com.example.ui.theme.ExamPrepTheme
import com.example.viewmodel.AiTutorViewModel
import com.example.viewmodel.ExamPrepViewModel
import com.google.firebase.Firebase
import com.google.firebase.auth.auth

private data class TopNavDestination(
    val route: String,
    val label: String,
    val icon: ImageVector,
    val testTag: String
)

private val TOP_NAV_DESTINATIONS = listOf(
    TopNavDestination("home", "Home", Icons.Filled.Home, "nav_home"),
    TopNavDestination("syllabus", "Syllabus", Icons.AutoMirrored.Filled.MenuBook, "nav_syllabus"),
    TopNavDestination("practice", "Practice", Icons.Filled.Quiz, "nav_practice"),
    TopNavDestination("ai_tutor", "AI Tutor", Icons.Filled.AutoAwesome, "nav_ai_tutor"),
    TopNavDestination("progress", "Progress", Icons.Filled.Insights, "nav_progress")
)

private val TOP_NAV_ROUTES = TOP_NAV_DESTINATIONS.map { it.route }.toSet()

@Composable
fun ExamPrepRoot() {
    val context = LocalContext.current
    val appPreferences = remember(context) { AppPreferences(context.applicationContext) }
    val themeMode by appPreferences.themeModeFlow.collectAsStateWithLifecycle(initialValue = ThemeMode.LIGHT)
    val darkTheme = when (themeMode) {
        ThemeMode.LIGHT -> false
        ThemeMode.DARK -> true
        ThemeMode.SYSTEM -> isSystemInDarkTheme()
    }

    val currentUser by remember { Firebase.auth.authStateFlow() }
        .collectAsStateWithLifecycle(initialValue = Firebase.auth.currentUser)

    ExamPrepTheme(darkTheme = darkTheme) {
        val user = currentUser
        if (user == null) {
            AuthScreen(onAuthSuccess = { /* authStateFlow automatically transitions to shell */ })
        } else {
            key(user.uid) {
                AuthenticatedExamPrepShell(
                    userId = user.uid,
                    appPreferences = appPreferences
                )
            }
        }
    }
}

@Composable
private fun AuthenticatedExamPrepShell(
    userId: String,
    appPreferences: AppPreferences
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val credentialManager = remember(context) { CredentialManager.create(context) }

    val supabaseMcqRepository = remember(context) { SupabaseMcqRepository(context.applicationContext) }
    val aiTutorRepository = remember { AiTutorRepository() }

    val viewModel: ExamPrepViewModel = viewModel(
        key = userId,
        factory = viewModelFactory {
            initializer {
                ExamPrepViewModel(
                    repository = ExamPrepRepository(context.applicationContext),
                    preferences = appPreferences,
                    currentUserId = userId,
                    supabaseMcqRepository = supabaseMcqRepository,
                    aiTutorRepository = aiTutorRepository
                )
            }
        }
    )
    val aiViewModel: AiTutorViewModel = viewModel(
        key = "ai_$userId",
        factory = viewModelFactory {
            initializer {
                AiTutorViewModel(
                    preferences = appPreferences,
                    supabaseMcqRepository = supabaseMcqRepository,
                    userId = userId,
                    aiRepository = aiTutorRepository
                )
            }
        }
    )

    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route ?: "home"
    val showTopNavChrome = currentRoute in TOP_NAV_ROUTES

    val snackbarHostState = remember { SnackbarHostState() }
    val statusMessage by viewModel.statusMessage.collectAsStateWithLifecycle()

    LaunchedEffect(statusMessage) {
        statusMessage?.let { msg ->
            snackbarHostState.showSnackbar(msg)
            viewModel.clearStatusMessage()
        }
    }

    var pendingAiPrompt by remember { mutableStateOf<String?>(null) }
    var pendingAiMcqRequest by remember { mutableStateOf<Pair<String, String>?>(null) }

    val userProfile by viewModel.userProfile.collectAsStateWithLifecycle()
    val isAdmin by viewModel.isAdmin.collectAsStateWithLifecycle()
    val languageMode by viewModel.languageMode.collectAsStateWithLifecycle()
    val themeMode by viewModel.themeMode.collectAsStateWithLifecycle()
    val subjects by viewModel.allSubjects.collectAsStateWithLifecycle()
    val chapters by viewModel.allChapters.collectAsStateWithLifecycle()
    val questions by viewModel.allQuestions.collectAsStateWithLifecycle()
    val flashcards by viewModel.allFlashcards.collectAsStateWithLifecycle()
    val diagrams by viewModel.allDiagrams.collectAsStateWithLifecycle()
    val testAttempts by viewModel.testAttempts.collectAsStateWithLifecycle()
    val wrongAnswers by viewModel.wrongAnswers.collectAsStateWithLifecycle()
    val timetableSlots by viewModel.timetableSlots.collectAsStateWithLifecycle()
    val adminUsers by viewModel.adminUsers.collectAsStateWithLifecycle()

    fun navigateTopTab(route: String) {
        navController.navigate(route) {
            popUpTo(navController.graph.findStartDestination().id) {
                saveState = true
            }
            launchSingleTop = true
            restoreState = true
        }
    }

    fun navigateSmart(route: String) {
        if (route in TOP_NAV_ROUTES) {
            navigateTopTab(route)
        } else {
            navController.navigate(route) {
                launchSingleTop = true
            }
        }
    }

    fun openAiWithPrompt(prompt: String) {
        pendingAiPrompt = prompt
        navigateTopTab("ai_tutor")
    }

    fun openAiWithMcqGen(subjectId: String, chapterTitle: String) {
        pendingAiMcqRequest = subjectId to chapterTitle
        navigateTopTab("ai_tutor")
    }

    val onSignOut: () -> Unit = {
        signOutUser(credentialManager = credentialManager, scope = scope)
    }

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val useNavRail = maxWidth >= 600.dp

        Scaffold(
            contentWindowInsets = WindowInsets.safeDrawing,
            snackbarHost = { SnackbarHost(snackbarHostState) },
            bottomBar = {
                if (showTopNavChrome && !useNavRail) {
                    NavigationBar {
                        TOP_NAV_DESTINATIONS.forEach { dest ->
                            NavigationBarItem(
                                selected = currentRoute == dest.route,
                                onClick = { navigateTopTab(dest.route) },
                                icon = { Icon(dest.icon, contentDescription = dest.label) },
                                label = { Text(dest.label) },
                                modifier = Modifier.testTag(dest.testTag)
                            )
                        }
                    }
                }
            }
        ) { innerPadding ->
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            ) {
                if (showTopNavChrome && useNavRail) {
                    NavigationRail {
                        TOP_NAV_DESTINATIONS.forEach { dest ->
                            NavigationRailItem(
                                selected = currentRoute == dest.route,
                                onClick = { navigateTopTab(dest.route) },
                                icon = { Icon(dest.icon, contentDescription = dest.label) },
                                label = { Text(dest.label) },
                                modifier = Modifier.testTag(dest.testTag)
                            )
                        }
                    }
                }

                NavHost(
                    navController = navController,
                    startDestination = "home",
                    modifier = Modifier.weight(1f)
                ) {
                    composable("home") {
                        HomeDashboardScreen(
                            viewModel = viewModel,
                            onNavigate = { navigateSmart(it) },
                            onSignOut = onSignOut
                        )
                    }

                    composable("syllabus") {
                        SyllabusSubjectsScreen(
                            viewModel = viewModel,
                            onOpenSubject = { subjectId ->
                                navController.navigate("subject/$subjectId")
                            },
                            onOpenChapter = { chapterId ->
                                navController.navigate("chapter/$chapterId")
                            },
                            onOpenTopic = { chapterId, topicId ->
                                navController.navigate("topic/$chapterId/$topicId")
                            }
                        )
                    }

                    composable(
                        route = "subject/{subjectId}",
                        arguments = listOf(navArgument("subjectId") { type = NavType.StringType })
                    ) { backStackEntry ->
                        val subjectId = backStackEntry.arguments?.getString("subjectId").orEmpty()
                        SubjectChaptersScreen(
                            subjectId = subjectId,
                            viewModel = viewModel,
                            onBack = { navController.popBackStack() },
                            onOpenChapter = { chapterId ->
                                navController.navigate("chapter/$chapterId")
                            }
                        )
                    }

                    composable(
                        route = "chapter/{chapterId}",
                        arguments = listOf(navArgument("chapterId") { type = NavType.StringType })
                    ) { backStackEntry ->
                        val chapterId = backStackEntry.arguments?.getString("chapterId").orEmpty()
                        ChapterDetailScreen(
                            chapterId = chapterId,
                            viewModel = viewModel,
                            onBack = { navController.popBackStack() },
                            onAskAiTutor = { prompt -> openAiWithPrompt(prompt) },
                            onGenerateAiMcqs = { subjId, title -> openAiWithMcqGen(subjId, title) },
                            onOpenTopic = { chId, tId ->
                                navController.navigate("topic/$chId/$tId")
                            }
                        )
                    }

                    composable(
                        route = "topic/{chapterId}/{topicId}",
                        arguments = listOf(
                            navArgument("chapterId") { type = NavType.StringType },
                            navArgument("topicId") { type = NavType.StringType }
                        )
                    ) { backStackEntry ->
                        val chapterId = backStackEntry.arguments?.getString("chapterId").orEmpty()
                        val topicId = backStackEntry.arguments?.getString("topicId").orEmpty()
                        TopicDetailScreen(
                            chapterId = chapterId,
                            topicId = topicId,
                            viewModel = viewModel,
                            onBack = { navController.popBackStack() },
                            onAskAiTutor = { prompt -> openAiWithPrompt(prompt) },
                            onGenerateAiMcqs = { subjId, title -> openAiWithMcqGen(subjId, title) }
                        )
                    }

                    composable("practice") {
                        PracticeHubScreen(
                            viewModel = viewModel,
                            onStartPracticeRunner = { navController.navigate("practice_runner") },
                            onOpenMockSetup = { navController.navigate("mock_setup") },
                            onOpenPyqs = { navController.navigate("pyqs") },
                            onOpenWrongNotebook = { navController.navigate("wrong_notebook") }
                        )
                    }

                    composable("practice_runner") {
                        InteractivePracticeRunnerScreen(
                            viewModel = viewModel,
                            onBack = { navController.popBackStack() },
                            onAskAiExplain = { prompt -> openAiWithPrompt(prompt) }
                        )
                    }

                    composable("pyqs") {
                        PyqPapersScreen(
                            viewModel = viewModel,
                            onBack = { navController.popBackStack() },
                            onStartRunner = { navController.navigate("practice_runner") }
                        )
                    }

                    composable("mock_setup") {
                        MockTestSetupScreen(
                            viewModel = viewModel,
                            onBack = { navController.popBackStack() },
                            onLaunchMock = { navController.navigate("mock_runner") }
                        )
                    }

                    composable("mock_runner") {
                        MockTestRunnerScreen(
                            viewModel = viewModel,
                            onBack = { navController.popBackStack() },
                            onCompleted = {
                                navController.navigate("mock_result") {
                                    popUpTo("mock_runner") { inclusive = true }
                                }
                            }
                        )
                    }

                    composable("mock_result") {
                        MockResultScreen(
                            viewModel = viewModel,
                            onDone = { navController.popBackStack() }
                        )
                    }

                    composable("flashcards") {
                        FlashcardsScreen(
                            viewModel = viewModel,
                            onBack = { navController.popBackStack() }
                        )
                    }

                    composable(
                        route = "diagram/{diagramId}",
                        arguments = listOf(navArgument("diagramId") { type = NavType.StringType })
                    ) { backStackEntry ->
                        val diagramId = backStackEntry.arguments?.getString("diagramId").orEmpty()
                        DiagramDetailScreen(
                            diagramId = diagramId,
                            viewModel = viewModel,
                            onBack = { navController.popBackStack() },
                            onAskAiExplain = { prompt -> openAiWithPrompt(prompt) },
                            onOpenTopic = { chId, tId -> navController.navigate("topic/$chId/$tId") }
                        )
                    }

                    composable("pdf_notes") {
                        PdfNotesScreen(
                            subjects = subjects,
                            chapters = chapters,
                            defaultLanguageMode = languageMode,
                            onBack = { navController.popBackStack() },
                            onOpenChapter = { chapterId -> navController.navigate("chapter/$chapterId") }
                        )
                    }

                    composable("ai_tutor") {
                        AiTutorScreen(
                            aiViewModel = aiViewModel,
                            subjects = subjects,
                            chapters = chapters,
                            languageMode = languageMode,
                            pendingPrompt = pendingAiPrompt,
                            onPendingPromptConsumed = { pendingAiPrompt = null },
                            pendingMcqRequest = pendingAiMcqRequest,
                            onPendingMcqConsumed = { pendingAiMcqRequest = null }
                        )
                    }

                    composable("progress") {
                        ProgressAndTimetableScreen(
                            userProfile = userProfile,
                            isAdmin = isAdmin,
                            subjects = subjects,
                            chapters = chapters,
                            testAttempts = testAttempts,
                            wrongAnswers = wrongAnswers,
                            timetableSlots = timetableSlots,
                            languageMode = languageMode,
                            themeMode = themeMode,
                            onLanguageChange = { viewModel.setLanguageMode(it) },
                            onThemeChange = { viewModel.setThemeMode(it) },
                            onUpdateStudySettings = { exam, mcqs, mins, rem, time ->
                                viewModel.updateStudySettings(exam, mcqs, mins, rem, time)
                            },
                            onAddTimetableSlot = { day, slot, subj, topic ->
                                viewModel.addTimetableSlot(day, slot, subj, topic)
                            },
                            onToggleTimetableSlot = { id, done ->
                                viewModel.toggleTimetableCompleted(id, done)
                            },
                            onDeleteTimetableSlot = { id ->
                                viewModel.deleteTimetableSlot(id)
                            },
                            onPracticeWeakSubject = { subjectId ->
                                val subjName = viewModel.subjects.firstOrNull { it.id == subjectId }?.nameEn ?: subjectId
                                viewModel.startPracticeOrMockSession(
                                    title = "$subjName Weak-Topic Drill",
                                    examCode = userProfile?.targetExam ?: "MP_GROUP_5",
                                    mode = "practice",
                                    subjectFilter = subjectId,
                                    difficultyFilter = null,
                                    requestedCount = 20,
                                    negativeMarking = 0.0,
                                    durationMinutes = 20
                                )
                                navController.navigate("practice_runner")
                            },
                            onOpenWrongNotebook = { navController.navigate("wrong_notebook") },
                            onOpenBookmarks = { navController.navigate("bookmarks") },
                            onOpenAdminPanel = { navController.navigate("admin") },
                            onSignOut = onSignOut
                        )
                    }

                    composable("wrong_notebook") {
                        WrongAnswerNotebookScreen(
                            viewModel = viewModel,
                            onBack = { navController.popBackStack() },
                            onAskAi = { prompt -> openAiWithPrompt(prompt) }
                        )
                    }

                    composable("bookmarks") {
                        BookmarksScreen(
                            viewModel = viewModel,
                            onBack = { navController.popBackStack() },
                            onOpenChapter = { chapterId -> navController.navigate("chapter/$chapterId") },
                            onOpenTopic = { chId, tId -> navController.navigate("topic/$chId/$tId") },
                            onOpenDiagram = { diagId -> navController.navigate("diagram/$diagId") }
                        )
                    }

                    composable("admin") {
                        val isSyncingHematology by viewModel.isSyncingHematology.collectAsStateWithLifecycle()
                        val isSyncingDiagrams by viewModel.isSyncingDiagrams.collectAsStateWithLifecycle()
                        AdminPanelScreen(
                            isAdmin = isAdmin,
                            aiViewModel = aiViewModel,
                            subjects = subjects,
                            chapters = chapters,
                            questions = questions,
                            flashcards = flashcards,
                            diagrams = diagrams,
                            adminUsers = adminUsers,
                            isSyncingHematology = isSyncingHematology,
                            isSyncingDiagrams = isSyncingDiagrams,
                            observeChapterTopics = { chapterId ->
                                viewModel.observeCloudTopicsForChapter(chapterId)
                            },
                            onBack = { navController.popBackStack() },
                            onSyncHematology = { viewModel.adminSyncHematologyToFirestore(forceUpdate = true) },
                            onSyncDiagrams = { viewModel.adminSyncDiagramsToFirestore(forceUpdate = true) },
                            onLoadUsers = { viewModel.loadAdminUsers() },
                            onToggleUserRole = { user, makeAdmin ->
                                viewModel.adminToggleUserRole(user, makeAdmin)
                            },
                            onAddSubject = { draft ->
                                viewModel.adminAddSubject(
                                    nameEn = draft.nameEn,
                                    nameHi = draft.nameHi,
                                    category = draft.category,
                                    weightageHint = draft.weightageHint,
                                    examCodes = draft.examCodes,
                                    syllabusScope = draft.syllabusScope,
                                    verificationStatus = draft.verificationStatus,
                                    sourceName = draft.sourceName,
                                    examYear = draft.examYear,
                                    published = draft.published
                                )
                            },
                            onAddChapter = { draft ->
                                viewModel.adminAddChapter(
                                    subjectId = draft.subjectId,
                                    titleEn = draft.titleEn,
                                    titleHi = draft.titleHi,
                                    summaryEn = draft.summaryEn,
                                    summaryHi = draft.summaryHi,
                                    principleEn = draft.principleEn,
                                    procedureEn = draft.procedureEn,
                                    highYieldRaw = draft.highYieldRaw,
                                    published = draft.published,
                                    unitName = draft.unitName,
                                    revisionNotesRaw = draft.revisionNotesRaw,
                                    examCodes = draft.examCodes,
                                    syllabusScope = draft.syllabusScope,
                                    verificationStatus = draft.verificationStatus,
                                    sourceName = draft.sourceName,
                                    sourceYear = draft.sourceYear
                                )
                            },
                            onAddTopic = { draft ->
                                viewModel.adminAddTopic(
                                    chapterId = draft.chapterId,
                                    titleEn = draft.titleEn,
                                    titleHi = draft.titleHi,
                                    summaryEn = draft.summaryEn,
                                    summaryHi = draft.summaryHi,
                                    subtopicsRaw = draft.subtopicsRaw,
                                    published = draft.published
                                )
                            },
                            onDeleteTopic = { chapterId, topicId ->
                                viewModel.adminDeleteTopic(chapterId, topicId)
                            },
                            onAddQuestion = { subj, exam, yr, ver, src, diff, qEn, qHi, oEn, oHi, ci, eEn, eHi, pub ->
                                viewModel.adminAddQuestion(subj, exam, yr, ver, src, diff, qEn, qHi, oEn, oHi, ci, eEn, eHi, pub)
                            },
                            onImportCsv = { csv -> viewModel.adminImportQuestionsFromCsv(csv) },
                            onAddFlashcard = { subj, cat, fEn, fHi, bEn, bHi, pearl ->
                                viewModel.adminAddFlashcard(subj, cat, fEn, fHi, bEn, bHi, pearl)
                            },
                            onAddDiagram = { draft ->
                                viewModel.adminAddDiagram(
                                    subjectId = draft.subjectId,
                                    titleEn = draft.titleEn,
                                    titleHi = draft.titleHi,
                                    category = draft.category,
                                    explanationEn = draft.explanationEn,
                                    explanationHi = draft.explanationHi,
                                    labelsRaw = draft.labelsRaw,
                                    chapterId = draft.chapterId,
                                    topicId = draft.topicId,
                                    captionEn = draft.captionEn,
                                    captionHi = draft.captionEn
                                )
                            },
                            onDeleteItem = { col, id -> viewModel.adminDeleteItem(col, id) }
                        )
                    }
                }
            }
        }
    }
}
