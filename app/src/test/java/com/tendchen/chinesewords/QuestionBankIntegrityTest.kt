package com.tendchen.chinesewords

import com.tendchen.chinesewords.data.bank.ElementaryTextbookBank
import com.tendchen.chinesewords.data.bank.JuniorSeniorHighBank
import com.tendchen.chinesewords.data.bank.MiniGameBank
import com.tendchen.chinesewords.data.bank.PolyphoneBank
import com.tendchen.chinesewords.data.bank.QuestionBank
import com.tendchen.chinesewords.data.model.Difficulty
import com.tendchen.chinesewords.data.model.HardCategory
import com.tendchen.chinesewords.data.model.QuestionType
import com.tendchen.chinesewords.data.model.SchoolGrade
import com.tendchen.chinesewords.data.model.SentenceUsageQuestion
import com.tendchen.chinesewords.data.model.TextbookPublisher
import com.tendchen.chinesewords.data.model.TypoQuestion
import com.tendchen.chinesewords.data.model.ZhuyinQuestion
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class QuestionBankIntegrityTest {

    @Test
    fun allQuestionIdsAreUniqueAndTotalCountExceeds280() {
        val all = QuestionBank.allQuestions
        assertTrue("Expected at least 280 questions, got ${all.size}", all.size >= 280)
        val ids = all.map { it.id }
        assertEquals("Duplicate question IDs found", ids.size, ids.toSet().size)
    }

    @Test
    fun allZhuyinQuestionsAreValid() {
        QuestionBank.allQuestions.filterIsInstance<ZhuyinQuestion>().forEach { q ->
            assertEquals("Expected 4 options for ${q.id}", 4, q.options.size)
            assertEquals("Duplicate Zhuyin options in ${q.id}", 4, q.options.toSet().size)
            assertTrue("Invalid correctIndex for ${q.id}", q.correctIndex in 0..3)
            assertTrue("Target char missing in prompt for ${q.id}", q.promptSentence.contains(q.targetChar))
            assertTrue(
                "Bracketed target char missing in prompt for ${q.id}: ${q.promptSentence}",
                q.promptSentence.contains("「${q.targetChar}」")
            )
            val openCount = q.promptSentence.count { it == '「' }
            val closeCount = q.promptSentence.count { it == '」' }
            assertEquals("Mismatched brackets in ${q.id}", openCount, closeCount)
        }
    }

    @Test
    fun allTypoQuestionsHaveUniqueWrongCharAndCorrectWord() {
        QuestionBank.allQuestions.filterIsInstance<TypoQuestion>().forEach { q ->
            assertEquals("wrongChar must be 1 char for ${q.id}", 1, q.wrongChar.length)
            assertEquals("correctChar must be 1 char for ${q.id}", 1, q.correctChar.length)
            assertNotEquals("wrongChar equals correctChar in ${q.id}", q.wrongChar, q.correctChar)

            val occurrences = q.sentenceWithTypo.count { it.toString() == q.wrongChar }
            assertEquals(
                "wrongChar '${q.wrongChar}' should appear exactly once in '${q.sentenceWithTypo}' (${q.id})",
                1,
                occurrences
            )
            assertTrue(
                "Corrected sentence '${q.correctedSentence}' should contain '${q.correctWord}' (${q.id})",
                q.correctedSentence.contains(q.correctWord)
            )
        }
    }

    @Test
    fun allSentenceUsageQuestionsContainTargetWordInEverySentence() {
        QuestionBank.allQuestions.filterIsInstance<SentenceUsageQuestion>().forEach { q ->
            assertEquals("Expected 4 sentences for ${q.id}", 4, q.sentences.size)
            assertTrue("Invalid correctIndex for ${q.id}", q.correctIndex in 0..3)
            q.sentences.forEachIndexed { idx, s ->
                assertTrue(
                    "Sentence #$idx in ${q.id} does not contain targetWord '${q.targetWord}': $s",
                    s.contains(q.targetWord)
                )
            }
        }
    }

    @Test
    fun elementaryTextbookCoversGrades1Through6AndAllThreePublishers() {
        SchoolGrade.elementaryGrades.forEach { grade ->
            val items = ElementaryTextbookBank.byGrade(grade, TextbookPublisher.MIXED)
            assertTrue("Expected at least 15 vocab items for $grade", items.size >= 15)
            TextbookPublisher.specificPublishers.forEach { pub ->
                val pubItems = ElementaryTextbookBank.byGrade(grade, pub)
                assertTrue("Expected at least 5 vocab items for $grade $pub", pubItems.size >= 5)
            }
            items.forEach { item ->
                assertTrue(
                    "Character '${item.character}' missing in sentence '${item.exampleSentence}' (${item.id})",
                    item.exampleSentence.contains(item.character)
                )
                assertEquals("Need 3 distinct distractors for ${item.id}", 3, item.distractorZhuyins.toSet().size)
                assertTrue("Distractor collides with answer in ${item.id}", item.zhuyin !in item.distractorZhuyins)
            }
        }
    }

    @Test
    fun polyphoneBankIsRichAndValid() {
        assertTrue("Expected at least 24 polyphone entries", PolyphoneBank.entries.size >= 24)
        assertTrue("Expected at least 50 generated polyphone questions", PolyphoneBank.generatedQuestions.size >= 50)
        PolyphoneBank.entries.forEach { entry ->
            assertTrue("Polyphone ${entry.character} needs >= 2 readings", entry.readings.size >= 2)
            assertEquals(
                "Duplicate readings for ${entry.character}",
                entry.readings.size,
                entry.readings.map { it.zhuyin }.toSet().size
            )
            entry.readings.forEach { r ->
                assertTrue(
                    "Char '${entry.character}' missing in '${r.exampleSentence}'",
                    r.exampleSentence.contains(entry.character)
                )
            }
        }
        assertTrue("Expected >= 65 total polyphone questions", QuestionBank.filter(polyphoneOnly = true).size >= 65)
    }

    @Test
    fun eachPublisherHasAllThreeQuestionTypes() {
        TextbookPublisher.specificPublishers.forEach { pub ->
            val pool = QuestionBank.filter(difficulty = Difficulty.NORMAL, publisher = pub)
            assertTrue("$pub missing ZHUYIN", pool.any { it.type == QuestionType.ZHUYIN })
            assertTrue("$pub missing TYPO", pool.any { it.type == QuestionType.TYPO })
            assertTrue("$pub missing SENTENCE_USAGE", pool.any { it.type == QuestionType.SENTENCE_USAGE })
        }
    }

    @Test
    fun juniorAndSeniorHighCoverAllSixAdvanceGrades() {
        val advanceGrades = SchoolGrade.juniorHighGrades + SchoolGrade.seniorHighGrades
        advanceGrades.forEach { grade ->
            val gradeQuestions = JuniorSeniorHighBank.questions.filter { it.grade == grade }
            assertTrue("Expected at least 6 questions for $grade", gradeQuestions.size >= 6)
            assertTrue("Missing ZHUYIN in $grade", gradeQuestions.any { it.type == QuestionType.ZHUYIN })
            assertTrue("Missing TYPO in $grade", gradeQuestions.any { it.type == QuestionType.TYPO })
            assertTrue("Missing SENTENCE_USAGE in $grade", gradeQuestions.any { it.type == QuestionType.SENTENCE_USAGE })
        }
    }

    @Test
    fun hardQuestionsCoverAllFourHardCategories() {
        val hard = QuestionBank.filter(difficulty = Difficulty.HARD)
        assertTrue(hard.all { it.hardCategory != HardCategory.NONE })
        assertTrue(hard.count { it.hardCategory == HardCategory.COMMON_TRAP } >= 25)
        assertTrue(hard.count { it.hardCategory == HardCategory.RARE_WORD } >= 10)
        assertTrue(hard.count { it.hardCategory == HardCategory.JUNIOR_HIGH } >= 18)
        assertTrue(hard.count { it.hardCategory == HardCategory.SENIOR_HIGH } >= 18)
    }

    @Test
    fun miniGameBanksHaveEnoughEntriesForBothDifficulties() {
        assertTrue(MiniGameBank.zhuyinPairs.count { !it.isHard } >= 6)
        assertTrue(MiniGameBank.zhuyinPairs.count { it.isHard } >= 6)
        assertTrue(MiniGameBank.typoWhackItems.count { !it.isHard } >= 8)
        assertTrue(MiniGameBank.typoWhackItems.count { it.isHard } >= 8)
        assertTrue(MiniGameBank.correctWordsPool.size >= 10)
        assertTrue(MiniGameBank.meaningLinkPairs.count { !it.isHard } >= 8)
        assertTrue(MiniGameBank.meaningLinkPairs.count { it.isHard } >= 8)
    }
}
