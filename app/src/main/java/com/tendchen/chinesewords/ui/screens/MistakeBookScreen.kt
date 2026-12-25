package com.tendchen.chinesewords.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.DeleteOutline
import androidx.compose.material.icons.rounded.ExpandLess
import androidx.compose.material.icons.rounded.ExpandMore
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.TaskAlt
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.tendchen.chinesewords.data.model.MistakeRecord
import com.tendchen.chinesewords.data.model.QuestionType
import com.tendchen.chinesewords.data.model.SentenceUsageQuestion
import com.tendchen.chinesewords.data.model.TypoQuestion
import com.tendchen.chinesewords.data.model.WordQuestion
import com.tendchen.chinesewords.data.model.ZhuyinQuestion
import com.tendchen.chinesewords.data.repository.ProgressRepository
import com.tendchen.chinesewords.ui.components.QuestionTagRow
import com.tendchen.chinesewords.ui.components.SpeakPillButton
import com.tendchen.chinesewords.ui.theme.BossCrimson
import com.tendchen.chinesewords.ui.theme.BossCrimsonSoft
import com.tendchen.chinesewords.ui.theme.CorrectGreen
import com.tendchen.chinesewords.ui.theme.CorrectGreenContainer
import com.tendchen.chinesewords.ui.theme.UsagePurple

private enum class MistakeStatusFilter(val label: String) {
    ACTIVE("待複習"),
    MASTERED("已精熟"),
    ALL("全部")
}

@Composable
fun MistakeBookScreen(
    allMistakeEntries: List<Pair<MistakeRecord, WordQuestion>>,
    onStartMistakeDrill: (List<WordQuestion>) -> Unit,
    onToggleMastered: (String) -> Unit,
    onRemoveMistake: (String) -> Unit,
    onSpeak: (String) -> Unit,
    onGoPractice: () -> Unit,
    modifier: Modifier = Modifier
) {
    var statusFilter by remember { mutableStateOf(MistakeStatusFilter.ACTIVE) }
    var typeFilter by remember { mutableStateOf<QuestionType?>(null) }

    val activeItems = remember(allMistakeEntries) { allMistakeEntries.filter { !it.first.mastered } }
    val masteredItems = remember(allMistakeEntries) { allMistakeEntries.filter { it.first.mastered } }

    val filteredItems = remember(allMistakeEntries, statusFilter, typeFilter) {
        allMistakeEntries.filter { (rec, q) ->
            val statusOk = when (statusFilter) {
                MistakeStatusFilter.ACTIVE -> !rec.mastered
                MistakeStatusFilter.MASTERED -> rec.mastered
                MistakeStatusFilter.ALL -> true
            }
            val typeOk = typeFilter == null || q.type == typeFilter
            statusOk && typeOk
        }
    }

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        // Summary Card
        item {
            Card(
                shape = RoundedCornerShape(22.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(18.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Text(
                        text = "專屬錯題複習本",
                        style = MaterialTheme.typography.headlineMedium,
                        fontWeight = FontWeight.ExtraBold
                    )
                    Text(
                        text = "測驗與練習中答錯的題目會自動記錄在這裡，依照常錯次數排序。連續答對 ${ProgressRepository.MASTERY_STREAK_REQUIRED} 次就能升級成「已精熟」喔！",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        MistakeStatBox(
                            label = "待複習錯題",
                            value = "${activeItems.size} 題",
                            accent = BossCrimson,
                            bg = BossCrimsonSoft,
                            modifier = Modifier.weight(1f)
                        )
                        MistakeStatBox(
                            label = "已精熟題目",
                            value = "${masteredItems.size} 題",
                            accent = CorrectGreen,
                            bg = CorrectGreenContainer,
                            modifier = Modifier.weight(1f)
                        )
                    }

                    if (activeItems.isNotEmpty()) {
                        Button(
                            onClick = { onStartMistakeDrill(activeItems.map { it.second }) },
                            colors = ButtonDefaults.buttonColors(containerColor = BossCrimson),
                            shape = RoundedCornerShape(16.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(50.dp)
                        ) {
                            Icon(Icons.Rounded.PlayArrow, contentDescription = null)
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(
                                text = "開始錯題特訓（重複練習 ${activeItems.size} 題）",
                                fontWeight = FontWeight.ExtraBold
                            )
                        }
                    } else if (allMistakeEntries.isNotEmpty()) {
                        OutlinedButton(
                            onClick = { onStartMistakeDrill(allMistakeEntries.map { it.second }) },
                            shape = RoundedCornerShape(16.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(48.dp)
                        ) {
                            Icon(Icons.Rounded.Refresh, contentDescription = null)
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("重溫全部歷史錯題 (${allMistakeEntries.size} 題)", fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }
        }

        // Filters
        if (allMistakeEntries.isNotEmpty()) {
            item {
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        MistakeStatusFilter.entries.forEach { st ->
                            FilterChip(
                                selected = statusFilter == st,
                                onClick = { statusFilter = st },
                                label = { Text(st.label, fontWeight = FontWeight.Bold) }
                            )
                        }
                    }
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        item {
                            FilterChip(
                                selected = typeFilter == null,
                                onClick = { typeFilter = null },
                                label = { Text("全部題型") }
                            )
                        }
                        items(QuestionType.entries) { qt ->
                            FilterChip(
                                selected = typeFilter == qt,
                                onClick = { typeFilter = qt },
                                label = { Text(qt.shortLabel) }
                            )
                        }
                    }
                }
            }
        }

        if (filteredItems.isEmpty()) {
            item {
                Surface(
                    shape = RoundedCornerShape(20.dp),
                    color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(28.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.TaskAlt,
                            contentDescription = null,
                            tint = CorrectGreen,
                            modifier = Modifier.size(54.dp)
                        )
                        Text(
                            text = if (allMistakeEntries.isEmpty()) {
                                "太棒了！目前還沒有任何錯題紀錄"
                            } else {
                                "這個分類目前沒有待複習的題目！"
                            },
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.ExtraBold,
                            textAlign = TextAlign.Center
                        )
                        Text(
                            text = "去做測驗或挑戰難題，答錯的題目都會自動收錄到這裡方便複習。",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            textAlign = TextAlign.Center
                        )
                        if (allMistakeEntries.isEmpty()) {
                            Button(
                                onClick = onGoPractice,
                                shape = RoundedCornerShape(14.dp)
                            ) {
                                Text("馬上開始練習", fontWeight = FontWeight.Bold)
                            }
                        }
                    }
                }
            }
        } else {
            items(filteredItems, key = { it.first.questionId }) { (record, question) ->
                MistakeItemCard(
                    record = record,
                    question = question,
                    onPracticeSingle = { onStartMistakeDrill(listOf(question)) },
                    onToggleMastered = { onToggleMastered(record.questionId) },
                    onRemove = { onRemoveMistake(record.questionId) },
                    onSpeak = onSpeak
                )
            }
        }

        item { Spacer(modifier = Modifier.height(8.dp)) }
    }
}

@Composable
private fun MistakeStatBox(
    label: String,
    value: String,
    accent: Color,
    bg: Color,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier,
        color = bg,
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(value, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.ExtraBold, color = accent)
            Text(label, style = MaterialTheme.typography.labelMedium, color = accent.copy(alpha = 0.85f))
        }
    }
}

@Composable
private fun MistakeItemCard(
    record: MistakeRecord,
    question: WordQuestion,
    onPracticeSingle: () -> Unit,
    onToggleMastered: () -> Unit,
    onRemove: () -> Unit,
    onSpeak: (String) -> Unit
) {
    var expanded by remember(record.questionId) { mutableStateOf(false) }

    val summaryTitle = when (question) {
        is ZhuyinQuestion -> "「${question.targetWord}」的「${question.targetChar}」➜ ${question.options[question.correctIndex]}"
        is TypoQuestion -> "${question.wrongChar} ➜ ${question.correctChar}（正確詞語：${question.correctWord}）"
        is SentenceUsageQuestion -> "詞語造句：${question.targetWord}"
    }

    Surface(
        onClick = { expanded = !expanded },
        shape = RoundedCornerShape(18.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(
            1.dp,
            if (record.mastered) CorrectGreen.copy(alpha = 0.4f) else BossCrimson.copy(alpha = 0.35f)
        ),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Surface(color = BossCrimsonSoft, shape = RoundedCornerShape(50)) {
                        Text(
                            text = "錯 ${record.wrongCount} 次",
                            color = BossCrimson,
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.ExtraBold,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 3.dp)
                        )
                    }
                    if (record.mastered) {
                        Surface(color = CorrectGreenContainer, shape = RoundedCornerShape(50)) {
                            Text(
                                text = "已精熟",
                                color = CorrectGreen,
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = FontWeight.ExtraBold,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 3.dp)
                            )
                        }
                    } else {
                        Surface(color = MaterialTheme.colorScheme.surfaceVariant, shape = RoundedCornerShape(50)) {
                            Text(
                                text = "精熟進度 ${record.reviewCorrectStreak}/${ProgressRepository.MASTERY_STREAK_REQUIRED}",
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                            )
                        }
                    }
                }
                Icon(
                    imageVector = if (expanded) Icons.Rounded.ExpandLess else Icons.Rounded.ExpandMore,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            QuestionTagRow(question = question)

            Text(
                text = summaryTitle,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.ExtraBold
            )

            AnimatedVisibility(visible = expanded) {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    when (question) {
                        is ZhuyinQuestion -> Text(
                            text = "例句：${question.promptSentence}",
                            style = MaterialTheme.typography.bodyMedium
                        )
                        is TypoQuestion -> Text(
                            text = "正確句子：${question.correctedSentence}",
                            style = MaterialTheme.typography.bodyMedium,
                            fontWeight = FontWeight.SemiBold
                        )
                        is SentenceUsageQuestion -> {
                            Text(
                                text = "詞義：${question.wordMeaning}",
                                style = MaterialTheme.typography.bodyMedium,
                                fontWeight = FontWeight.Bold,
                                color = UsagePurple
                            )
                            Text(
                                text = "正確造句：${question.sentences[question.correctIndex]}",
                                style = MaterialTheme.typography.bodyMedium
                            )
                        }
                    }

                    Text(
                        text = question.explanation,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )

                    val speakContent = when (question) {
                        is ZhuyinQuestion -> "${question.targetWord}。${question.promptSentence}。${question.explanation}"
                        is TypoQuestion -> "${question.correctWord}。${question.correctedSentence}。${question.explanation}"
                        is SentenceUsageQuestion -> "${question.targetWord}。${question.wordMeaning}。${question.sentences[question.correctIndex]}"
                    }
                    SpeakPillButton(
                        label = "語音朗讀複習",
                        onClick = { onSpeak(speakContent) }
                    )

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Button(
                            onClick = onPracticeSingle,
                            shape = RoundedCornerShape(12.dp),
                            contentPadding = PaddingValues(horizontal = 14.dp, vertical = 6.dp)
                        ) {
                            Text("重練這題", fontWeight = FontWeight.Bold)
                        }
                        TextButton(onClick = onToggleMastered) {
                            Icon(
                                imageVector = Icons.Rounded.CheckCircle,
                                contentDescription = null,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(if (record.mastered) "移回待複習" else "標記已精熟")
                        }
                        Spacer(modifier = Modifier.weight(1f))
                        TextButton(onClick = onRemove) {
                            Icon(
                                imageVector = Icons.Rounded.DeleteOutline,
                                contentDescription = "刪除",
                                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.size(18.dp)
                            )
                        }
                    }
                }
            }
        }
    }
}
