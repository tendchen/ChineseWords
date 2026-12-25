package com.tendchen.chinesewords.ui.navigation

import com.tendchen.chinesewords.data.model.Difficulty
import com.tendchen.chinesewords.data.model.HardCategory
import com.tendchen.chinesewords.data.model.QuestionType
import com.tendchen.chinesewords.data.model.SchoolGrade
import com.tendchen.chinesewords.data.model.TextbookPublisher
import com.tendchen.chinesewords.data.model.WordQuestion

enum class MainTab(val title: String) {
    HOME("學習"),
    TEXTBOOK("課本生字"),
    GAMES("小遊戲"),
    CHALLENGE("難題先修"),
    MISTAKES("錯題本")
}

enum class SessionMode(val title: String) {
    PRACTICE("自由練習"),
    QUIZ("正式測驗"),
    COMPETITION("極速競賽"),
    MISTAKE_REVIEW("錯題特訓")
}

data class SessionConfig(
    val mode: SessionMode,
    val title: String,
    val questions: List<WordQuestion>,
    val filterType: QuestionType? = null,
    val difficulty: Difficulty? = null,
    val hardCategory: HardCategory? = null,
    val grade: SchoolGrade? = null,
    val publisher: TextbookPublisher = TextbookPublisher.MIXED,
    val polyphoneOnly: Boolean = false
)

sealed interface AppRoute {
    data object Cover : AppRoute
    data object Main : AppRoute
    data object PolyphoneStudy : AppRoute
    data class Session(val config: SessionConfig) : AppRoute
    data class ZhuyinMemoryGame(val isHard: Boolean) : AppRoute
    data class TypoWhackGame(val isHard: Boolean) : AppRoute
    data class MeaningLinkGame(val isHard: Boolean) : AppRoute
}
