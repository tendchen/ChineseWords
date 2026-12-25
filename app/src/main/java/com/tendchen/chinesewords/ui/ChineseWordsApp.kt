package com.tendchen.chinesewords.ui

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.MenuBook
import androidx.compose.material.icons.rounded.EditNote
import androidx.compose.material.icons.rounded.Extension
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.LocalFireDepartment
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.tendchen.chinesewords.data.model.Difficulty
import com.tendchen.chinesewords.data.model.HardCategory
import com.tendchen.chinesewords.data.model.QuestionType
import com.tendchen.chinesewords.data.model.SchoolGrade
import com.tendchen.chinesewords.data.model.TextbookPublisher
import com.tendchen.chinesewords.data.model.WordQuestion
import com.tendchen.chinesewords.ui.audio.rememberSpeechController
import com.tendchen.chinesewords.ui.components.AppInfoStatsDialog
import com.tendchen.chinesewords.ui.navigation.AppRoute
import com.tendchen.chinesewords.ui.navigation.MainTab
import com.tendchen.chinesewords.ui.navigation.SessionConfig
import com.tendchen.chinesewords.ui.navigation.SessionMode
import com.tendchen.chinesewords.ui.screens.CoverSplashScreen
import com.tendchen.chinesewords.ui.screens.GamesHubScreen
import com.tendchen.chinesewords.ui.screens.GradeTextbookScreen
import com.tendchen.chinesewords.ui.screens.HardChallengeScreen
import com.tendchen.chinesewords.ui.screens.HomeScreen
import com.tendchen.chinesewords.ui.screens.MeaningLinkGameScreen
import com.tendchen.chinesewords.ui.screens.MistakeBookScreen
import com.tendchen.chinesewords.ui.screens.PolyphoneScreen
import com.tendchen.chinesewords.ui.screens.QuestionSessionScreen
import com.tendchen.chinesewords.ui.screens.TypoWhackGameScreen
import com.tendchen.chinesewords.ui.screens.ZhuyinMemoryGameScreen
import com.tendchen.chinesewords.ui.state.AppViewModel

@Composable
fun ChineseWordsApp(
    appViewModel: AppViewModel = viewModel()
) {
    val progress by appViewModel.progress.collectAsState()
    val usageStats by appViewModel.usageStats.collectAsState()
    val selectedPublisher by appViewModel.selectedPublisher.collectAsState()
    val speechController = rememberSpeechController()
    val slowSpeech by speechController.slowMode.collectAsState()

    var currentTab by remember { mutableStateOf(MainTab.HOME) }
    var currentRoute by remember { mutableStateOf<AppRoute>(AppRoute.Cover) }
    var showInfoDialog by remember { mutableStateOf(false) }

    fun openInfoDialog() {
        appViewModel.refreshUsageStats()
        showInfoDialog = true
    }

    BackHandler(enabled = currentRoute != AppRoute.Main && currentRoute != AppRoute.Cover) {
        speechController.stop()
        currentRoute = AppRoute.Main
    }

    fun launchPractice(
        type: QuestionType? = null,
        difficulty: Difficulty? = null,
        hardCategory: HardCategory? = null,
        grade: SchoolGrade? = null,
        publisher: TextbookPublisher = selectedPublisher,
        polyphoneOnly: Boolean = false
    ) {
        speechController.stop()
        val qs = appViewModel.buildPracticeQuestions(
            type = type,
            difficulty = difficulty,
            hardCategory = hardCategory,
            grade = grade,
            publisher = publisher,
            polyphoneOnly = polyphoneOnly
        )
        val pubPrefix = if (publisher == TextbookPublisher.MIXED) "" else "${publisher.shortLabel}・"
        val title = when {
            polyphoneOnly -> "${pubPrefix}多音字・自由練習"
            grade != null -> "${pubPrefix}${grade.label}・自由練習"
            hardCategory == HardCategory.JUNIOR_HIGH -> "國中先修・自由練習"
            hardCategory == HardCategory.SENIOR_HIGH -> "高中先修・自由練習"
            hardCategory == HardCategory.COMMON_TRAP -> "大家常錯・自由練習"
            hardCategory == HardCategory.RARE_WORD -> "稀世生字・自由練習"
            difficulty == Difficulty.HARD -> "難題挑戰・自由練習"
            type != null -> "${pubPrefix}${type.shortLabel}・自由練習"
            else -> "${pubPrefix}綜合自由練習"
        }
        currentRoute = AppRoute.Session(
            SessionConfig(
                mode = SessionMode.PRACTICE,
                title = title,
                questions = qs,
                filterType = type,
                difficulty = difficulty,
                hardCategory = hardCategory,
                grade = grade,
                publisher = publisher,
                polyphoneOnly = polyphoneOnly
            )
        )
    }

    fun launchQuiz(
        type: QuestionType? = null,
        difficulty: Difficulty? = null,
        hardCategory: HardCategory? = null,
        grade: SchoolGrade? = null,
        publisher: TextbookPublisher = selectedPublisher,
        polyphoneOnly: Boolean = false
    ) {
        speechController.stop()
        val qs = appViewModel.buildExamQuestions(
            count = 10,
            type = type,
            difficulty = difficulty,
            hardCategory = hardCategory,
            grade = grade,
            publisher = publisher,
            polyphoneOnly = polyphoneOnly
        )
        val pubPrefix = if (publisher == TextbookPublisher.MIXED) "" else "${publisher.shortLabel}・"
        val title = when {
            polyphoneOnly -> "${pubPrefix}多音字・正式測驗"
            grade != null -> "${pubPrefix}${grade.label}・正式測驗"
            hardCategory == HardCategory.JUNIOR_HIGH -> "國中先修・正式測驗"
            hardCategory == HardCategory.SENIOR_HIGH -> "高中先修・正式測驗"
            hardCategory == HardCategory.COMMON_TRAP -> "大家常錯・正式測驗"
            hardCategory == HardCategory.RARE_WORD -> "稀世生字・正式測驗"
            difficulty == Difficulty.HARD -> "魔王進階測驗"
            type != null -> "${pubPrefix}${type.shortLabel}・專項測驗"
            else -> "${pubPrefix}國小綜合正式測驗"
        }
        currentRoute = AppRoute.Session(
            SessionConfig(
                mode = SessionMode.QUIZ,
                title = title,
                questions = qs,
                filterType = type,
                difficulty = difficulty,
                hardCategory = hardCategory,
                grade = grade,
                publisher = publisher,
                polyphoneOnly = polyphoneOnly
            )
        )
    }

    fun launchCompetition(difficulty: Difficulty? = null) {
        speechController.stop()
        val qs = appViewModel.buildPracticeQuestions(
            difficulty = difficulty,
            publisher = if (difficulty == Difficulty.HARD) TextbookPublisher.MIXED else selectedPublisher
        )
        val title = if (difficulty == Difficulty.HARD) {
            "全領域魔王極速競賽"
        } else if (selectedPublisher == TextbookPublisher.MIXED) {
            "極速競賽模式"
        } else {
            "${selectedPublisher.shortLabel}・極速競賽"
        }
        currentRoute = AppRoute.Session(
            SessionConfig(
                mode = SessionMode.COMPETITION,
                title = title,
                questions = qs,
                difficulty = difficulty,
                publisher = selectedPublisher
            )
        )
    }

    fun launchMistakeDrill(questions: List<WordQuestion>) {
        if (questions.isEmpty()) return
        speechController.stop()
        currentRoute = AppRoute.Session(
            SessionConfig(
                mode = SessionMode.MISTAKE_REVIEW,
                title = "錯題重複特訓",
                questions = questions
            )
        )
    }

    when (val route = currentRoute) {
        AppRoute.Cover -> {
            CoverSplashScreen(
                onEnterApp = { currentRoute = AppRoute.Main },
                onSpeakWelcome = { speechController.speak("歡迎來到國字小達人！") },
                onOpenInfo = { openInfoDialog() }
            )
        }

        AppRoute.PolyphoneStudy -> {
            PolyphoneScreen(
                selectedPublisher = selectedPublisher,
                onSelectPublisher = { appViewModel.selectPublisher(it) },
                slowSpeech = slowSpeech,
                onToggleSlowSpeech = { speechController.toggleSlowMode() },
                onSpeak = { text -> speechController.speak(text) },
                onStartPractice = { pub -> launchPractice(publisher = pub, polyphoneOnly = true) },
                onStartQuiz = { pub -> launchQuiz(publisher = pub, polyphoneOnly = true) },
                onBack = {
                    speechController.stop()
                    currentRoute = AppRoute.Main
                }
            )
        }

        AppRoute.Main -> {
            Scaffold(
                modifier = Modifier.fillMaxSize(),
                containerColor = MaterialTheme.colorScheme.background,
                bottomBar = {
                    NavigationBar(containerColor = MaterialTheme.colorScheme.surface) {
                        MainTab.entries.forEach { tab ->
                            val icon = when (tab) {
                                MainTab.HOME -> Icons.Rounded.Home
                                MainTab.TEXTBOOK -> Icons.AutoMirrored.Rounded.MenuBook
                                MainTab.GAMES -> Icons.Rounded.Extension
                                MainTab.CHALLENGE -> Icons.Rounded.LocalFireDepartment
                                MainTab.MISTAKES -> Icons.Rounded.EditNote
                            }
                            NavigationBarItem(
                                selected = currentTab == tab,
                                onClick = {
                                    speechController.stop()
                                    currentTab = tab
                                },
                                icon = {
                                    if (tab == MainTab.MISTAKES && progress.activeMistakeCount > 0) {
                                        BadgedBox(
                                            badge = {
                                                Badge {
                                                    Text(progress.activeMistakeCount.toString())
                                                }
                                            }
                                        ) {
                                            Icon(icon, contentDescription = tab.title)
                                        }
                                    } else {
                                        Icon(icon, contentDescription = tab.title)
                                    }
                                },
                                label = {
                                    Text(
                                        text = tab.title,
                                        fontSize = 11.sp,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis,
                                        fontWeight = if (currentTab == tab) FontWeight.ExtraBold else FontWeight.Medium
                                    )
                                }
                            )
                        }
                    }
                }
            ) { innerPadding ->
                val contentMod = Modifier.padding(innerPadding)
                when (currentTab) {
                    MainTab.HOME -> HomeScreen(
                        progress = progress,
                        selectedPublisher = selectedPublisher,
                        onSelectPublisher = { appViewModel.selectPublisher(it) },
                        onStartPractice = { type, diff -> launchPractice(type, diff) },
                        onStartQuiz = { type, diff, polyOnly ->
                            launchQuiz(type = type, difficulty = diff, polyphoneOnly = polyOnly)
                        },
                        onStartCompetition = { diff -> launchCompetition(diff) },
                        onOpenTextbook = { currentTab = MainTab.TEXTBOOK },
                        onOpenPolyphones = { currentRoute = AppRoute.PolyphoneStudy },
                        onOpenMistakes = { currentTab = MainTab.MISTAKES },
                        onOpenHardChallenge = { currentTab = MainTab.CHALLENGE },
                        onOpenInfo = { openInfoDialog() },
                        modifier = contentMod
                    )

                    MainTab.TEXTBOOK -> GradeTextbookScreen(
                        selectedPublisher = selectedPublisher,
                        onSelectPublisher = { appViewModel.selectPublisher(it) },
                        slowSpeech = slowSpeech,
                        onToggleSlowSpeech = { speechController.toggleSlowMode() },
                        onSpeak = { text -> speechController.speak(text) },
                        onStartGradePractice = { grade, pub -> launchPractice(grade = grade, publisher = pub) },
                        onStartGradeQuiz = { grade, pub -> launchQuiz(grade = grade, publisher = pub) },
                        onOpenPolyphones = { currentRoute = AppRoute.PolyphoneStudy },
                        modifier = contentMod
                    )

                    MainTab.GAMES -> GamesHubScreen(
                        progress = progress,
                        onPlayZhuyinMemory = { hard ->
                            currentRoute = AppRoute.ZhuyinMemoryGame(isHard = hard)
                        },
                        onPlayTypoWhack = { hard ->
                            currentRoute = AppRoute.TypoWhackGame(isHard = hard)
                        },
                        onPlayMeaningLink = { hard ->
                            currentRoute = AppRoute.MeaningLinkGame(isHard = hard)
                        },
                        modifier = contentMod
                    )

                    MainTab.CHALLENGE -> HardChallengeScreen(
                        onStartHardPractice = { cat, grade ->
                            launchPractice(
                                difficulty = Difficulty.HARD,
                                hardCategory = cat,
                                grade = grade,
                                publisher = TextbookPublisher.MIXED
                            )
                        },
                        onStartHardQuiz = { cat, grade ->
                            launchQuiz(
                                difficulty = Difficulty.HARD,
                                hardCategory = cat,
                                grade = grade,
                                publisher = TextbookPublisher.MIXED
                            )
                        },
                        onStartHardCompetition = {
                            launchCompetition(difficulty = Difficulty.HARD)
                        },
                        onSpeak = { text -> speechController.speak(text) },
                        modifier = contentMod
                    )

                    MainTab.MISTAKES -> MistakeBookScreen(
                        allMistakeEntries = appViewModel.getOrderedMistakes(includeMastered = true),
                        onStartMistakeDrill = { list -> launchMistakeDrill(list) },
                        onToggleMastered = { qId -> appViewModel.toggleMistakeMastered(qId) },
                        onRemoveMistake = { qId -> appViewModel.removeMistake(qId) },
                        onSpeak = { text -> speechController.speak(text) },
                        onGoPractice = { launchPractice(difficulty = Difficulty.NORMAL) },
                        modifier = contentMod
                    )
                }
            }
        }

        is AppRoute.Session -> {
            QuestionSessionScreen(
                config = route.config,
                existingMistakes = progress.mistakes,
                onAnswerRecorded = { qId, isCorrect ->
                    appViewModel.recordAnswer(qId, isCorrect)
                },
                onQuizFinished = { title, score, maxScore, acc, combo ->
                    appViewModel.recordQuizScore(title, score, maxScore, acc, combo)
                },
                onCompetitionFinished = { title, score, acc, combo ->
                    appViewModel.recordCompetitionScore(title, score, acc, combo)
                },
                onRestart = {
                    val c = route.config
                    when (c.mode) {
                        SessionMode.PRACTICE -> launchPractice(
                            c.filterType, c.difficulty, c.hardCategory, c.grade, c.publisher, c.polyphoneOnly
                        )
                        SessionMode.QUIZ -> launchQuiz(
                            c.filterType, c.difficulty, c.hardCategory, c.grade, c.publisher, c.polyphoneOnly
                        )
                        SessionMode.COMPETITION -> launchCompetition(c.difficulty)
                        SessionMode.MISTAKE_REVIEW -> {
                            val active = appViewModel.getOrderedMistakes(includeMastered = false).map { it.second }
                            if (active.isNotEmpty()) {
                                launchMistakeDrill(active)
                            } else {
                                launchMistakeDrill(c.questions.shuffled())
                            }
                        }
                    }
                },
                onReviewWrongOnes = { wrongList ->
                    launchMistakeDrill(wrongList)
                },
                onSpeak = { text -> speechController.speak(text) },
                onExit = {
                    speechController.stop()
                    currentRoute = AppRoute.Main
                }
            )
        }

        is AppRoute.ZhuyinMemoryGame -> {
            ZhuyinMemoryGameScreen(
                isHard = route.isHard,
                onWin = { appViewModel.recordMemoryGameCleared() },
                onExit = { currentRoute = AppRoute.Main }
            )
        }

        is AppRoute.TypoWhackGame -> {
            TypoWhackGameScreen(
                isHard = route.isHard,
                onScoreFinished = { score -> appViewModel.recordWhackGameScore(score) },
                onExit = { currentRoute = AppRoute.Main }
            )
        }

        is AppRoute.MeaningLinkGame -> {
            MeaningLinkGameScreen(
                isHard = route.isHard,
                onScoreFinished = { score -> appViewModel.recordLinkGameScore(score) },
                onExit = { currentRoute = AppRoute.Main }
            )
        }
    }

    if (showInfoDialog) {
        AppInfoStatsDialog(
            stats = usageStats,
            onRefresh = { appViewModel.refreshUsageStats() },
            onUpdateServerUrl = { newUrl -> appViewModel.updateSyncServerUrl(newUrl) },
            onDismiss = { showInfoDialog = false }
        )
    }
}
