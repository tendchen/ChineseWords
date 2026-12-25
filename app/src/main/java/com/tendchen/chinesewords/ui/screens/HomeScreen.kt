package com.tendchen.chinesewords.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.FactCheck
import androidx.compose.material.icons.automirrored.rounded.MenuBook
import androidx.compose.material.icons.rounded.AutoStories
import androidx.compose.material.icons.rounded.Bolt
import androidx.compose.material.icons.rounded.EditNote
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material.icons.rounded.LocalFireDepartment
import androidx.compose.material.icons.rounded.RecordVoiceOver
import androidx.compose.material.icons.rounded.School
import androidx.compose.material.icons.rounded.Spellcheck
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.tendchen.chinesewords.data.model.Difficulty
import com.tendchen.chinesewords.data.model.QuestionType
import com.tendchen.chinesewords.data.model.ScoreRecord
import com.tendchen.chinesewords.data.model.TextbookPublisher
import com.tendchen.chinesewords.data.model.UserProgressSnapshot
import com.tendchen.chinesewords.ui.components.CircledInfoIconButton
import com.tendchen.chinesewords.ui.theme.AmberSecondary
import com.tendchen.chinesewords.ui.theme.BossCrimson
import com.tendchen.chinesewords.ui.theme.BossCrimsonSoft
import com.tendchen.chinesewords.ui.theme.GoldStar
import com.tendchen.chinesewords.ui.theme.JadePrimary
import com.tendchen.chinesewords.ui.theme.TypoOrange
import com.tendchen.chinesewords.ui.theme.TypoOrangeSoft
import com.tendchen.chinesewords.ui.theme.UsagePurple
import com.tendchen.chinesewords.ui.theme.UsagePurpleSoft
import com.tendchen.chinesewords.ui.theme.ZhuyinBlue
import com.tendchen.chinesewords.ui.theme.ZhuyinBlueSoft
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun HomeScreen(
    progress: UserProgressSnapshot,
    selectedPublisher: TextbookPublisher,
    onSelectPublisher: (TextbookPublisher) -> Unit,
    onStartPractice: (QuestionType?, Difficulty?) -> Unit,
    onStartQuiz: (QuestionType?, Difficulty?, Boolean) -> Unit,
    onStartCompetition: (Difficulty?) -> Unit,
    onOpenTextbook: () -> Unit,
    onOpenPolyphones: () -> Unit,
    onOpenMistakes: () -> Unit,
    onOpenHardChallenge: () -> Unit,
    onOpenInfo: () -> Unit,
    modifier: Modifier = Modifier
) {
    var showQuizPicker by remember { mutableStateOf(false) }

    val studentRank = when {
        progress.totalCorrect >= 120 -> "國學小博士"
        progress.totalCorrect >= 70 -> "國字小狀元"
        progress.totalCorrect >= 35 -> "字音字形高手"
        progress.totalCorrect >= 12 -> "詞語探險家"
        else -> "國字小萌新"
    }

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Hero Banner
        item {
            Card(
                shape = RoundedCornerShape(24.dp),
                elevation = CardDefaults.cardElevation(defaultElevation = 3.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(
                            Brush.linearGradient(
                                colors = listOf(JadePrimary, Color(0xFF15A98E))
                            )
                        )
                        .padding(20.dp)
                ) {
                    Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
                        Row(
                            verticalAlignment = Alignment.Top,
                            horizontalArrangement = Arrangement.SpaceBetween,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "國字小達人",
                                    style = MaterialTheme.typography.headlineLarge,
                                    color = Color.White
                                )
                                Text(
                                    text = "國小 1~6 年級課本生字・語音朗讀・國高中先修",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = Color.White.copy(alpha = 0.9f)
                                )
                            }
                            Spacer(modifier = Modifier.width(8.dp))
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Surface(
                                    color = Color.White.copy(alpha = 0.22f),
                                    shape = RoundedCornerShape(16.dp)
                                ) {
                                    Row(
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 7.dp),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(5.dp)
                                    ) {
                                        Icon(
                                            imageVector = Icons.Rounded.School,
                                            contentDescription = null,
                                            tint = Color(0xFFFFE082),
                                            modifier = Modifier.size(16.dp)
                                        )
                                        Text(
                                            text = studentRank,
                                            color = Color.White,
                                            fontWeight = FontWeight.ExtraBold,
                                            style = MaterialTheme.typography.labelMedium
                                        )
                                    }
                                }
                                CircledInfoIconButton(onClick = onOpenInfo)
                            }
                        }

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            HeroStatTile(
                                label = "累計答題",
                                value = "${progress.totalAnswered} 題",
                                modifier = Modifier.weight(1f)
                            )
                            HeroStatTile(
                                label = "平均正確率",
                                value = "${progress.accuracyPercent}%",
                                modifier = Modifier.weight(1f)
                            )
                            HeroStatTile(
                                label = "競賽最高",
                                value = "${progress.bestCompetitionScore} 分",
                                modifier = Modifier.weight(1f)
                            )
                        }
                    }
                }
            }
        }

        // Publisher Selector Card (混合 / 康軒 / 南一 / 翰林)
        item {
            Surface(
                shape = RoundedCornerShape(18.dp),
                color = MaterialTheme.colorScheme.surface,
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.35f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "課本版本選擇",
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.ExtraBold
                        )
                        Text(
                            text = "目前：${selectedPublisher.label}",
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.Bold,
                            color = JadePrimary
                        )
                    }
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        items(TextbookPublisher.entries) { pub ->
                            FilterChip(
                                selected = selectedPublisher == pub,
                                onClick = { onSelectPublisher(pub) },
                                label = { Text(pub.label, fontWeight = FontWeight.Bold) }
                            )
                        }
                    }
                }
            }
        }

        // Mistake reminder banner if any active mistakes exist
        if (progress.activeMistakeCount > 0) {
            item {
                Surface(
                    onClick = onOpenMistakes,
                    shape = RoundedCornerShape(18.dp),
                    color = BossCrimsonSoft,
                    border = BorderStroke(1.5.dp, BossCrimson.copy(alpha = 0.35f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(42.dp)
                                .clip(CircleShape)
                                .background(BossCrimson),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.EditNote,
                                contentDescription = null,
                                tint = Color.White
                            )
                        }
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "你有 ${progress.activeMistakeCount} 題常錯題等待複習！",
                                style = MaterialTheme.typography.titleMedium,
                                color = BossCrimson,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = "點我進入錯題本，重複練習直到精熟",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }
        }

        // Main Modes Section
        item {
            Text(
                text = "選擇學習模式",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.ExtraBold
            )
        }

        item {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                ModeActionCard(
                    title = "自由練習模式",
                    subtitle = "附提示與詳細解析，不限時間輕鬆學",
                    badgeText = "適合暖身",
                    icon = Icons.AutoMirrored.Rounded.MenuBook,
                    accentColor = JadePrimary,
                    onClick = { onStartPractice(null, Difficulty.NORMAL) }
                )
                ModeActionCard(
                    title = "正式測驗模式",
                    subtitle = "10 題綜合評分（滿分 100 分），自動收錄錯題",
                    badgeText = if (progress.bestQuizScore > 0) "最佳 ${progress.bestQuizScore} 分" else "計分評等",
                    icon = Icons.AutoMirrored.Rounded.FactCheck,
                    accentColor = ZhuyinBlue,
                    onClick = { showQuizPicker = true }
                )
                ModeActionCard(
                    title = "極速競賽模式",
                    subtitle = "90 秒限時挑戰＋3 顆愛心＋連擊倍率加分！",
                    badgeText = if (progress.bestCompetitionScore > 0) "最高 ${progress.bestCompetitionScore}" else "限時搶分",
                    icon = Icons.Rounded.Bolt,
                    accentColor = AmberSecondary,
                    onClick = { onStartCompetition(null) }
                )
            }
        }

        // Three Core Question Types Quick Practice
        item {
            Text(
                text = "三大題型專項訓練",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.ExtraBold
            )
        }

        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                TypeQuickTile(
                    title = "選注音",
                    subtitle = "字音辨識",
                    icon = Icons.Rounded.RecordVoiceOver,
                    accentColor = ZhuyinBlue,
                    bgColor = ZhuyinBlueSoft,
                    onClick = { onStartPractice(QuestionType.ZHUYIN, Difficulty.NORMAL) },
                    modifier = Modifier.weight(1f)
                )
                TypeQuickTile(
                    title = "挑錯字",
                    subtitle = "字形抓漏",
                    icon = Icons.Rounded.Spellcheck,
                    accentColor = TypoOrange,
                    bgColor = TypoOrangeSoft,
                    onClick = { onStartPractice(QuestionType.TYPO, Difficulty.NORMAL) },
                    modifier = Modifier.weight(1f)
                )
                TypeQuickTile(
                    title = "選造句",
                    subtitle = "詞語字義",
                    icon = Icons.Rounded.AutoStories,
                    accentColor = UsagePurple,
                    bgColor = UsagePurpleSoft,
                    onClick = { onStartPractice(QuestionType.SENTENCE_USAGE, Difficulty.NORMAL) },
                    modifier = Modifier.weight(1f)
                )
            }
        }

        // Polyphone Dictionary Spotlight Card
        item {
            Surface(
                onClick = onOpenPolyphones,
                shape = RoundedCornerShape(20.dp),
                color = UsagePurpleSoft,
                border = BorderStroke(1.dp, UsagePurple.copy(alpha = 0.3f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(48.dp)
                            .clip(RoundedCornerShape(14.dp))
                            .background(UsagePurple),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.RecordVoiceOver,
                            contentDescription = null,
                            tint = Color.White,
                            modifier = Modifier.size(28.dp)
                        )
                    }
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "多音字寶典 ＆ 破音字專項特訓",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.ExtraBold,
                            color = UsagePurple
                        )
                        Text(
                            text = "收錄 24 組必學多音字（長、行、樂、和、著、得、差、強…）語音對照＋測驗！",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        }

        // Grades 1~6 Textbook + TTS Card
        item {
            Surface(
                onClick = onOpenTextbook,
                shape = RoundedCornerShape(20.dp),
                color = MaterialTheme.colorScheme.primaryContainer,
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(48.dp)
                            .clip(RoundedCornerShape(14.dp))
                            .background(MaterialTheme.colorScheme.primary),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.MenuBook,
                            contentDescription = null,
                            tint = Color.White,
                            modifier = Modifier.size(28.dp)
                        )
                    }
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "國小 1~6 年級課本生字＆語音朗讀",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.ExtraBold,
                            color = MaterialTheme.colorScheme.onPrimaryContainer
                        )
                        Text(
                            text = "小一到小六田字格生字卡、部首造詞，點擊就能真人發音跟讀！",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.85f)
                        )
                    }
                }
            }
        }

        // Hard Challenge & Junior/Senior High Spotlight Card
        item {
            Surface(
                onClick = onOpenHardChallenge,
                shape = RoundedCornerShape(20.dp),
                color = MaterialTheme.colorScheme.tertiaryContainer,
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(48.dp)
                            .clip(RoundedCornerShape(14.dp))
                            .background(MaterialTheme.colorScheme.tertiary),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.LocalFireDepartment,
                            contentDescription = null,
                            tint = Color.White,
                            modifier = Modifier.size(28.dp)
                        )
                    }
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "難題挑戰 ＆ 國一～高三先修體驗",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.ExtraBold,
                            color = MaterialTheme.colorScheme.onTertiaryContainer
                        )
                        Text(
                            text = "挑戰大家常錯字、稀世生字，還能搶先體驗國中與高中經典古文題庫！",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onTertiaryContainer.copy(alpha = 0.8f)
                        )
                    }
                }
            }
        }

        // Recent Scores History
        if (progress.recentScores.isNotEmpty()) {
            item {
                Text(
                    text = "最近測驗與競賽紀錄",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.ExtraBold
                )
            }
            items(progress.recentScores.take(5), key = { it.id }) { record ->
                ScoreHistoryCard(record)
            }
        }

        item { Spacer(modifier = Modifier.height(8.dp)) }
    }

    if (showQuizPicker) {
        AlertDialog(
            onDismissRequest = { showQuizPicker = false },
            title = {
                Text("選擇測驗卷類型", fontWeight = FontWeight.ExtraBold)
            },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    QuizOptionRow("綜合測驗（${selectedPublisher.label}・字音＋字形＋造句）", "10 題全面檢測") {
                        showQuizPicker = false
                        onStartQuiz(null, Difficulty.NORMAL, false)
                    }
                    QuizOptionRow("多音字專項：破音字挑戰", "10 題一字多音辨識測驗") {
                        showQuizPicker = false
                        onStartQuiz(QuestionType.ZHUYIN, null, true)
                    }
                    QuizOptionRow("字音專項：選擇正確注音", "10 題字音與課本生字") {
                        showQuizPicker = false
                        onStartQuiz(QuestionType.ZHUYIN, Difficulty.NORMAL, false)
                    }
                    QuizOptionRow("字形專項：句子挑錯字", "10 題錯別字大搜查") {
                        showQuizPicker = false
                        onStartQuiz(QuestionType.TYPO, Difficulty.NORMAL, false)
                    }
                    QuizOptionRow("字義專項：挑正確詞語造句", "10 題詞義與成語運用") {
                        showQuizPicker = false
                        onStartQuiz(QuestionType.SENTENCE_USAGE, Difficulty.NORMAL, false)
                    }
                    QuizOptionRow("魔王進階測驗（難題挑戰）", "10 題高難度常錯＋生字") {
                        showQuizPicker = false
                        onStartQuiz(null, Difficulty.HARD, false)
                    }
                }
            },
            confirmButton = {
                TextButton(onClick = { showQuizPicker = false }) {
                    Text("取消")
                }
            }
        )
    }
}

@Composable
private fun HeroStatTile(label: String, value: String, modifier: Modifier = Modifier) {
    Surface(
        modifier = modifier,
        color = Color.White.copy(alpha = 0.16f),
        shape = RoundedCornerShape(14.dp)
    ) {
        Column(
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 10.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = value,
                color = Color.White,
                fontWeight = FontWeight.ExtraBold,
                fontSize = 16.sp
            )
            Text(
                text = label,
                color = Color.White.copy(alpha = 0.85f),
                style = MaterialTheme.typography.labelSmall
            )
        }
    }
}

@Composable
private fun ModeActionCard(
    title: String,
    subtitle: String,
    badgeText: String,
    icon: ImageVector,
    accentColor: Color,
    onClick: () -> Unit
) {
    Surface(
        onClick = onClick,
        shape = RoundedCornerShape(20.dp),
        color = MaterialTheme.colorScheme.surface,
        shadowElevation = 2.dp,
        border = BorderStroke(1.dp, accentColor.copy(alpha = 0.25f)),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(52.dp)
                    .clip(RoundedCornerShape(16.dp))
                    .background(accentColor.copy(alpha = 0.14f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = accentColor,
                    modifier = Modifier.size(30.dp)
                )
            }
            Column(modifier = Modifier.weight(1f)) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = title,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.ExtraBold
                    )
                    Surface(
                        color = accentColor.copy(alpha = 0.14f),
                        shape = RoundedCornerShape(50)
                    ) {
                        Text(
                            text = badgeText,
                            color = accentColor,
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                        )
                    }
                }
                Spacer(modifier = Modifier.height(3.dp))
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

@Composable
private fun TypeQuickTile(
    title: String,
    subtitle: String,
    icon: ImageVector,
    accentColor: Color,
    bgColor: Color,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier,
        onClick = onClick,
        shape = RoundedCornerShape(18.dp),
        color = bgColor,
        border = BorderStroke(1.dp, accentColor.copy(alpha = 0.25f))
    ) {
        Column(
            modifier = Modifier.padding(vertical = 16.dp, horizontal = 8.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = accentColor,
                modifier = Modifier.size(30.dp)
            )
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.ExtraBold,
                color = accentColor
            )
            Text(
                text = subtitle,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
private fun QuizOptionRow(title: String, subtitle: String, onClick: () -> Unit) {
    Surface(
        onClick = onClick,
        shape = RoundedCornerShape(14.dp),
        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.6f),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp)) {
            Text(text = title, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.bodyLarge)
            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
private fun ScoreHistoryCard(record: ScoreRecord) {
    val dateStr = remember(record.timestampMillis) {
        SimpleDateFormat("MM/dd HH:mm", Locale.getDefault()).format(Date(record.timestampMillis))
    }
    Surface(
        shape = RoundedCornerShape(16.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.35f)),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier.padding(14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = Icons.Rounded.EmojiEvents,
                contentDescription = null,
                tint = GoldStar,
                modifier = Modifier.size(28.dp)
            )
            Spacer(modifier = Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = record.modeTitle,
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "$dateStr ・ 正確率 ${record.accuracyPercent}% ・ 最高連擊 ${record.maxCombo}",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Text(
                text = if (record.maxScore > 0) "${record.score}/${record.maxScore}" else "${record.score} 分",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.ExtraBold,
                color = MaterialTheme.colorScheme.primary
            )
        }
    }
}
