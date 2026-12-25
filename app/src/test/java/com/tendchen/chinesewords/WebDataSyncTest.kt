package com.tendchen.chinesewords

import com.tendchen.chinesewords.data.bank.ElementaryTextbookBank
import com.tendchen.chinesewords.data.bank.MiniGameBank
import com.tendchen.chinesewords.data.bank.PolyphoneBank
import com.tendchen.chinesewords.data.bank.QuestionBank
import com.tendchen.chinesewords.data.model.SentenceUsageQuestion
import com.tendchen.chinesewords.data.model.TypoQuestion
import com.tendchen.chinesewords.data.model.ZhuyinQuestion
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import java.io.File

class WebDataSyncTest {

    @Test
    fun exportWebDataBankJs() {
        val sb = StringBuilder()
        sb.appendLine("// Auto-synced from Android QuestionBank / ElementaryTextbookBank / PolyphoneBank / MiniGameBank")
        sb.appendLine("// Total questions: ${QuestionBank.allQuestions.size}, Textbook vocab: ${ElementaryTextbookBank.vocabItems.size}, Polyphones: ${PolyphoneBank.entries.size}")
        sb.appendLine("window.CW_DATA = {")

        // Questions
        sb.appendLine("  questions: [")
        QuestionBank.allQuestions.forEachIndexed { idx, q ->
            val comma = if (idx < QuestionBank.allQuestions.lastIndex) "," else ""
            val gradeStr = q.grade?.name?.let { jsonStr(it) } ?: "null"
            val gradeLabel = q.grade?.label?.let { jsonStr(it) } ?: "null"
            val gradeShort = q.grade?.shortLabel?.let { jsonStr(it) } ?: "null"
            val pubFields = "\"publisher\":${jsonStr(q.publisher.name)},\"publisherLabel\":${jsonStr(q.publisher.label)},\"publisherShort\":${jsonStr(q.publisher.shortLabel)},\"isPolyphone\":${q.isPolyphone},"
            when (q) {
                is ZhuyinQuestion -> {
                    sb.append("    {")
                    sb.append("\"id\":${jsonStr(q.id)},")
                    sb.append("\"type\":\"ZHUYIN\",")
                    sb.append("\"difficulty\":${jsonStr(q.difficulty.name)},")
                    sb.append("\"hardCategory\":${jsonStr(q.hardCategory.name)},")
                    sb.append("\"grade\":$gradeStr,\"gradeLabel\":$gradeLabel,\"gradeShort\":$gradeShort,")
                    sb.append(pubFields)
                    sb.append("\"promptSentence\":${jsonStr(q.promptSentence)},")
                    sb.append("\"targetWord\":${jsonStr(q.targetWord)},")
                    sb.append("\"targetChar\":${jsonStr(q.targetChar)},")
                    sb.append("\"options\":${jsonStrList(q.options)},")
                    sb.append("\"correctIndex\":${q.correctIndex},")
                    sb.append("\"explanation\":${jsonStr(q.explanation)},")
                    sb.append("\"focusTag\":${jsonStr(q.focusTag)}")
                    sb.appendLine("}$comma")
                }
                is TypoQuestion -> {
                    sb.append("    {")
                    sb.append("\"id\":${jsonStr(q.id)},")
                    sb.append("\"type\":\"TYPO\",")
                    sb.append("\"difficulty\":${jsonStr(q.difficulty.name)},")
                    sb.append("\"hardCategory\":${jsonStr(q.hardCategory.name)},")
                    sb.append("\"grade\":$gradeStr,\"gradeLabel\":$gradeLabel,\"gradeShort\":$gradeShort,")
                    sb.append(pubFields)
                    sb.append("\"sentenceWithTypo\":${jsonStr(q.sentenceWithTypo)},")
                    sb.append("\"wrongChar\":${jsonStr(q.wrongChar)},")
                    sb.append("\"correctChar\":${jsonStr(q.correctChar)},")
                    sb.append("\"correctWord\":${jsonStr(q.correctWord)},")
                    sb.append("\"wrongCharIndex\":${q.wrongCharIndex},")
                    sb.append("\"correctedSentence\":${jsonStr(q.correctedSentence)},")
                    sb.append("\"explanation\":${jsonStr(q.explanation)},")
                    sb.append("\"focusTag\":${jsonStr(q.focusTag)}")
                    sb.appendLine("}$comma")
                }
                is SentenceUsageQuestion -> {
                    sb.append("    {")
                    sb.append("\"id\":${jsonStr(q.id)},")
                    sb.append("\"type\":\"SENTENCE_USAGE\",")
                    sb.append("\"difficulty\":${jsonStr(q.difficulty.name)},")
                    sb.append("\"hardCategory\":${jsonStr(q.hardCategory.name)},")
                    sb.append("\"grade\":$gradeStr,\"gradeLabel\":$gradeLabel,\"gradeShort\":$gradeShort,")
                    sb.append(pubFields)
                    sb.append("\"targetWord\":${jsonStr(q.targetWord)},")
                    sb.append("\"wordMeaning\":${jsonStr(q.wordMeaning)},")
                    sb.append("\"sentences\":${jsonStrList(q.sentences)},")
                    sb.append("\"correctIndex\":${q.correctIndex},")
                    sb.append("\"explanation\":${jsonStr(q.explanation)},")
                    sb.append("\"focusTag\":${jsonStr(q.focusTag)}")
                    sb.appendLine("}$comma")
                }
            }
        }
        sb.appendLine("  ],")

        // Textbook Vocab (90 items across 康軒 / 南一 / 翰林)
        sb.appendLine("  textbookVocab: [")
        ElementaryTextbookBank.vocabItems.forEachIndexed { idx, v ->
            val comma = if (idx < ElementaryTextbookBank.vocabItems.lastIndex) "," else ""
            sb.append("    {")
            sb.append("\"id\":${jsonStr(v.id)},")
            sb.append("\"grade\":${jsonStr(v.grade.name)},")
            sb.append("\"gradeLabel\":${jsonStr(v.grade.label)},")
            sb.append("\"gradeShort\":${jsonStr(v.grade.shortLabel)},")
            sb.append("\"publisher\":${jsonStr(v.publisher.name)},")
            sb.append("\"publisherLabel\":${jsonStr(v.publisher.label)},")
            sb.append("\"publisherShort\":${jsonStr(v.publisher.shortLabel)},")
            sb.append("\"character\":${jsonStr(v.character)},")
            sb.append("\"zhuyin\":${jsonStr(v.zhuyin)},")
            sb.append("\"radical\":${jsonStr(v.radical)},")
            sb.append("\"strokeCount\":${v.strokeCount},")
            sb.append("\"words\":${jsonStrList(v.words)},")
            sb.append("\"exampleSentence\":${jsonStr(v.exampleSentence)},")
            sb.append("\"meaningTip\":${jsonStr(v.meaningTip)}")
            sb.appendLine("}$comma")
        }
        sb.appendLine("  ],")

        // Polyphones (24 entries)
        sb.appendLine("  polyphones: [")
        PolyphoneBank.entries.forEachIndexed { idx, p ->
            val comma = if (idx < PolyphoneBank.entries.lastIndex) "," else ""
            val readingsJson = p.readings.joinToString(prefix = "[", postfix = "]") { r ->
                "{\"zhuyin\":${jsonStr(r.zhuyin)},\"meaning\":${jsonStr(r.meaning)},\"words\":${jsonStrList(r.words)},\"exampleSentence\":${jsonStr(r.exampleSentence)}}"
            }
            sb.append("    {")
            sb.append("\"id\":${jsonStr(p.id)},")
            sb.append("\"character\":${jsonStr(p.character)},")
            sb.append("\"difficulty\":${jsonStr(p.difficulty.name)},")
            sb.append("\"publisher\":${jsonStr(p.publisher.name)},")
            sb.append("\"publisherLabel\":${jsonStr(p.publisher.label)},")
            sb.append("\"publisherShort\":${jsonStr(p.publisher.shortLabel)},")
            sb.append("\"readings\":$readingsJson,")
            sb.append("\"tip\":${jsonStr(p.tip)}")
            sb.appendLine("}$comma")
        }
        sb.appendLine("  ],")

        // Mini-games
        sb.appendLine("  miniGames: {")
        sb.appendLine("    zhuyinPairs: [")
        MiniGameBank.zhuyinPairs.forEachIndexed { idx, p ->
            val comma = if (idx < MiniGameBank.zhuyinPairs.lastIndex) "," else ""
            sb.append("      {")
            sb.append("\"id\":${jsonStr(p.id)},\"displayWord\":${jsonStr(p.displayWord)},")
            sb.append("\"targetChar\":${jsonStr(p.targetChar)},\"zhuyin\":${jsonStr(p.zhuyin)},")
            sb.append("\"tip\":${jsonStr(p.tip)},\"isHard\":${p.isHard}")
            sb.appendLine("}$comma")
        }
        sb.appendLine("    ],")

        sb.appendLine("    typoWhackItems: [")
        MiniGameBank.typoWhackItems.forEachIndexed { idx, t ->
            val comma = if (idx < MiniGameBank.typoWhackItems.lastIndex) "," else ""
            sb.append("      {")
            sb.append("\"id\":${jsonStr(t.id)},\"wrongWord\":${jsonStr(t.wrongWord)},")
            sb.append("\"correctWord\":${jsonStr(t.correctWord)},\"wrongChar\":${jsonStr(t.wrongChar)},")
            sb.append("\"correctChar\":${jsonStr(t.correctChar)},\"tip\":${jsonStr(t.tip)},")
            sb.append("\"isHard\":${t.isHard}")
            sb.appendLine("}$comma")
        }
        sb.appendLine("    ],")

        sb.appendLine("    correctWordsPool: ${jsonStrList(MiniGameBank.correctWordsPool)},")

        sb.appendLine("    meaningLinkPairs: [")
        MiniGameBank.meaningLinkPairs.forEachIndexed { idx, m ->
            val comma = if (idx < MiniGameBank.meaningLinkPairs.lastIndex) "," else ""
            sb.append("      {")
            sb.append("\"id\":${jsonStr(m.id)},\"word\":${jsonStr(m.word)},")
            sb.append("\"meaning\":${jsonStr(m.meaning)},\"isHard\":${m.isHard}")
            sb.appendLine("}$comma")
        }
        sb.appendLine("    ]")
        sb.appendLine("  }")
        sb.appendLine("};")

        val cwd = File(System.getProperty("user.dir") ?: ".")
        val projectRoot = if (cwd.name == "app" && File(cwd.parentFile, "settings.gradle.kts").exists()) {
            cwd.parentFile
        } else {
            cwd
        }
        val webDir = File(projectRoot, "web").apply { mkdirs() }
        val outFile = File(webDir, "data.js")
        outFile.writeText(sb.toString(), Charsets.UTF_8)

        assertTrue("web/data.js should exist", outFile.exists() && outFile.length() > 20_000)
        assertTrue("Expected at least 280 questions, got ${QuestionBank.allQuestions.size}", QuestionBank.allQuestions.size >= 280)
        assertEquals(90, ElementaryTextbookBank.vocabItems.size)
        assertEquals(24, PolyphoneBank.entries.size)
    }

    private fun jsonStr(value: String): String {
        val escaped = value
            .replace("\\", "\\\\")
            .replace("\"", "\\\"")
            .replace("\n", "\\n")
            .replace("\r", "\\r")
            .replace("\t", "\\t")
        return "\"$escaped\""
    }

    private fun jsonStrList(items: List<String>): String =
        items.joinToString(prefix = "[", postfix = "]") { jsonStr(it) }
}
