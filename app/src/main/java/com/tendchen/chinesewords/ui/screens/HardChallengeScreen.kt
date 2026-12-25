package com.tendchen.chinesewords.ui.screens

import androidx.compose.animation.AnimatedVisibility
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Bolt
import androidx.compose.material.icons.rounded.ExpandLess
import androidx.compose.material.icons.rounded.ExpandMore
import androidx.compose.material.icons.rounded.LocalFireDepartment
import androidx.compose.material.icons.rounded.Psychology
import androidx.compose.material.icons.rounded.School
import androidx.compose.material.icons.rounded.WorkspacePremium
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
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.tendchen.chinesewords.data.bank.QuestionBank
import com.tendchen.chinesewords.data.model.Difficulty
import com.tendchen.chinesewords.data.model.HardCategory
import com.tendchen.chinesewords.data.model.SchoolGrade
import com.tendchen.chinesewords.data.model.SentenceUsageQuestion
import com.tendchen.chinesewords.data.model.TypoQuestion
import com.tendchen.chinesewords.data.model.WordQuestion
import com.tendchen.chinesewords.data.model.ZhuyinQuestion
import com.tendchen.chinesewords.ui.components.QuestionTagRow
import com.tendchen.chinesewords.ui.components.SpeakPillButton
import com.tendchen.chinesewords.ui.theme.AmberSecondary
import com.tendchen.chinesewords.ui.theme.BossCrimson
import com.tendchen.chinesewords.ui.theme.BossCrimsonSoft
import com.tendchen.chinesewords.ui.theme.JadeContainer
import com.tendchen.chinesewords.ui.theme.JadePrimary
import com.tendchen.chinesewords.ui.theme.UsagePurple
import com.tendchen.chinesewords.ui.theme.UsagePurpleSoft
import com.tendchen.chinesewords.ui.theme.ZhuyinBlue
import com.tendchen.chinesewords.ui.theme.ZhuyinBlueSoft

@Composable
fun HardChallengeScreen(
    onStartHardPractice: (HardCategory?, SchoolGrade?) -> Unit,
    onStartHardQuiz: (HardCategory?, SchoolGrade?) -> Unit,
    onStartHardCompetition: () -> Unit,
    onSpeak: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val allHardQuestions = remember { QuestionBank.filter(difficulty = Difficulty.HARD) }
    val commonTrapsCount = remember { allHardQuestions.count { it.hardCategory == HardCategory.COMMON_TRAP } }
    val rareWordsCount = remember { allHardQuestions.count { it.hardCategory == HardCategory.RARE_WORD } }
    val juniorCount = remember { allHardQuestions.count { it.hardCategory == HardCategory.JUNIOR_HIGH } }
    val seniorCount = remember { allHardQuestions.count { it.hardCategory == HardCategory.SENIOR_HIGH } }

    var selectedJuniorGrade by remember { mutableStateOf<SchoolGrade?>(null) }
    var selectedSeniorGrade by remember { mutableStateOf<SchoolGrade?>(null) }
    var selectedGuideFilter by remember { mutableStateOf<HardCategory?>(null) }

    val displayedGuide = remember(selectedGuideFilter) {
        if (selectedGuideFilter == null) allHardQuestions
        else allHardQuestions.filter { it.hardCategory == selectedGuideFilter }
    }

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Boss Hero Banner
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
                                colors = listOf(BossCrimson, UsagePurple)
                            )
                        )
                        .padding(20.dp)
                ) {
                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.LocalFireDepartment,
                                contentDescription = null,
                                tint = Color(0xFFFFE082),
                                modifier = Modifier.size(30.dp)
                            )
                            Text(
                                text = "難題挑戰 ＆ 國高中先修",
                                style = MaterialTheme.typography.headlineMedium,
                                fontWeight = FontWeight.ExtraBold,
                                color = Color.White
                            )
                        }
                        Text(
                            text = "精選全民常錯大陷阱、稀世生字，並獨家收錄「國一～國三」與「高一～高三」古文經典先修題庫，讓孩子搶先體驗！",
                            style = MaterialTheme.typography.bodyMedium,
                            color = Color.White.copy(alpha = 0.92f)
                        )
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            BossStatPill("大家常錯", "$commonTrapsCount 題", Modifier.weight(1f))
                            BossStatPill("稀世生字", "$rareWordsCount 題", Modifier.weight(1f))
                            BossStatPill("國中先修", "$juniorCount 題", Modifier.weight(1f))
                            BossStatPill("高中先修", "$seniorCount 題", Modifier.weight(1f))
                        }
                    }
                }
            }
        }

        // Junior High 1~3 Advance Card
        item {
            AdvanceGradeTrackCard(
                title = "國中 1~3 年級先修體驗",
                subtitle = "精選〈背影〉、〈兒時記趣〉、〈愛蓮說〉、〈陋室銘〉、〈出師表〉等國文課文與會考必考字音、字形、字義！",
                accent = ZhuyinBlue,
                softBg = ZhuyinBlueSoft,
                icon = Icons.Rounded.School,
                grades = SchoolGrade.juniorHighGrades,
                selectedGrade = selectedJuniorGrade,
                onSelectGrade = { selectedJuniorGrade = it },
                onPractice = {
                    onStartHardPractice(
                        if (selectedJuniorGrade == null) HardCategory.JUNIOR_HIGH else null,
                        selectedJuniorGrade
                    )
                },
                onQuiz = {
                    onStartHardQuiz(
                        if (selectedJuniorGrade == null) HardCategory.JUNIOR_HIGH else null,
                        selectedJuniorGrade
                    )
                }
            )
        }

        // Senior High 1~3 Advance Card
        item {
            AdvanceGradeTrackCard(
                title = "高中 1~3 年級先修體驗",
                subtitle = "提前挑戰〈師說〉、〈赤壁賦〉、〈岳陽樓記〉、〈鴻門宴〉、〈燭之武退秦師〉等學測經典名篇！",
                accent = UsagePurple,
                softBg = UsagePurpleSoft,
                icon = Icons.Rounded.WorkspacePremium,
                grades = SchoolGrade.seniorHighGrades,
                selectedGrade = selectedSeniorGrade,
                onSelectGrade = { selectedSeniorGrade = it },
                onPractice = {
                    onStartHardPractice(
                        if (selectedSeniorGrade == null) HardCategory.SENIOR_HIGH else null,
                        selectedSeniorGrade
                    )
                },
                onQuiz = {
                    onStartHardQuiz(
                        if (selectedSeniorGrade == null) HardCategory.SENIOR_HIGH else null,
                        selectedSeniorGrade
                    )
                }
            )
        }

        // Common Traps Card
        item {
            ChallengeTrackCard(
                title = "全民常錯大陷阱",
                subtitle = "角色、步驟、莘莘學子、按部就班、首當其衝、差強人意…大人也常搞錯的日常陷阱！",
                accent = BossCrimson,
                softBg = BossCrimsonSoft,
                icon = Icons.Rounded.Psychology,
                onPractice = { onStartHardPractice(HardCategory.COMMON_TRAP, null) },
                onQuiz = { onStartHardQuiz(HardCategory.COMMON_TRAP, null) }
            )
        }

        // Rare Words Card
        item {
            ChallengeTrackCard(
                title = "稀世生字與冷門注音",
                subtitle = "戛然而止、瞠目結舌、怙惡不悛、饕餮、膾炙人口、病入膏肓…認識酷炫的進階生字！",
                accent = JadePrimary,
                softBg = JadeContainer,
                icon = Icons.Rounded.AutoAwesome,
                onPractice = { onStartHardPractice(HardCategory.RARE_WORD, null) },
                onQuiz = { onStartHardQuiz(HardCategory.RARE_WORD, null) }
            )
        }

        // Boss 90s Competition
        item {
            Button(
                onClick = onStartHardCompetition,
                colors = ButtonDefaults.buttonColors(containerColor = AmberSecondary),
                shape = RoundedCornerShape(18.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(54.dp)
            ) {
                Icon(Icons.Rounded.Bolt, contentDescription = null)
                Spacer(modifier = Modifier.width(6.dp))
                Text("開啟 90 秒全領域魔王極速競賽", fontWeight = FontWeight.ExtraBold)
            }
        }

        // Study Guide Encyclopedia with TTS
        item {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(
                    text = "難字與先修小百科（點開看解析＋朗讀）",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.ExtraBold
                )
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    item {
                        FilterChip(
                            selected = selectedGuideFilter == null,
                            onClick = { selectedGuideFilter = null },
                            label = { Text("全部 (${allHardQuestions.size})") }
                        )
                    }
                    item {
                        FilterChip(
                            selected = selectedGuideFilter == HardCategory.JUNIOR_HIGH,
                            onClick = { selectedGuideFilter = HardCategory.JUNIOR_HIGH },
                            label = { Text("國中先修 ($juniorCount)") }
                        )
                    }
                    item {
                        FilterChip(
                            selected = selectedGuideFilter == HardCategory.SENIOR_HIGH,
                            onClick = { selectedGuideFilter = HardCategory.SENIOR_HIGH },
                            label = { Text("高中先修 ($seniorCount)") }
                        )
                    }
                    item {
                        FilterChip(
                            selected = selectedGuideFilter == HardCategory.COMMON_TRAP,
                            onClick = { selectedGuideFilter = HardCategory.COMMON_TRAP },
                            label = { Text("大家常錯 ($commonTrapsCount)") }
                        )
                    }
                    item {
                        FilterChip(
                            selected = selectedGuideFilter == HardCategory.RARE_WORD,
                            onClick = { selectedGuideFilter = HardCategory.RARE_WORD },
                            label = { Text("稀世生字 ($rareWordsCount)") }
                        )
                    }
                }
            }
        }

        items(displayedGuide, key = { it.id }) { question ->
            HardWordGuideCard(question = question, onSpeak = onSpeak)
        }

        item { Spacer(modifier = Modifier.height(8.dp)) }
    }
}

@Composable
private fun BossStatPill(label: String, count: String, modifier: Modifier = Modifier) {
    Surface(
        color = Color.White.copy(alpha = 0.2f),
        shape = RoundedCornerShape(12.dp),
        modifier = modifier
    ) {
        Column(
            modifier = Modifier.padding(vertical = 8.dp, horizontal = 4.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(count, color = Color.White, fontWeight = FontWeight.ExtraBold, style = MaterialTheme.typography.labelLarge)
            Text(label, color = Color.White.copy(alpha = 0.85f), style = MaterialTheme.typography.labelSmall)
        }
    }
}

@Composable
private fun AdvanceGradeTrackCard(
    title: String,
    subtitle: String,
    accent: Color,
    softBg: Color,
    icon: ImageVector,
    grades: List<SchoolGrade>,
    selectedGrade: SchoolGrade?,
    onSelectGrade: (SchoolGrade?) -> Unit,
    onPractice: () -> Unit,
    onQuiz: () -> Unit
) {
    Surface(
        shape = RoundedCornerShape(20.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.5.dp, accent.copy(alpha = 0.28f)),
        shadowElevation = 2.dp,
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Surface(color = softBg, shape = RoundedCornerShape(12.dp)) {
                    Icon(
                        imageVector = icon,
                        contentDescription = null,
                        tint = accent,
                        modifier = Modifier
                            .padding(10.dp)
                            .size(26.dp)
                    )
                }
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.ExtraBold,
                    color = accent
                )
            }
            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                item {
                    FilterChip(
                        selected = selectedGrade == null,
                        onClick = { onSelectGrade(null) },
                        label = { Text("全部年級", fontWeight = FontWeight.Bold) }
                    )
                }
                items(grades) { g ->
                    FilterChip(
                        selected = selectedGrade == g,
                        onClick = { onSelectGrade(g) },
                        label = { Text(g.shortLabel, fontWeight = FontWeight.Bold) }
                    )
                }
            }

            val suffix = selectedGrade?.shortLabel ?: "綜合"
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                OutlinedButton(
                    onClick = onPractice,
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier.weight(1f)
                ) {
                    Text("${suffix}練習", fontWeight = FontWeight.Bold)
                }
                Button(
                    onClick = onQuiz,
                    colors = ButtonDefaults.buttonColors(containerColor = accent),
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier.weight(1f)
                ) {
                    Text("${suffix}測驗", fontWeight = FontWeight.ExtraBold)
                }
            }
        }
    }
}

@Composable
private fun ChallengeTrackCard(
    title: String,
    subtitle: String,
    accent: Color,
    softBg: Color,
    icon: ImageVector,
    onPractice: () -> Unit,
    onQuiz: () -> Unit
) {
    Surface(
        shape = RoundedCornerShape(20.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.5.dp, accent.copy(alpha = 0.25f)),
        shadowElevation = 2.dp,
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Surface(color = softBg, shape = RoundedCornerShape(12.dp)) {
                    Icon(
                        imageVector = icon,
                        contentDescription = null,
                        tint = accent,
                        modifier = Modifier
                            .padding(10.dp)
                            .size(26.dp)
                    )
                }
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.ExtraBold,
                    color = accent
                )
            }
            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                OutlinedButton(
                    onClick = onPractice,
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier.weight(1f)
                ) {
                    Text("自由練習", fontWeight = FontWeight.Bold)
                }
                Button(
                    onClick = onQuiz,
                    colors = ButtonDefaults.buttonColors(containerColor = accent),
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier.weight(1f)
                ) {
                    Text("計分測驗", fontWeight = FontWeight.ExtraBold)
                }
            }
        }
    }
}

@Composable
private fun HardWordGuideCard(
    question: WordQuestion,
    onSpeak: (String) -> Unit
) {
    var expanded by remember(question.id) { mutableStateOf(false) }

    val headline = when (question) {
        is ZhuyinQuestion -> "「${question.targetWord}」的「${question.targetChar}」➜ ${question.options[question.correctIndex]}"
        is TypoQuestion -> "${question.correctWord}（常誤寫成：${question.wrongChar}）"
        is SentenceUsageQuestion -> "詞語：${question.targetWord}"
    }

    val speakText = when (question) {
        is ZhuyinQuestion -> "${question.targetWord}。${question.promptSentence}"
        is TypoQuestion -> "${question.correctWord}。${question.correctedSentence}"
        is SentenceUsageQuestion -> "${question.targetWord}。${question.wordMeaning}。${question.sentences[question.correctIndex]}"
    }

    Surface(
        onClick = { expanded = !expanded },
        shape = RoundedCornerShape(16.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.4f)),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                QuestionTagRow(question = question, modifier = Modifier.weight(1f))
                Icon(
                    imageVector = if (expanded) Icons.Rounded.ExpandLess else Icons.Rounded.ExpandMore,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Text(
                text = headline,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.ExtraBold
            )
            AnimatedVisibility(visible = expanded) {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    if (question is SentenceUsageQuestion) {
                        Text(
                            text = "正確意思：${question.wordMeaning}",
                            style = MaterialTheme.typography.bodyMedium,
                            fontWeight = FontWeight.Bold,
                            color = UsagePurple
                        )
                        Text(
                            text = "正確例句：${question.sentences[question.correctIndex]}",
                            style = MaterialTheme.typography.bodyMedium
                        )
                    } else if (question is TypoQuestion) {
                        Text(
                            text = "正確句子：${question.correctedSentence}",
                            style = MaterialTheme.typography.bodyMedium,
                            fontWeight = FontWeight.SemiBold
                        )
                    } else if (question is ZhuyinQuestion) {
                        Text(
                            text = "例句：${question.promptSentence}",
                            style = MaterialTheme.typography.bodyMedium
                        )
                    }
                    Text(
                        text = question.explanation,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    SpeakPillButton(
                        label = "語音朗讀例句",
                        onClick = { onSpeak(speakText) }
                    )
                }
            }
        }
    }
}
