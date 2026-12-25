package com.tendchen.chinesewords.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.Speed
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.tendchen.chinesewords.data.bank.PolyphoneBank
import com.tendchen.chinesewords.data.model.Difficulty
import com.tendchen.chinesewords.data.model.PolyphoneEntry
import com.tendchen.chinesewords.data.model.TextbookPublisher
import com.tendchen.chinesewords.ui.components.SpeakPillButton
import com.tendchen.chinesewords.ui.theme.AmberSecondary
import com.tendchen.chinesewords.ui.theme.BossCrimson
import com.tendchen.chinesewords.ui.theme.BossCrimsonSoft
import com.tendchen.chinesewords.ui.theme.JadeContainer
import com.tendchen.chinesewords.ui.theme.JadePrimary
import com.tendchen.chinesewords.ui.theme.TypoOrange
import com.tendchen.chinesewords.ui.theme.TypoOrangeSoft
import com.tendchen.chinesewords.ui.theme.UsagePurple
import com.tendchen.chinesewords.ui.theme.UsagePurpleSoft
import com.tendchen.chinesewords.ui.theme.ZhuyinBlue
import com.tendchen.chinesewords.ui.theme.ZhuyinBlueSoft

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PolyphoneScreen(
    selectedPublisher: TextbookPublisher,
    onSelectPublisher: (TextbookPublisher) -> Unit,
    slowSpeech: Boolean,
    onToggleSlowSpeech: () -> Unit,
    onSpeak: (String) -> Unit,
    onStartPractice: (TextbookPublisher) -> Unit,
    onStartQuiz: (TextbookPublisher) -> Unit,
    onBack: () -> Unit
) {
    val entries = remember(selectedPublisher) {
        PolyphoneBank.byPublisher(selectedPublisher)
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "多音字寶典（破音字專區）",
                        fontWeight = FontWeight.ExtraBold
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                            contentDescription = "返回"
                        )
                    }
                },
                actions = {
                    IconButton(onClick = onToggleSlowSpeech) {
                        Icon(
                            imageVector = Icons.Rounded.Speed,
                            contentDescription = "切換語速",
                            tint = if (slowSpeech) AmberSecondary else JadePrimary
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.background
                )
            )
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // Publisher selector
            item {
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text(
                        text = "篩選課本版本",
                        style = MaterialTheme.typography.labelLarge,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        items(TextbookPublisher.entries) { pub ->
                            FilterChip(
                                selected = selectedPublisher == pub,
                                onClick = { onSelectPublisher(pub) },
                                label = {
                                    Text(text = pub.label, fontWeight = FontWeight.Bold)
                                }
                            )
                        }
                    }
                }
            }

            // Action banner
            item {
                Card(
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = UsagePurpleSoft),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Text(
                            text = "${selectedPublisher.label}・多音字精選（共 ${entries.size} 字）",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.ExtraBold,
                            color = UsagePurple
                        )
                        Text(
                            text = "同一個字在不同詞語裡讀音完全不同！先聽語音對照記起來，再立刻挑戰測驗！",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            OutlinedButton(
                                onClick = { onStartPractice(selectedPublisher) },
                                shape = RoundedCornerShape(14.dp),
                                modifier = Modifier.weight(1f)
                            ) {
                                Text("多音字練習", fontWeight = FontWeight.Bold)
                            }
                            Button(
                                onClick = { onStartQuiz(selectedPublisher) },
                                colors = ButtonDefaults.buttonColors(containerColor = UsagePurple),
                                shape = RoundedCornerShape(14.dp),
                                modifier = Modifier.weight(1f)
                            ) {
                                Text("多音字 10 題測驗", fontWeight = FontWeight.ExtraBold)
                            }
                        }
                    }
                }
            }

            items(entries, key = { it.id }) { entry ->
                PolyphoneCard(entry = entry, onSpeak = onSpeak)
            }

            item { Spacer(modifier = Modifier.height(12.dp)) }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun PolyphoneCard(
    entry: PolyphoneEntry,
    onSpeak: (String) -> Unit
) {
    val (pubBg, pubFg) = when (entry.publisher) {
        TextbookPublisher.KANG_HSUAN -> ZhuyinBlueSoft to ZhuyinBlue
        TextbookPublisher.NAN_I -> TypoOrangeSoft to TypoOrange
        TextbookPublisher.HAN_LIN -> JadeContainer to JadePrimary
        TextbookPublisher.MIXED -> UsagePurpleSoft to UsagePurple
    }

    Surface(
        shape = RoundedCornerShape(20.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.4f)),
        shadowElevation = 2.dp,
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(66.dp)
                        .clip(RoundedCornerShape(16.dp))
                        .background(Color(0xFFFFFBF0))
                        .border(2.dp, Color(0xFFE7C7AE), RoundedCornerShape(16.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    Canvas(modifier = Modifier.fillMaxSize().padding(6.dp)) {
                        val dash = PathEffect.dashPathEffect(floatArrayOf(5f, 5f), 0f)
                        drawLine(
                            color = Color(0xFFEBCCB9),
                            start = Offset(size.width / 2f, 0f),
                            end = Offset(size.width / 2f, size.height),
                            strokeWidth = 1.8f,
                            pathEffect = dash
                        )
                        drawLine(
                            color = Color(0xFFEBCCB9),
                            start = Offset(0f, size.height / 2f),
                            end = Offset(size.width, size.height / 2f),
                            strokeWidth = 1.8f,
                            pathEffect = dash
                        )
                    }
                    Text(
                        text = entry.character,
                        fontSize = 36.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = Color(0xFF1A2E2A)
                    )
                }

                Column(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "「${entry.character}」有 ${entry.readings.size} 種讀音",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.ExtraBold
                        )
                    }
                    Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        Surface(color = pubBg, shape = RoundedCornerShape(50)) {
                            Text(
                                text = entry.publisher.label,
                                color = pubFg,
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.ExtraBold,
                                modifier = Modifier.padding(horizontal = 9.dp, vertical = 3.dp)
                            )
                        }
                        if (entry.difficulty == Difficulty.HARD) {
                            Surface(color = BossCrimsonSoft, shape = RoundedCornerShape(50)) {
                                Text(
                                    text = "進階必考",
                                    color = BossCrimson,
                                    style = MaterialTheme.typography.labelSmall,
                                    fontWeight = FontWeight.ExtraBold,
                                    modifier = Modifier.padding(horizontal = 9.dp, vertical = 3.dp)
                                )
                            }
                        }
                    }
                }
            }

            // Each reading block
            entry.readings.forEachIndexed { idx, reading ->
                Surface(
                    color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.45f),
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(12.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Surface(
                                    color = if (idx == 0) ZhuyinBlue else if (idx == 1) TypoOrange else UsagePurple,
                                    shape = RoundedCornerShape(10.dp)
                                ) {
                                    Text(
                                        text = reading.zhuyin,
                                        color = Color.White,
                                        fontSize = 16.sp,
                                        fontWeight = FontWeight.ExtraBold,
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 3.dp)
                                    )
                                }
                                Text(
                                    text = reading.meaning,
                                    style = MaterialTheme.typography.bodyMedium,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }

                        FlowRow(
                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            reading.words.forEach { w ->
                                Surface(
                                    onClick = { onSpeak(w) },
                                    color = JadeContainer,
                                    shape = RoundedCornerShape(50)
                                ) {
                                    Row(
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                                    ) {
                                        Text(
                                            text = w,
                                            color = JadePrimary,
                                            fontWeight = FontWeight.Bold,
                                            style = MaterialTheme.typography.bodySmall
                                        )
                                        Icon(
                                            imageVector = Icons.AutoMirrored.Rounded.VolumeUp,
                                            contentDescription = "朗讀 $w",
                                            tint = JadePrimary,
                                            modifier = Modifier.size(13.dp)
                                        )
                                    }
                                }
                            }
                        }

                        Text(
                            text = "例句：${reading.exampleSentence}",
                            style = MaterialTheme.typography.bodyMedium
                        )
                        SpeakPillButton(
                            label = "朗讀例句",
                            accentColor = ZhuyinBlue,
                            bgColor = ZhuyinBlueSoft,
                            onClick = { onSpeak(reading.exampleSentence) }
                        )
                    }
                }
            }

            // Distinguishing tip
            Text(
                text = "辨別秘訣：${entry.tip}",
                style = MaterialTheme.typography.bodySmall,
                fontWeight = FontWeight.Bold,
                color = JadePrimary
            )
        }
    }
}
