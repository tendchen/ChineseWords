package com.tendchen.chinesewords.data.model

enum class QuestionType(
    val label: String,
    val shortLabel: String,
    val description: String
) {
    ZHUYIN(
        label = "字音：選注音",
        shortLabel = "選注音",
        description = "找出標示國字的正確注音"
    ),
    TYPO(
        label = "字形：挑錯字",
        shortLabel = "挑錯字",
        description = "點出句子裡寫錯的國字"
    ),
    SENTENCE_USAGE(
        label = "字義：選造句",
        shortLabel = "詞語造句",
        description = "選出詞語意思使用正確的句子"
    )
}

enum class Difficulty(val label: String) {
    NORMAL("國小標準"),
    HARD("難題挑戰")
}

enum class HardCategory(val label: String) {
    NONE("國小標準"),
    COMMON_TRAP("大家常錯"),
    RARE_WORD("稀世生字"),
    JUNIOR_HIGH("國中先修"),
    SENIOR_HIGH("高中先修")
}

enum class SchoolStage(val label: String) {
    ELEMENTARY("國小 1~6 年級"),
    JUNIOR_HIGH("國中 1~3 年級"),
    SENIOR_HIGH("高中 1~3 年級")
}

enum class SchoolGrade(
    val label: String,
    val shortLabel: String,
    val stage: SchoolStage
) {
    E1("國小一年級", "小一", SchoolStage.ELEMENTARY),
    E2("國小二年級", "小二", SchoolStage.ELEMENTARY),
    E3("國小三年級", "小三", SchoolStage.ELEMENTARY),
    E4("國小四年級", "小四", SchoolStage.ELEMENTARY),
    E5("國小五年級", "小五", SchoolStage.ELEMENTARY),
    E6("國小六年級", "小六", SchoolStage.ELEMENTARY),
    J1("國中一年級", "國一", SchoolStage.JUNIOR_HIGH),
    J2("國中二年級", "國二", SchoolStage.JUNIOR_HIGH),
    J3("國中三年級", "國三", SchoolStage.JUNIOR_HIGH),
    S1("高中一年級", "高一", SchoolStage.SENIOR_HIGH),
    S2("高中二年級", "高二", SchoolStage.SENIOR_HIGH),
    S3("高中三年級", "高三", SchoolStage.SENIOR_HIGH);

    companion object {
        val elementaryGrades: List<SchoolGrade> = listOf(E1, E2, E3, E4, E5, E6)
        val juniorHighGrades: List<SchoolGrade> = listOf(J1, J2, J3)
        val seniorHighGrades: List<SchoolGrade> = listOf(S1, S2, S3)
    }
}

enum class TextbookPublisher(
    val label: String,
    val shortLabel: String
) {
    MIXED("混合版本", "混合"),
    KANG_HSUAN("康軒版", "康軒"),
    NAN_I("南一版", "南一"),
    HAN_LIN("翰林版", "翰林");

    companion object {
        val specificPublishers: List<TextbookPublisher> = listOf(KANG_HSUAN, NAN_I, HAN_LIN)
    }
}

data class TextbookVocabItem(
    val id: String,
    val grade: SchoolGrade,
    val publisher: TextbookPublisher,
    val character: String,
    val zhuyin: String,
    val radical: String,
    val strokeCount: Int,
    val words: List<String>,
    val exampleSentence: String,
    val meaningTip: String,
    val distractorZhuyins: List<String>
) {
    fun toZhuyinQuestion(): ZhuyinQuestion {
        val allOptions = (distractorZhuyins.take(3) + zhuyin).sorted()
        val correctIdx = allOptions.indexOf(zhuyin)
        val highlightedSentence = exampleSentence.replaceFirst(character, "「$character」")
        return ZhuyinQuestion(
            id = "tb_$id",
            difficulty = Difficulty.NORMAL,
            hardCategory = HardCategory.NONE,
            grade = grade,
            publisher = publisher,
            promptSentence = highlightedSentence,
            targetWord = words.firstOrNull() ?: character,
            targetChar = character,
            options = allOptions,
            correctIndex = correctIdx,
            explanation = "【${publisher.label}・${grade.label}課本生字】「$character」念作 $zhuyin（${radical}部，${strokeCount}畫）。常見詞語：${words.joinToString("、")}。$meaningTip",
            focusTag = "${publisher.shortLabel}${grade.shortLabel}生字"
        )
    }
}

data class PolyphoneReading(
    val zhuyin: String,
    val meaning: String,
    val words: List<String>,
    val exampleSentence: String
)

data class PolyphoneEntry(
    val id: String,
    val character: String,
    val difficulty: Difficulty = Difficulty.NORMAL,
    val publisher: TextbookPublisher = TextbookPublisher.MIXED,
    val readings: List<PolyphoneReading>,
    val tip: String
) {
    fun toZhuyinQuestions(): List<ZhuyinQuestion> {
        val allZhuyins = readings.map { it.zhuyin }.distinct()
        return readings.mapIndexed { idx, reading ->
            val otherReadings = allZhuyins.filter { it != reading.zhuyin }
            val fallbackPool = listOf(
                "ㄉㄜ˙", "ㄌㄜˋ", "ㄒㄧㄥˊ", "ㄓㄨㄥˋ", "ㄔㄤˊ",
                "ㄐㄧㄚˇ", "ㄏㄠˇ", "ㄉㄠˋ", "ㄈㄣ", "ㄏㄜˊ"
            ).filter { it != reading.zhuyin && it !in otherReadings }
            val distractors = (otherReadings + fallbackPool).distinct().take(3)
            val allOptions = (distractors + reading.zhuyin).sorted()
            val correctIdx = allOptions.indexOf(reading.zhuyin)
            val highlighted = reading.exampleSentence.replaceFirst(character, "「$character」")
            val summary = readings.joinToString("；") { "${it.zhuyin}（${it.words.take(2).joinToString("、")}）" }
            ZhuyinQuestion(
                id = "poly_${id}_${idx + 1}",
                difficulty = difficulty,
                hardCategory = if (difficulty == Difficulty.HARD) HardCategory.COMMON_TRAP else HardCategory.NONE,
                grade = null,
                publisher = publisher,
                isPolyphone = true,
                promptSentence = highlighted,
                targetWord = reading.words.firstOrNull() ?: character,
                targetChar = character,
                options = allOptions,
                correctIndex = correctIdx,
                explanation = "【多音字：$character】本句念作 ${reading.zhuyin}（${reading.meaning}，如：${reading.words.joinToString("、")}）。完整讀音：$summary。$tip",
                focusTag = "多音字"
            )
        }
    }
}

sealed interface WordQuestion {
    val id: String
    val type: QuestionType
    val difficulty: Difficulty
    val hardCategory: HardCategory
    val grade: SchoolGrade?
    val publisher: TextbookPublisher
    val isPolyphone: Boolean
    val explanation: String
    val focusTag: String
}

data class ZhuyinQuestion(
    override val id: String,
    override val difficulty: Difficulty,
    override val hardCategory: HardCategory = HardCategory.NONE,
    override val grade: SchoolGrade? = null,
    override val publisher: TextbookPublisher = TextbookPublisher.MIXED,
    override val isPolyphone: Boolean = false,
    val promptSentence: String,
    val targetWord: String,
    val targetChar: String,
    val options: List<String>,
    val correctIndex: Int,
    override val explanation: String,
    override val focusTag: String
) : WordQuestion {
    override val type: QuestionType = QuestionType.ZHUYIN
}

data class TypoQuestion(
    override val id: String,
    override val difficulty: Difficulty,
    override val hardCategory: HardCategory = HardCategory.NONE,
    override val grade: SchoolGrade? = null,
    override val publisher: TextbookPublisher = TextbookPublisher.MIXED,
    override val isPolyphone: Boolean = false,
    val sentenceWithTypo: String,
    val wrongChar: String,
    val correctChar: String,
    val correctWord: String,
    override val explanation: String,
    override val focusTag: String
) : WordQuestion {
    override val type: QuestionType = QuestionType.TYPO

    val wrongCharIndex: Int
        get() = sentenceWithTypo.indexOf(wrongChar)

    val correctedSentence: String
        get() {
            val idx = wrongCharIndex
            return if (idx >= 0) {
                sentenceWithTypo.substring(0, idx) + correctChar + sentenceWithTypo.substring(idx + 1)
            } else {
                sentenceWithTypo
            }
        }
}

data class SentenceUsageQuestion(
    override val id: String,
    override val difficulty: Difficulty,
    override val hardCategory: HardCategory = HardCategory.NONE,
    override val grade: SchoolGrade? = null,
    override val publisher: TextbookPublisher = TextbookPublisher.MIXED,
    override val isPolyphone: Boolean = false,
    val targetWord: String,
    val wordMeaning: String,
    val sentences: List<String>,
    val correctIndex: Int,
    override val explanation: String,
    override val focusTag: String
) : WordQuestion {
    override val type: QuestionType = QuestionType.SENTENCE_USAGE
}

// --- Mini-Game Data Models ---

data class ZhuyinMatchPair(
    val id: String,
    val displayWord: String,
    val targetChar: String,
    val zhuyin: String,
    val tip: String,
    val isHard: Boolean = false
)

data class TypoWhackItem(
    val id: String,
    val wrongWord: String,
    val correctWord: String,
    val wrongChar: String,
    val correctChar: String,
    val tip: String,
    val isHard: Boolean = false
)

data class MeaningLinkPair(
    val id: String,
    val word: String,
    val meaning: String,
    val isHard: Boolean = false
)

// --- Progress & Mistake Tracking ---

data class MistakeRecord(
    val questionId: String,
    val wrongCount: Int,
    val reviewCorrectStreak: Int,
    val lastWrongMillis: Long,
    val mastered: Boolean
)

data class ScoreRecord(
    val id: String,
    val modeTitle: String,
    val score: Int,
    val maxScore: Int,
    val accuracyPercent: Int,
    val maxCombo: Int,
    val timestampMillis: Long
)

data class UserProgressSnapshot(
    val totalAnswered: Int = 0,
    val totalCorrect: Int = 0,
    val bestQuizScore: Int = 0,
    val bestCompetitionScore: Int = 0,
    val bestWhackScore: Int = 0,
    val bestLinkScore: Int = 0,
    val memoryGamesCleared: Int = 0,
    val mistakes: Map<String, MistakeRecord> = emptyMap(),
    val recentScores: List<ScoreRecord> = emptyList()
) {
    val activeMistakeCount: Int
        get() = mistakes.values.count { !it.mastered }

    val masteredMistakeCount: Int
        get() = mistakes.values.count { it.mastered }

    val accuracyPercent: Int
        get() = if (totalAnswered == 0) 0 else (totalCorrect * 100) / totalAnswered
}
