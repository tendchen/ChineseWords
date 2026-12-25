package com.tendchen.chinesewords.ui.state

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.tendchen.chinesewords.data.bank.QuestionBank
import com.tendchen.chinesewords.data.model.Difficulty
import com.tendchen.chinesewords.data.model.HardCategory
import com.tendchen.chinesewords.data.model.MistakeRecord
import com.tendchen.chinesewords.data.model.QuestionType
import com.tendchen.chinesewords.data.model.SchoolGrade
import com.tendchen.chinesewords.data.model.TextbookPublisher
import com.tendchen.chinesewords.data.model.UserProgressSnapshot
import com.tendchen.chinesewords.data.model.WordQuestion
import com.tendchen.chinesewords.data.repository.ProgressRepository
import com.tendchen.chinesewords.data.repository.UsageStatsRepository
import com.tendchen.chinesewords.data.repository.UsageStatsSnapshot
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class AppViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = ProgressRepository(application)
    private val usageStatsRepository = UsageStatsRepository(application)

    val progress: StateFlow<UserProgressSnapshot> = repository.progress
    val usageStats: StateFlow<UsageStatsSnapshot> = usageStatsRepository.stats

    private val _selectedPublisher = MutableStateFlow(TextbookPublisher.MIXED)
    val selectedPublisher: StateFlow<TextbookPublisher> = _selectedPublisher.asStateFlow()

    init {
        viewModelScope.launch {
            usageStatsRepository.recordMobileLaunch()
        }
    }

    fun selectPublisher(publisher: TextbookPublisher) {
        _selectedPublisher.value = publisher
    }

    fun refreshUsageStats() {
        viewModelScope.launch {
            usageStatsRepository.refreshFromServer()
        }
    }

    fun updateSyncServerUrl(url: String) {
        usageStatsRepository.updateSyncServerUrl(url)
        refreshUsageStats()
    }

    fun recordAnswer(questionId: String, isCorrect: Boolean) {
        repository.recordAnswer(questionId, isCorrect)
    }

    fun toggleMistakeMastered(questionId: String) {
        repository.toggleMastered(questionId)
    }

    fun removeMistake(questionId: String) {
        repository.removeMistake(questionId)
    }

    fun recordQuizScore(
        modeTitle: String,
        score: Int,
        maxScore: Int,
        accuracyPercent: Int,
        maxCombo: Int
    ) {
        repository.recordQuizScore(modeTitle, score, maxScore, accuracyPercent, maxCombo)
    }

    fun recordCompetitionScore(
        modeTitle: String,
        score: Int,
        accuracyPercent: Int,
        maxCombo: Int
    ) {
        repository.recordCompetitionScore(modeTitle, score, accuracyPercent, maxCombo)
    }

    fun recordWhackGameScore(score: Int) {
        repository.recordWhackGameScore(score)
    }

    fun recordLinkGameScore(score: Int) {
        repository.recordLinkGameScore(score)
    }

    fun recordMemoryGameCleared() {
        repository.recordMemoryGameCleared()
    }

    fun getOrderedMistakes(includeMastered: Boolean): List<Pair<MistakeRecord, WordQuestion>> {
        val current = progress.value.mistakes.values
            .filter { includeMastered || !it.mastered }
            .sortedWith(
                compareByDescending<MistakeRecord> { it.wrongCount }
                    .thenByDescending { it.lastWrongMillis }
            )
        return current.mapNotNull { rec ->
            QuestionBank.getById(rec.questionId)?.let { q -> rec to q }
        }
    }

    fun buildPracticeQuestions(
        type: QuestionType? = null,
        difficulty: Difficulty? = null,
        hardCategory: HardCategory? = null,
        grade: SchoolGrade? = null,
        publisher: TextbookPublisher = _selectedPublisher.value,
        polyphoneOnly: Boolean = false
    ): List<WordQuestion> {
        return QuestionBank.filter(
            type = type,
            difficulty = difficulty,
            hardCategory = hardCategory,
            grade = grade,
            publisher = publisher,
            polyphoneOnly = polyphoneOnly
        ).shuffled()
    }

    fun buildExamQuestions(
        count: Int = 10,
        type: QuestionType? = null,
        difficulty: Difficulty? = null,
        hardCategory: HardCategory? = null,
        grade: SchoolGrade? = null,
        publisher: TextbookPublisher = _selectedPublisher.value,
        polyphoneOnly: Boolean = false
    ): List<WordQuestion> {
        return QuestionBank.buildMixedExam(
            count = count,
            type = type,
            difficulty = difficulty,
            hardCategory = hardCategory,
            grade = grade,
            publisher = publisher,
            polyphoneOnly = polyphoneOnly
        )
    }
}
