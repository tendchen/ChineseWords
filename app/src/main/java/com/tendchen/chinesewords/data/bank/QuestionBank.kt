package com.tendchen.chinesewords.data.bank

import com.tendchen.chinesewords.data.model.Difficulty
import com.tendchen.chinesewords.data.model.HardCategory
import com.tendchen.chinesewords.data.model.QuestionType
import com.tendchen.chinesewords.data.model.SchoolGrade
import com.tendchen.chinesewords.data.model.SentenceUsageQuestion
import com.tendchen.chinesewords.data.model.TextbookPublisher
import com.tendchen.chinesewords.data.model.TypoQuestion
import com.tendchen.chinesewords.data.model.WordQuestion
import com.tendchen.chinesewords.data.model.ZhuyinQuestion

object QuestionBank {

    private val publishersCycle = TextbookPublisher.specificPublishers

    private fun assignPublisherIfElementary(questions: List<WordQuestion>): List<WordQuestion> {
        var idx = 0
        return questions.map { q ->
            if (q.difficulty == Difficulty.NORMAL && q.publisher == TextbookPublisher.MIXED) {
                val pub = publishersCycle[idx % publishersCycle.size]
                idx++
                when (q) {
                    is ZhuyinQuestion -> q.copy(
                        publisher = pub,
                        isPolyphone = q.isPolyphone || q.focusTag.contains("多音字")
                    )
                    is TypoQuestion -> q.copy(publisher = pub)
                    is SentenceUsageQuestion -> q.copy(publisher = pub)
                }
            } else if (q is ZhuyinQuestion && q.focusTag.contains("多音字") && !q.isPolyphone) {
                q.copy(isPolyphone = true)
            } else {
                q
            }
        }
    }

    val allQuestions: List<WordQuestion> = buildList {
        addAll(assignPublisherIfElementary(ZhuyinQuestionBank.questions))
        addAll(assignPublisherIfElementary(TypoQuestionBank.questions))
        addAll(assignPublisherIfElementary(SentenceUsageQuestionBank.questions))
        addAll(ElementaryTextbookBank.generatedQuestions)
        addAll(PolyphoneBank.generatedQuestions)
        addAll(JuniorSeniorHighBank.questions)
    }

    private val byIdMap: Map<String, WordQuestion> = allQuestions.associateBy { it.id }

    fun getById(id: String): WordQuestion? = byIdMap[id]

    fun filter(
        type: QuestionType? = null,
        difficulty: Difficulty? = null,
        hardCategory: HardCategory? = null,
        grade: SchoolGrade? = null,
        publisher: TextbookPublisher = TextbookPublisher.MIXED,
        polyphoneOnly: Boolean = false
    ): List<WordQuestion> {
        val exact = allQuestions.filter { q ->
            (type == null || q.type == type) &&
                (difficulty == null || q.difficulty == difficulty) &&
                (hardCategory == null || q.hardCategory == hardCategory) &&
                (grade == null || q.grade == grade) &&
                (!polyphoneOnly || q.isPolyphone) &&
                (publisher == TextbookPublisher.MIXED ||
                    q.publisher == publisher ||
                    (difficulty == Difficulty.HARD && q.publisher == TextbookPublisher.MIXED))
        }
        if (exact.isNotEmpty() || publisher == TextbookPublisher.MIXED) {
            return exact
        }
        // Fallback if a narrow combination (e.g. Junior High + specific publisher) has no tagged entries
        return allQuestions.filter { q ->
            (type == null || q.type == type) &&
                (difficulty == null || q.difficulty == difficulty) &&
                (hardCategory == null || q.hardCategory == hardCategory) &&
                (grade == null || q.grade == grade) &&
                (!polyphoneOnly || q.isPolyphone)
        }
    }

    fun buildMixedExam(
        count: Int = 10,
        type: QuestionType? = null,
        difficulty: Difficulty? = null,
        hardCategory: HardCategory? = null,
        grade: SchoolGrade? = null,
        publisher: TextbookPublisher = TextbookPublisher.MIXED,
        polyphoneOnly: Boolean = false
    ): List<WordQuestion> {
        val pool = filter(
            type = type,
            difficulty = difficulty,
            hardCategory = hardCategory,
            grade = grade,
            publisher = publisher,
            polyphoneOnly = polyphoneOnly
        )
        if (type != null || polyphoneOnly || pool.size <= count) {
            return pool.shuffled().take(count)
        }
        val zhuyin = pool.filter { it.type == QuestionType.ZHUYIN }.shuffled()
        val typo = pool.filter { it.type == QuestionType.TYPO }.shuffled()
        val usage = pool.filter { it.type == QuestionType.SENTENCE_USAGE }.shuffled()

        val result = mutableListOf<WordQuestion>()
        val perBucket = count / 3
        result += zhuyin.take(perBucket)
        result += typo.take(perBucket)
        result += usage.take(perBucket)

        val remainingPool = (zhuyin.drop(perBucket) + typo.drop(perBucket) + usage.drop(perBucket)).shuffled()
        result += remainingPool.take((count - result.size).coerceAtLeast(0))
        return result.shuffled()
    }
}
