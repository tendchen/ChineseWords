package com.tendchen.chinesewords.data.repository

import android.content.Context
import android.content.SharedPreferences
import androidx.core.content.edit
import com.tendchen.chinesewords.data.model.MistakeRecord
import com.tendchen.chinesewords.data.model.ScoreRecord
import com.tendchen.chinesewords.data.model.UserProgressSnapshot
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import org.json.JSONArray
import org.json.JSONObject
import java.util.UUID

class ProgressRepository(context: Context) {

    private val prefs: SharedPreferences =
        context.applicationContext.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    private val _progress = MutableStateFlow(loadSnapshot())
    val progress: StateFlow<UserProgressSnapshot> = _progress.asStateFlow()

    fun recordAnswer(
        questionId: String,
        isCorrect: Boolean
    ) {
        val current = _progress.value
        val updatedMistakes = current.mistakes.toMutableMap()
        val existing = updatedMistakes[questionId]

        if (!isCorrect) {
            val nextWrongCount = (existing?.wrongCount ?: 0) + 1
            updatedMistakes[questionId] = MistakeRecord(
                questionId = questionId,
                wrongCount = nextWrongCount,
                reviewCorrectStreak = 0,
                lastWrongMillis = System.currentTimeMillis(),
                mastered = false
            )
        } else if (existing != null && !existing.mastered) {
            val nextStreak = existing.reviewCorrectStreak + 1
            val nowMastered = nextStreak >= MASTERY_STREAK_REQUIRED
            updatedMistakes[questionId] = existing.copy(
                reviewCorrectStreak = nextStreak,
                mastered = nowMastered
            )
        }

        val updated = current.copy(
            totalAnswered = current.totalAnswered + 1,
            totalCorrect = current.totalCorrect + if (isCorrect) 1 else 0,
            mistakes = updatedMistakes
        )
        saveAndEmit(updated)
    }

    fun toggleMastered(questionId: String) {
        val current = _progress.value
        val existing = current.mistakes[questionId] ?: return
        val updatedMistakes = current.mistakes.toMutableMap()
        updatedMistakes[questionId] = existing.copy(
            mastered = !existing.mastered,
            reviewCorrectStreak = if (!existing.mastered) MASTERY_STREAK_REQUIRED else 0
        )
        saveAndEmit(current.copy(mistakes = updatedMistakes))
    }

    fun removeMistake(questionId: String) {
        val current = _progress.value
        if (!current.mistakes.containsKey(questionId)) return
        val updatedMistakes = current.mistakes.toMutableMap()
        updatedMistakes.remove(questionId)
        saveAndEmit(current.copy(mistakes = updatedMistakes))
    }

    fun recordQuizScore(
        modeTitle: String,
        score: Int,
        maxScore: Int,
        accuracyPercent: Int,
        maxCombo: Int
    ) {
        val current = _progress.value
        val newRecord = ScoreRecord(
            id = UUID.randomUUID().toString(),
            modeTitle = modeTitle,
            score = score,
            maxScore = maxScore,
            accuracyPercent = accuracyPercent,
            maxCombo = maxCombo,
            timestampMillis = System.currentTimeMillis()
        )
        val updatedScores = (listOf(newRecord) + current.recentScores).take(MAX_RECENT_SCORES)
        val updated = current.copy(
            bestQuizScore = maxOf(current.bestQuizScore, score),
            recentScores = updatedScores
        )
        saveAndEmit(updated)
    }

    fun recordCompetitionScore(
        modeTitle: String,
        score: Int,
        accuracyPercent: Int,
        maxCombo: Int
    ) {
        val current = _progress.value
        val newRecord = ScoreRecord(
            id = UUID.randomUUID().toString(),
            modeTitle = modeTitle,
            score = score,
            maxScore = 0,
            accuracyPercent = accuracyPercent,
            maxCombo = maxCombo,
            timestampMillis = System.currentTimeMillis()
        )
        val updatedScores = (listOf(newRecord) + current.recentScores).take(MAX_RECENT_SCORES)
        val updated = current.copy(
            bestCompetitionScore = maxOf(current.bestCompetitionScore, score),
            recentScores = updatedScores
        )
        saveAndEmit(updated)
    }

    fun recordWhackGameScore(score: Int) {
        val current = _progress.value
        if (score > current.bestWhackScore) {
            saveAndEmit(current.copy(bestWhackScore = score))
        }
    }

    fun recordLinkGameScore(score: Int) {
        val current = _progress.value
        if (score > current.bestLinkScore) {
            saveAndEmit(current.copy(bestLinkScore = score))
        }
    }

    fun recordMemoryGameCleared() {
        val current = _progress.value
        saveAndEmit(current.copy(memoryGamesCleared = current.memoryGamesCleared + 1))
    }

    private fun saveAndEmit(snapshot: UserProgressSnapshot) {
        _progress.value = snapshot
        val json = serializeSnapshot(snapshot)
        prefs.edit { putString(KEY_SNAPSHOT, json) }
    }

    private fun loadSnapshot(): UserProgressSnapshot {
        val raw = prefs.getString(KEY_SNAPSHOT, null) ?: return UserProgressSnapshot()
        return try {
            deserializeSnapshot(raw)
        } catch (_: Exception) {
            UserProgressSnapshot()
        }
    }

    private fun serializeSnapshot(s: UserProgressSnapshot): String {
        val root = JSONObject().apply {
            put("totalAnswered", s.totalAnswered)
            put("totalCorrect", s.totalCorrect)
            put("bestQuizScore", s.bestQuizScore)
            put("bestCompetitionScore", s.bestCompetitionScore)
            put("bestWhackScore", s.bestWhackScore)
            put("bestLinkScore", s.bestLinkScore)
            put("memoryGamesCleared", s.memoryGamesCleared)

            val mistakesArr = JSONArray()
            s.mistakes.values.forEach { m ->
                mistakesArr.put(
                    JSONObject().apply {
                        put("questionId", m.questionId)
                        put("wrongCount", m.wrongCount)
                        put("reviewCorrectStreak", m.reviewCorrectStreak)
                        put("lastWrongMillis", m.lastWrongMillis)
                        put("mastered", m.mastered)
                    }
                )
            }
            put("mistakes", mistakesArr)

            val scoresArr = JSONArray()
            s.recentScores.forEach { r ->
                scoresArr.put(
                    JSONObject().apply {
                        put("id", r.id)
                        put("modeTitle", r.modeTitle)
                        put("score", r.score)
                        put("maxScore", r.maxScore)
                        put("accuracyPercent", r.accuracyPercent)
                        put("maxCombo", r.maxCombo)
                        put("timestampMillis", r.timestampMillis)
                    }
                )
            }
            put("recentScores", scoresArr)
        }
        return root.toString()
    }

    private fun deserializeSnapshot(raw: String): UserProgressSnapshot {
        val root = JSONObject(raw)
        val mistakesMap = mutableMapOf<String, MistakeRecord>()
        val mistakesArr = root.optJSONArray("mistakes")
        if (mistakesArr != null) {
            for (i in 0 until mistakesArr.length()) {
                val obj = mistakesArr.getJSONObject(i)
                val qid = obj.getString("questionId")
                mistakesMap[qid] = MistakeRecord(
                    questionId = qid,
                    wrongCount = obj.optInt("wrongCount", 1),
                    reviewCorrectStreak = obj.optInt("reviewCorrectStreak", 0),
                    lastWrongMillis = obj.optLong("lastWrongMillis", 0L),
                    mastered = obj.optBoolean("mastered", false)
                )
            }
        }

        val scoresList = mutableListOf<ScoreRecord>()
        val scoresArr = root.optJSONArray("recentScores")
        if (scoresArr != null) {
            for (i in 0 until scoresArr.length()) {
                val obj = scoresArr.getJSONObject(i)
                scoresList += ScoreRecord(
                    id = obj.optString("id", i.toString()),
                    modeTitle = obj.optString("modeTitle", "測驗"),
                    score = obj.optInt("score", 0),
                    maxScore = obj.optInt("maxScore", 100),
                    accuracyPercent = obj.optInt("accuracyPercent", 0),
                    maxCombo = obj.optInt("maxCombo", 0),
                    timestampMillis = obj.optLong("timestampMillis", 0L)
                )
            }
        }

        return UserProgressSnapshot(
            totalAnswered = root.optInt("totalAnswered", 0),
            totalCorrect = root.optInt("totalCorrect", 0),
            bestQuizScore = root.optInt("bestQuizScore", 0),
            bestCompetitionScore = root.optInt("bestCompetitionScore", 0),
            bestWhackScore = root.optInt("bestWhackScore", 0),
            bestLinkScore = root.optInt("bestLinkScore", 0),
            memoryGamesCleared = root.optInt("memoryGamesCleared", 0),
            mistakes = mistakesMap,
            recentScores = scoresList
        )
    }

    companion object {
        const val MASTERY_STREAK_REQUIRED = 2
        private const val PREFS_NAME = "chinese_words_progress_v1"
        private const val KEY_SNAPSHOT = "snapshot_json"
        private const val MAX_RECENT_SCORES = 30
    }
}
