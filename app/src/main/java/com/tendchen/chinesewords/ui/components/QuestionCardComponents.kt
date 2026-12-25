package com.tendchen.chinesewords.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Lightbulb
import androidx.compose.material.icons.rounded.Warning
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.tendchen.chinesewords.data.model.Difficulty
import com.tendchen.chinesewords.data.model.HardCategory
import com.tendchen.chinesewords.data.model.QuestionType
import com.tendchen.chinesewords.data.model.SentenceUsageQuestion
import com.tendchen.chinesewords.data.model.TypoQuestion
import com.tendchen.chinesewords.data.model.WordQuestion
import com.tendchen.chinesewords.data.model.ZhuyinQuestion
import com.tendchen.chinesewords.ui.theme.BossCrimson
import com.tendchen.chinesewords.ui.theme.BossCrimsonSoft
import com.tendchen.chinesewords.ui.theme.CorrectGreen
import com.tendchen.chinesewords.ui.theme.CorrectGreenContainer
import com.tendchen.chinesewords.ui.theme.GoldStar
import com.tendchen.chinesewords.ui.theme.JadeContainer
import com.tendchen.chinesewords.ui.theme.JadePrimary
import com.tendchen.chinesewords.ui.theme.TypoOrange
import com.tendchen.chinesewords.ui.theme.TypoOrangeSoft
import com.tendchen.chinesewords.ui.theme.UsagePurple
import com.tendchen.chinesewords.ui.theme.UsagePurpleSoft
import com.tendchen.chinesewords.ui.theme.WrongCoral
import com.tendchen.chinesewords.ui.theme.WrongCoralContainer
import com.tendchen.chinesewords.ui.theme.ZhuyinBlue
import com.tendchen.chinesewords.ui.theme.ZhuyinBlueSoft

fun questionTypeColors(type: QuestionType): Pair<Color, Color> = when (type) {
    QuestionType.ZHUYIN -> ZhuyinBlue to ZhuyinBlueSoft
    QuestionType.TYPO -> TypoOrange to TypoOrangeSoft
    QuestionType.SENTENCE_USAGE -> UsagePurple to UsagePurpleSoft
}

@Composable
fun SpeakPillButton(
    label: String,
    accentColor: Color = JadePrimary,
    bgColor: Color = JadeContainer,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier,
        onClick = onClick,
        color = bgColor,
        shape = RoundedCornerShape(50),
        border = BorderStroke(1.dp, accentColor.copy(alpha = 0.35f))
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(5.dp)
        ) {
            Icon(
                imageVector = Icons.AutoMirrored.Rounded.VolumeUp,
                contentDescription = label,
                tint = accentColor,
                modifier = Modifier.size(16.dp)
            )
            Text(
                text = label,
                color = accentColor,
                style = MaterialTheme.typography.labelMedium,
                fontWeight = FontWeight.ExtraBold
            )
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun QuestionTagRow(question: WordQuestion, modifier: Modifier = Modifier) {
    val (accent, softBg) = questionTypeColors(question.type)
    FlowRow(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(6.dp),
        verticalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        TagPill(text = question.type.shortLabel, textColor = accent, bgColor = softBg)
        question.grade?.let { g ->
            TagPill(text = g.shortLabel, textColor = JadePrimary, bgColor = JadeContainer)
        }
        if (question.difficulty == Difficulty.HARD) {
            val (hardColor, hardBg) = when (question.hardCategory) {
                HardCategory.RARE_WORD -> UsagePurple to UsagePurpleSoft
                HardCategory.JUNIOR_HIGH -> ZhuyinBlue to ZhuyinBlueSoft
                HardCategory.SENIOR_HIGH -> UsagePurple to UsagePurpleSoft
                else -> BossCrimson to BossCrimsonSoft
            }
            TagPill(
                text = question.hardCategory.label,
                textColor = hardColor,
                bgColor = hardBg
            )
        }
        TagPill(
            text = question.focusTag,
            textColor = MaterialTheme.colorScheme.onSurfaceVariant,
            bgColor = MaterialTheme.colorScheme.surfaceVariant
        )
    }
}

@Composable
fun TagPill(
    text: String,
    textColor: Color,
    bgColor: Color,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier,
        color = bgColor,
        shape = RoundedCornerShape(50)
    ) {
        Text(
            text = text,
            color = textColor,
            style = MaterialTheme.typography.labelMedium,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
        )
    }
}

fun buildBracketHighlightedText(
    sentence: String,
    highlightColor: Color,
    highlightBg: Color
): AnnotatedString = buildAnnotatedString {
    var i = 0
    while (i < sentence.length) {
        val openIdx = sentence.indexOf('「', i)
        if (openIdx == -1) {
            append(sentence.substring(i))
            break
        }
        val closeIdx = sentence.indexOf('」', openIdx + 1)
        if (closeIdx == -1) {
            append(sentence.substring(i))
            break
        }
        append(sentence.substring(i, openIdx))
        withStyle(
            SpanStyle(
                color = highlightColor,
                background = highlightBg,
                fontWeight = FontWeight.ExtraBold,
                fontSize = 22.sp
            )
        ) {
            append(sentence.substring(openIdx, closeIdx + 1))
        }
        i = closeIdx + 1
    }
}

fun buildWordHighlightedText(
    sentence: String,
    targetWord: String,
    highlightColor: Color
): AnnotatedString = buildAnnotatedString {
    var start = 0
    while (start < sentence.length) {
        val idx = sentence.indexOf(targetWord, start)
        if (idx == -1) {
            append(sentence.substring(start))
            break
        }
        append(sentence.substring(start, idx))
        withStyle(
            SpanStyle(
                color = highlightColor,
                fontWeight = FontWeight.ExtraBold,
                textDecoration = TextDecoration.Underline
            )
        ) {
            append(targetWord)
        }
        start = idx + targetWord.length
    }
}

@Composable
fun ZhuyinQuestionBody(
    question: ZhuyinQuestion,
    selectedIndex: Int?,
    isSubmitted: Boolean,
    showHint: Boolean,
    onSelectOption: (Int) -> Unit,
    onSpeak: (String) -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
        Card(
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
            shape = RoundedCornerShape(20.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "請選出「${question.targetChar}」的正確注音",
                    style = MaterialTheme.typography.titleMedium,
                    color = ZhuyinBlue
                )
                Spacer(modifier = Modifier.height(14.dp))
                Box(
                    modifier = Modifier
                        .size(84.dp)
                        .clip(RoundedCornerShape(20.dp))
                        .background(ZhuyinBlueSoft)
                        .border(2.dp, ZhuyinBlue.copy(alpha = 0.45f), RoundedCornerShape(20.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = question.targetChar,
                        fontSize = 44.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = ZhuyinBlue
                    )
                }
                Spacer(modifier = Modifier.height(14.dp))
                Text(
                    text = buildBracketHighlightedText(
                        sentence = question.promptSentence,
                        highlightColor = ZhuyinBlue,
                        highlightBg = ZhuyinBlueSoft
                    ),
                    style = MaterialTheme.typography.titleLarge,
                    textAlign = TextAlign.Center,
                    lineHeight = 32.sp
                )
                Spacer(modifier = Modifier.height(10.dp))
                if (isSubmitted) {
                    SpeakPillButton(
                        label = "朗讀標準發音與例句",
                        accentColor = ZhuyinBlue,
                        bgColor = ZhuyinBlueSoft,
                        onClick = { onSpeak("${question.targetWord}。${question.promptSentence}") }
                    )
                } else {
                    Text(
                        text = "作答後可點擊朗讀聽標準發音",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                if (showHint && !isSubmitted) {
                    Spacer(modifier = Modifier.height(10.dp))
                    Text(
                        text = "提示詞語：${question.targetWord}（注意「${question.focusTag}」）",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.secondary,
                        fontWeight = FontWeight.SemiBold
                    )
                }
            }
        }

        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            question.options.chunked(2).forEachIndexed { rowIdx, rowItems ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    rowItems.forEachIndexed { colIdx, optionText ->
                        val idx = rowIdx * 2 + colIdx
                        val isSelected = selectedIndex == idx
                        val isCorrectOption = idx == question.correctIndex

                        val containerColor = when {
                            isSubmitted && isCorrectOption -> CorrectGreenContainer
                            isSubmitted && isSelected -> WrongCoralContainer
                            isSelected -> ZhuyinBlueSoft
                            else -> MaterialTheme.colorScheme.surface
                        }
                        val borderColor = when {
                            isSubmitted && isCorrectOption -> CorrectGreen
                            isSubmitted && isSelected -> WrongCoral
                            isSelected -> ZhuyinBlue
                            else -> MaterialTheme.colorScheme.outline.copy(alpha = 0.5f)
                        }
                        val textColor = when {
                            isSubmitted && isCorrectOption -> CorrectGreen
                            isSubmitted && isSelected -> WrongCoral
                            else -> MaterialTheme.colorScheme.onSurface
                        }

                        Surface(
                            modifier = Modifier
                                .weight(1f)
                                .height(68.dp),
                            shape = RoundedCornerShape(18.dp),
                            color = containerColor,
                            border = BorderStroke(
                                if (isSelected || (isSubmitted && isCorrectOption)) 2.5.dp else 1.dp,
                                borderColor
                            ),
                            shadowElevation = if (isSubmitted) 0.dp else 2.dp,
                            onClick = { if (!isSubmitted) onSelectOption(idx) }
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Text(
                                    text = optionText,
                                    fontSize = 24.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = textColor,
                                    letterSpacing = 2.sp
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

private val punctuationSet = setOf('，', '。', '、', '！', '？', '「', '」', '：', '；', '（', '）', '〈', '〉', '《', '》', ' ')

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun TypoQuestionBody(
    question: TypoQuestion,
    selectedCharIndex: Int?,
    isSubmitted: Boolean,
    showHint: Boolean,
    onSelectCharIndex: (Int) -> Unit,
    onSpeak: (String) -> Unit
) {
    val wrongIdx = question.wrongCharIndex
    val hintStart = (wrongIdx - 2).coerceAtLeast(0)
    val hintEnd = (wrongIdx + 2).coerceAtMost(question.sentenceWithTypo.lastIndex)

    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
        Card(
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
            shape = RoundedCornerShape(20.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(18.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "請直接點選句子中寫錯的國字！",
                    style = MaterialTheme.typography.titleMedium,
                    color = TypoOrange
                )
                Spacer(modifier = Modifier.height(8.dp))
                SpeakPillButton(
                    label = "朗讀句子",
                    accentColor = TypoOrange,
                    bgColor = TypoOrangeSoft,
                    onClick = { onSpeak(question.correctedSentence) }
                )
                Spacer(modifier = Modifier.height(14.dp))

                FlowRow(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(6.dp, Alignment.CenterHorizontally),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    question.sentenceWithTypo.forEachIndexed { index, ch ->
                        val isPunctuation = ch in punctuationSet
                        if (isPunctuation) {
                            Box(
                                modifier = Modifier
                                    .height(46.dp)
                                    .padding(horizontal = 2.dp),
                                contentAlignment = Alignment.BottomCenter
                            ) {
                                Text(
                                    text = ch.toString(),
                                    fontSize = 22.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        } else {
                            val isSelected = selectedCharIndex == index
                            val isActualWrong = index == wrongIdx
                            val isInHintWindow = showHint && !isSubmitted && index in hintStart..hintEnd

                            val tileBg = when {
                                isSubmitted && isActualWrong -> CorrectGreenContainer
                                isSubmitted && isSelected -> WrongCoralContainer
                                isSelected -> TypoOrangeSoft
                                isInHintWindow -> Color(0xFFFFF3C4)
                                else -> MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f)
                            }
                            val tileBorder = when {
                                isSubmitted && isActualWrong -> CorrectGreen
                                isSubmitted && isSelected -> WrongCoral
                                isSelected -> TypoOrange
                                isInHintWindow -> GoldStar
                                else -> MaterialTheme.colorScheme.outline.copy(alpha = 0.6f)
                            }
                            val charColor = when {
                                isSubmitted && isActualWrong -> CorrectGreen
                                isSubmitted && isSelected -> WrongCoral
                                else -> MaterialTheme.colorScheme.onSurface
                            }

                            Box(
                                modifier = Modifier
                                    .size(46.dp)
                                    .clip(RoundedCornerShape(12.dp))
                                    .background(tileBg)
                                    .border(
                                        width = if (isSelected || (isSubmitted && isActualWrong) || isInHintWindow) 2.5.dp else 1.dp,
                                        color = tileBorder,
                                        shape = RoundedCornerShape(12.dp)
                                    )
                                    .clickable(enabled = !isSubmitted) {
                                        onSelectCharIndex(index)
                                    },
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = ch.toString(),
                                    fontSize = 23.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = charColor
                                )
                            }
                        }
                    }
                }

                if (showHint && !isSubmitted) {
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = "提示：錯字藏在黃色發光格子裡面喔！",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.secondary,
                        fontWeight = FontWeight.Bold
                    )
                }

                AnimatedVisibility(visible = isSubmitted) {
                    Surface(
                        modifier = Modifier
                            .padding(top = 16.dp)
                            .fillMaxWidth(),
                        color = CorrectGreenContainer,
                        shape = RoundedCornerShape(14.dp)
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.Center
                        ) {
                            Text(
                                text = question.wrongChar,
                                fontSize = 24.sp,
                                fontWeight = FontWeight.ExtraBold,
                                color = WrongCoral,
                                textDecoration = TextDecoration.LineThrough
                            )
                            Text(
                                text = "  ➜  ",
                                fontSize = 20.sp,
                                fontWeight = FontWeight.Bold,
                                color = CorrectGreen
                            )
                            Text(
                                text = question.correctChar,
                                fontSize = 26.sp,
                                fontWeight = FontWeight.ExtraBold,
                                color = CorrectGreen
                            )
                            Spacer(modifier = Modifier.width(12.dp))
                            Text(
                                text = "正確詞語：${question.correctWord}",
                                style = MaterialTheme.typography.titleMedium,
                                color = CorrectGreen
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun SentenceUsageQuestionBody(
    question: SentenceUsageQuestion,
    selectedIndex: Int?,
    isSubmitted: Boolean,
    showHint: Boolean,
    onSelectOption: (Int) -> Unit,
    onSpeak: (String) -> Unit
) {
    val optionLabels = listOf("A", "B", "C", "D")

    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Card(
            colors = CardDefaults.cardColors(containerColor = UsagePurpleSoft),
            shape = RoundedCornerShape(20.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(18.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "請選出「${question.targetWord}」意思使用正確的句子",
                    style = MaterialTheme.typography.titleMedium,
                    color = UsagePurple,
                    textAlign = TextAlign.Center
                )
                Spacer(modifier = Modifier.height(8.dp))
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Surface(
                        color = MaterialTheme.colorScheme.surface,
                        shape = RoundedCornerShape(14.dp)
                    ) {
                        Text(
                            text = question.targetWord,
                            fontSize = 28.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = UsagePurple,
                            letterSpacing = 4.sp,
                            modifier = Modifier.padding(horizontal = 20.dp, vertical = 8.dp)
                        )
                    }
                    Surface(
                        onClick = { onSpeak(question.targetWord) },
                        color = UsagePurple,
                        shape = CircleShape
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.VolumeUp,
                            contentDescription = "朗讀詞語",
                            tint = Color.White,
                            modifier = Modifier
                                .padding(10.dp)
                                .size(22.dp)
                        )
                    }
                }
                if (showHint && !isSubmitted) {
                    Spacer(modifier = Modifier.height(10.dp))
                    Text(
                        text = "詞義提示：${question.wordMeaning}",
                        style = MaterialTheme.typography.bodyMedium,
                        color = UsagePurple,
                        fontWeight = FontWeight.SemiBold,
                        textAlign = TextAlign.Center
                    )
                }
            }
        }

        question.sentences.forEachIndexed { idx, sentence ->
            val isSelected = selectedIndex == idx
            val isCorrectOption = idx == question.correctIndex

            val cardBg = when {
                isSubmitted && isCorrectOption -> CorrectGreenContainer
                isSubmitted && isSelected -> WrongCoralContainer
                isSelected -> UsagePurpleSoft
                else -> MaterialTheme.colorScheme.surface
            }
            val borderColor = when {
                isSubmitted && isCorrectOption -> CorrectGreen
                isSubmitted && isSelected -> WrongCoral
                isSelected -> UsagePurple
                else -> MaterialTheme.colorScheme.outline.copy(alpha = 0.45f)
            }
            val badgeBg = when {
                isSubmitted && isCorrectOption -> CorrectGreen
                isSubmitted && isSelected -> WrongCoral
                isSelected -> UsagePurple
                else -> MaterialTheme.colorScheme.surfaceVariant
            }
            val badgeText = when {
                isSubmitted && (isCorrectOption || isSelected) -> Color.White
                isSelected -> Color.White
                else -> MaterialTheme.colorScheme.onSurfaceVariant
            }

            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                color = cardBg,
                border = BorderStroke(
                    width = if (isSelected || (isSubmitted && isCorrectOption)) 2.dp else 1.dp,
                    color = borderColor
                ),
                shadowElevation = if (isSubmitted) 0.dp else 1.dp,
                onClick = { if (!isSubmitted) onSelectOption(idx) }
            ) {
                Row(
                    modifier = Modifier.padding(start = 14.dp, top = 12.dp, bottom = 12.dp, end = 6.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(30.dp)
                            .clip(CircleShape)
                            .background(badgeBg),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = optionLabels.getOrElse(idx) { "${idx + 1}" },
                            color = badgeText,
                            fontWeight = FontWeight.ExtraBold,
                            fontSize = 14.sp
                        )
                    }
                    Text(
                        text = buildWordHighlightedText(
                            sentence = sentence,
                            targetWord = question.targetWord,
                            highlightColor = if (isSubmitted && isCorrectOption) CorrectGreen else UsagePurple
                        ),
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onSurface,
                        modifier = Modifier.weight(1f)
                    )
                    IconButton(onClick = { onSpeak(sentence) }) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.VolumeUp,
                            contentDescription = "朗讀句子",
                            tint = UsagePurple.copy(alpha = 0.75f),
                            modifier = Modifier.size(20.dp)
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun ExplanationBanner(
    isCorrect: Boolean,
    question: WordQuestion,
    onSpeak: (String) -> Unit,
    modifier: Modifier = Modifier,
    masteredJustNow: Boolean = false
) {
    val bg = if (isCorrect) CorrectGreenContainer else WrongCoralContainer
    val accent = if (isCorrect) CorrectGreen else WrongCoral
    val headline = when {
        masteredJustNow -> "太棒了！這題已經完全精熟囉！"
        isCorrect -> "答對了！表現真棒！"
        else -> "差一點點！已幫你收進錯題本"
    }

    Card(
        modifier = modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = bg),
        shape = RoundedCornerShape(18.dp),
        border = BorderStroke(1.5.dp, accent.copy(alpha = 0.5f))
    ) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(
                        imageVector = when {
                            masteredJustNow -> Icons.Rounded.AutoAwesome
                            isCorrect -> Icons.Rounded.CheckCircle
                            else -> Icons.Rounded.Close
                        },
                        contentDescription = null,
                        tint = accent,
                        modifier = Modifier.size(24.dp)
                    )
                    Text(
                        text = headline,
                        style = MaterialTheme.typography.titleMedium,
                        color = accent,
                        fontWeight = FontWeight.ExtraBold
                    )
                }
                IconButton(
                    onClick = { onSpeak(question.explanation) },
                    modifier = Modifier.size(34.dp)
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Rounded.VolumeUp,
                        contentDescription = "朗讀解析",
                        tint = accent,
                        modifier = Modifier.size(20.dp)
                    )
                }
            }

            if (question is SentenceUsageQuestion) {
                Row(
                    verticalAlignment = Alignment.Top,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Lightbulb,
                        contentDescription = null,
                        tint = accent,
                        modifier = Modifier
                            .padding(top = 2.dp)
                            .size(18.dp)
                    )
                    Text(
                        text = "詞義：${question.wordMeaning}",
                        style = MaterialTheme.typography.bodyMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
            }

            Row(
                verticalAlignment = Alignment.Top,
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Icon(
                    imageVector = Icons.Rounded.Warning,
                    contentDescription = null,
                    tint = accent.copy(alpha = 0.8f),
                    modifier = Modifier
                        .padding(top = 2.dp)
                        .size(16.dp)
                )
                Text(
                    text = question.explanation,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurface,
                    lineHeight = 22.sp
                )
            }
        }
    }
}
