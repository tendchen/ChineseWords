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
import androidx.compose.material.icons.automirrored.rounded.MenuBook
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.RecordVoiceOver
import androidx.compose.material.icons.rounded.Speed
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
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.tendchen.chinesewords.data.bank.ElementaryTextbookBank
import com.tendchen.chinesewords.data.model.SchoolGrade
import com.tendchen.chinesewords.data.model.TextbookPublisher
import com.tendchen.chinesewords.data.model.TextbookVocabItem
import com.tendchen.chinesewords.ui.components.SpeakPillButton
import com.tendchen.chinesewords.ui.theme.AmberSecondary
import com.tendchen.chinesewords.ui.theme.JadeContainer
import com.tendchen.chinesewords.ui.theme.JadePrimary
import com.tendchen.chinesewords.ui.theme.TypoOrange
import com.tendchen.chinesewords.ui.theme.TypoOrangeSoft
import com.tendchen.chinesewords.ui.theme.UsagePurple
import com.tendchen.chinesewords.ui.theme.UsagePurpleSoft
import com.tendchen.chinesewords.ui.theme.ZhuyinBlue
import com.tendchen.chinesewords.ui.theme.ZhuyinBlueSoft

@Composable
fun GradeTextbookScreen(
    selectedPublisher: TextbookPublisher,
    onSelectPublisher: (TextbookPublisher) -> Unit,
    slowSpeech: Boolean,
    onToggleSlowSpeech: () -> Unit,
    onSpeak: (String) -> Unit,
    onStartGradePractice: (SchoolGrade, TextbookPublisher) -> Unit,
    onStartGradeQuiz: (SchoolGrade, TextbookPublisher) -> Unit,
    onOpenPolyphones: () -> Unit,
    modifier: Modifier = Modifier
) {
    var selectedGrade by remember { mutableStateOf(SchoolGrade.E1) }
    val vocabList = remember(selectedGrade, selectedPublisher) {
        ElementaryTextbookBank.byGrade(selectedGrade, selectedPublisher)
    }

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        // Header
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Rounded.MenuBook,
                        contentDescription = null,
                        tint = JadePrimary,
                        modifier = Modifier.size(28.dp)
                    )
                    Column {
                        Text(
                            text = "國小 1~6 年級課本生字",
                            style = MaterialTheme.typography.headlineMedium,
                            fontWeight = FontWeight.ExtraBold
                        )
                        Text(
                            text = "支援康軒、南一、翰林與混合版本・真人語音朗讀",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        }

        // Publisher selector (混合 / 康軒 / 南一 / 翰林)
        item {
            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Text(
                    text = "選擇課本版本",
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
                                Text(text = pub.label, fontWeight = FontWeight.ExtraBold)
                            }
                        )
                    }
                }
            }
        }

        // Speech Speed Toggle Pill
        item {
            Surface(
                onClick = onToggleSlowSpeech,
                shape = RoundedCornerShape(14.dp),
                color = if (slowSpeech) Color(0xFFFFF3C4) else JadeContainer,
                border = BorderStroke(1.dp, if (slowSpeech) AmberSecondary else JadePrimary.copy(alpha = 0.4f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Speed,
                            contentDescription = null,
                            tint = if (slowSpeech) AmberSecondary else JadePrimary
                        )
                        Text(
                            text = if (slowSpeech) "目前語速：慢速清楚朗讀（適合低年級跟讀）" else "目前語速：正常自然語速",
                            style = MaterialTheme.typography.bodyMedium,
                            fontWeight = FontWeight.Bold,
                            color = if (slowSpeech) AmberSecondary else JadePrimary
                        )
                    }
                    Text(
                        text = "切換",
                        style = MaterialTheme.typography.labelLarge,
                        color = if (slowSpeech) AmberSecondary else JadePrimary
                    )
                }
            }
        }

        // Grade 1..6 selector
        item {
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(SchoolGrade.elementaryGrades) { grade ->
                    FilterChip(
                        selected = selectedGrade == grade,
                        onClick = { selectedGrade = grade },
                        label = {
                            Text(
                                text = grade.label,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    )
                }
            }
        }

        // Action bar for selected grade & publisher
        item {
            Card(
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(containerColor = ZhuyinBlueSoft),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Text(
                        text = "${selectedPublisher.label}・${selectedGrade.label}（${vocabList.size} 個代表生字）",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.ExtraBold,
                        color = ZhuyinBlue
                    )
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        OutlinedButton(
                            onClick = { onStartGradePractice(selectedGrade, selectedPublisher) },
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier.weight(1f)
                        ) {
                            Text("${selectedGrade.shortLabel}生字練習", fontWeight = FontWeight.Bold)
                        }
                        Button(
                            onClick = { onStartGradeQuiz(selectedGrade, selectedPublisher) },
                            colors = ButtonDefaults.buttonColors(containerColor = ZhuyinBlue),
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier.weight(1f)
                        ) {
                            Text("${selectedGrade.shortLabel}生字測驗", fontWeight = FontWeight.ExtraBold)
                        }
                    }
                }
            }
        }

        // Shortcut to Polyphone Dictionary
        item {
            Surface(
                onClick = onOpenPolyphones,
                shape = RoundedCornerShape(16.dp),
                color = UsagePurpleSoft,
                border = BorderStroke(1.dp, UsagePurple.copy(alpha = 0.35f)),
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
                            .clip(RoundedCornerShape(12.dp))
                            .background(UsagePurple),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.RecordVoiceOver,
                            contentDescription = null,
                            tint = Color.White
                        )
                    }
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "多音字寶典（破音字專區）",
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.ExtraBold,
                            color = UsagePurple
                        )
                        Text(
                            text = "一字多音對照（長、行、樂、和、著、得、差…）＋專項測驗",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        }

        // Vocab cards
        items(vocabList, key = { it.id }) { item ->
            TextbookVocabCard(item = item, onSpeak = onSpeak)
        }

        item { Spacer(modifier = Modifier.height(8.dp)) }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun TextbookVocabCard(
    item: TextbookVocabItem,
    onSpeak: (String) -> Unit
) {
    val (pubBg, pubFg) = when (item.publisher) {
        TextbookPublisher.KANG_HSUAN -> ZhuyinBlueSoft to ZhuyinBlue
        TextbookPublisher.NAN_I -> TypoOrangeSoft to TypoOrange
        TextbookPublisher.HAN_LIN -> JadeContainer to JadePrimary
        TextbookPublisher.MIXED -> UsagePurpleSoft to UsagePurple
    }

    Surface(
        shape = RoundedCornerShape(20.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.45f)),
        shadowElevation = 2.dp,
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(14.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Tianzige character tile
                Box(
                    modifier = Modifier
                        .size(76.dp)
                        .clip(RoundedCornerShape(18.dp))
                        .background(Color(0xFFFFFBF0))
                        .border(2.dp, Color(0xFFE7C7AE), RoundedCornerShape(18.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    Canvas(modifier = Modifier.fillMaxSize().padding(6.dp)) {
                        val dash = PathEffect.dashPathEffect(floatArrayOf(6f, 5f), 0f)
                        drawLine(
                            color = Color(0xFFEBCCB9),
                            start = Offset(size.width / 2f, 0f),
                            end = Offset(size.width / 2f, size.height),
                            strokeWidth = 2f,
                            pathEffect = dash
                        )
                        drawLine(
                            color = Color(0xFFEBCCB9),
                            start = Offset(0f, size.height / 2f),
                            end = Offset(size.width, size.height / 2f),
                            strokeWidth = 2f,
                            pathEffect = dash
                        )
                    }
                    Text(
                        text = item.character,
                        fontSize = 42.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = Color(0xFF1A2E2A)
                    )
                }

                Column(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = item.zhuyin,
                            fontSize = 22.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = ZhuyinBlue
                        )
                        Surface(
                            color = pubBg,
                            shape = RoundedCornerShape(50)
                        ) {
                            Text(
                                text = item.publisher.shortLabel,
                                color = pubFg,
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.ExtraBold,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                            )
                        }
                        Surface(
                            color = MaterialTheme.colorScheme.surfaceVariant,
                            shape = RoundedCornerShape(50)
                        ) {
                            Text(
                                text = "${item.radical}部・${item.strokeCount}畫",
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                            )
                        }
                    }

                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        item.words.forEach { w ->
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
                                        style = MaterialTheme.typography.bodyMedium
                                    )
                                    Icon(
                                        imageVector = Icons.AutoMirrored.Rounded.VolumeUp,
                                        contentDescription = "朗讀 $w",
                                        tint = JadePrimary,
                                        modifier = Modifier.size(14.dp)
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // Example Sentence with speak button
            Surface(
                color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.45f),
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(12.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Text(
                        text = "例句：${item.exampleSentence}",
                        style = MaterialTheme.typography.bodyLarge,
                        fontWeight = FontWeight.Medium
                    )
                    Text(
                        text = "小秘訣：${item.meaningTip}",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        modifier = Modifier.padding(top = 2.dp)
                    ) {
                        SpeakPillButton(
                            label = "朗讀生字與造詞",
                            onClick = {
                                onSpeak("${item.character}。詞語：${item.words.joinToString("，")}")
                            }
                        )
                        SpeakPillButton(
                            label = "朗讀例句",
                            accentColor = ZhuyinBlue,
                            bgColor = ZhuyinBlueSoft,
                            onClick = { onSpeak(item.exampleSentence) }
                        )
                    }
                }
            }
        }
    }
}
