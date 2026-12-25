package com.tendchen.chinesewords.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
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
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.FavoriteBorder
import androidx.compose.material.icons.rounded.Lightbulb
import androidx.compose.material.icons.rounded.LocalFireDepartment
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material.icons.rounded.Timer
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.tendchen.chinesewords.data.model.MistakeRecord
import com.tendchen.chinesewords.data.model.QuestionType
import com.tendchen.chinesewords.data.model.SentenceUsageQuestion
import com.tendchen.chinesewords.data.model.TypoQuestion
import com.tendchen.chinesewords.data.model.WordQuestion
import com.tendchen.chinesewords.data.model.ZhuyinQuestion
import com.tendchen.chinesewords.data.repository.ProgressRepository
import com.tendchen.chinesewords.ui.components.ExplanationBanner
import com.tendchen.chinesewords.ui.components.QuestionTagRow
import com.tendchen.chinesewords.ui.components.SentenceUsageQuestionBody
import com.tendchen.chinesewords.ui.components.TypoQuestionBody
import com.tendchen.chinesewords.ui.components.ZhuyinQuestionBody
import com.tendchen.chinesewords.ui.navigation.SessionConfig
import com.tendchen.chinesewords.ui.navigation.SessionMode
import com.tendchen.chinesewords.ui.theme.AmberSecondary
import com.tendchen.chinesewords.ui.theme.BossCrimson
import com.tendchen.chinesewords.ui.theme.CorrectGreen
import com.tendchen.chinesewords.ui.theme.CorrectGreenContainer
import com.tendchen.chinesewords.ui.theme.GoldStar
import com.tendchen.chinesewords.ui.theme.WrongCoral
import com.tendchen.chinesewords.ui.theme.WrongCoralContainer
import kotlinx.coroutines.delay

private data class AnsweredEntry(
    val question: WordQuestion,
    val isCorrect: Boolean
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun QuestionSessionScreen(
    config: SessionConfig,
    existingMistakes: Map<String, MistakeRecord>,
    onAnswerRecorded: (questionId: String, isCorrect: Boolean) -> Unit,
    onQuizFinished: (modeTitle: String, score: Int, maxScore: Int, accuracy: Int, maxCombo: Int) -> Unit,
    onCompetitionFinished: (modeTitle: String, score: Int, accuracy: Int, maxCombo: Int) -> Unit,
    onRestart: () -> Unit,
    onReviewWrongOnes: (List<WordQuestion>) -> Unit,
    onSpeak: (String) -> Unit,
    onExit: () -> Unit
) {
    val questions = config.questions
    if (questions.isEmpty()) {
        Scaffold(
            topBar = {
                TopAppBar(
                    title = { Text(config.title, fontWeight = FontWeight.Bold) },
                    navigationIcon = {
                        IconButton(onClick = onExit) {
                            Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "返回")
                        }
                    }
                )
            }
        ) { innerPadding ->
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .padding(24.dp),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Text("目前沒有符合條件的題目", style = MaterialTheme.typography.titleLarge)
                    Button(onClick = onExit) { Text("返回") }
                }
            }
        }
        return
    }

    var currentIndex by remember(config) { mutableIntStateOf(0) }
    var selectedAnswer by remember(config, currentIndex) { mutableStateOf<Int?>(null) }
    var isSubmitted by remember(config, currentIndex) { mutableStateOf(false) }
    var isCurrentCorrect by remember(config, currentIndex) { mutableStateOf(false) }
    var masteredJustNow by remember(config, currentIndex) { mutableStateOf(false) }
    var showHint by remember(config, currentIndex) { mutableStateOf(false) }

    var score by remember(config) { mutableIntStateOf(0) }
    var combo by remember(config) { mutableIntStateOf(0) }
    var maxCombo by remember(config) { mutableIntStateOf(0) }
    var hearts by remember(config) { mutableIntStateOf(3) }
    var secondsLeft by remember(config) { mutableIntStateOf(90) }
    var questionStartMillis by remember(config, currentIndex) { mutableLongStateOf(System.currentTimeMillis()) }
    var lastEarnedPoints by remember(config, currentIndex) { mutableIntStateOf(0) }

    var isFinished by remember(config) { mutableStateOf(false) }
    var scoreSubmittedToRepo by remember(config) { mutableStateOf(false) }

    val answeredHistory = remember(config) { mutableStateListOf<AnsweredEntry>() }

    fun finishSession() {
        if (!isFinished) {
            isFinished = true
            if (!scoreSubmittedToRepo && answeredHistory.isNotEmpty()) {
                scoreSubmittedToRepo = true
                val correctCount = answeredHistory.count { it.isCorrect }
                val accuracy = (correctCount * 100) / answeredHistory.size
                when (config.mode) {
                    SessionMode.QUIZ -> {
                        val finalScore = if (questions.isNotEmpty()) {
                            (correctCount * 100) / questions.size
                        } else 0
                        onQuizFinished(config.title, finalScore, 100, accuracy, maxCombo)
                    }
                    SessionMode.COMPETITION -> {
                        onCompetitionFinished(config.title, score, accuracy, maxCombo)
                    }
                    else -> Unit
                }
            }
        }
    }

    // Countdown timer for Competition Mode
    if (config.mode == SessionMode.COMPETITION && !isFinished) {
        LaunchedEffect(config) {
            while (secondsLeft > 0 && !isFinished) {
                delay(1000L)
                secondsLeft -= 1
            }
            if (secondsLeft <= 0) {
                finishSession()
            }
        }
    }

    if (isFinished) {
        SessionSummaryScreen(
            config = config,
            entries = answeredHistory,
            competitionScore = score,
            maxCombo = maxCombo,
            onRestart = onRestart,
            onReviewWrongOnes = onReviewWrongOnes,
            onExit = onExit
        )
        return
    }

    val currentQuestion = questions[currentIndex]

    fun submitAnswer(pickedIndex: Int) {
        if (isSubmitted) return
        selectedAnswer = pickedIndex
        val correct = when (currentQuestion) {
            is ZhuyinQuestion -> pickedIndex == currentQuestion.correctIndex
            is TypoQuestion -> pickedIndex == currentQuestion.wrongCharIndex
            is SentenceUsageQuestion -> pickedIndex == currentQuestion.correctIndex
        }

        val previousRecord = existingMistakes[currentQuestion.id]
        masteredJustNow = correct &&
            previousRecord != null &&
            !previousRecord.mastered &&
            (previousRecord.reviewCorrectStreak + 1 >= ProgressRepository.MASTERY_STREAK_REQUIRED)

        isCurrentCorrect = correct
        isSubmitted = true
        answeredHistory += AnsweredEntry(currentQuestion, correct)
        onAnswerRecorded(currentQuestion.id, correct)

        if (correct) {
            combo += 1
            maxCombo = maxOf(maxCombo, combo)
            if (config.mode == SessionMode.COMPETITION) {
                val elapsedSec = ((System.currentTimeMillis() - questionStartMillis) / 1000L).toInt()
                val speedBonus = (50 - elapsedSec * 5).coerceIn(10, 50)
                val multiplier = when {
                    combo >= 10 -> 3.0
                    combo >= 6 -> 2.0
                    combo >= 3 -> 1.5
                    else -> 1.0
                }
                val gained = ((100 + speedBonus) * multiplier).toInt()
                lastEarnedPoints = gained
                score += gained
            }
        } else {
            combo = 0
            lastEarnedPoints = 0
            if (config.mode == SessionMode.COMPETITION) {
                hearts = (hearts - 1).coerceAtLeast(0)
            }
        }
    }

    fun goNext() {
        if (config.mode == SessionMode.COMPETITION && hearts <= 0) {
            finishSession()
            return
        }
        if (currentIndex + 1 < questions.size) {
            currentIndex += 1
        } else {
            finishSession()
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.background
                ),
                title = {
                    Column {
                        Text(
                            text = config.title,
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.ExtraBold
                        )
                        Text(
                            text = if (config.mode == SessionMode.COMPETITION) {
                                "得分 $score 分"
                            } else {
                                "第 ${currentIndex + 1} / ${questions.size} 題"
                            },
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onExit) {
                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "返回")
                    }
                },
                actions = {
                    if (config.mode == SessionMode.COMPETITION) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            modifier = Modifier.padding(end = 12.dp)
                        ) {
                            Row(horizontalArrangement = Arrangement.spacedBy(2.dp)) {
                                repeat(3) { i ->
                                    Icon(
                                        imageVector = if (i < hearts) Icons.Rounded.Favorite else Icons.Rounded.FavoriteBorder,
                                        contentDescription = null,
                                        tint = BossCrimson,
                                        modifier = Modifier.size(20.dp)
                                    )
                                }
                            }
                            Surface(
                                color = if (secondsLeft <= 15) WrongCoralContainer else MaterialTheme.colorScheme.secondaryContainer,
                                shape = RoundedCornerShape(50)
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.Rounded.Timer,
                                        contentDescription = null,
                                        tint = if (secondsLeft <= 15) WrongCoral else AmberSecondary,
                                        modifier = Modifier.size(16.dp)
                                    )
                                    Text(
                                        text = "${secondsLeft}s",
                                        fontWeight = FontWeight.ExtraBold,
                                        color = if (secondsLeft <= 15) WrongCoral else AmberSecondary
                                    )
                                }
                            }
                        }
                    } else if (config.mode == SessionMode.PRACTICE || config.mode == SessionMode.MISTAKE_REVIEW) {
                        if (!isSubmitted && !showHint) {
                            TextButton(onClick = { showHint = true }) {
                                Icon(
                                    imageVector = Icons.Rounded.Lightbulb,
                                    contentDescription = null,
                                    tint = AmberSecondary,
                                    modifier = Modifier.size(18.dp)
                                )
                                Spacer(modifier = Modifier.width(4.dp))
                                Text("提示", fontWeight = FontWeight.Bold, color = AmberSecondary)
                            }
                        } else if (answeredHistory.isNotEmpty()) {
                            TextButton(onClick = { finishSession() }) {
                                Text("結算", fontWeight = FontWeight.Bold)
                            }
                        }
                    }
                }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            if (config.mode != SessionMode.COMPETITION) {
                LinearProgressIndicator(
                    progress = { (currentIndex + 1).toFloat() / questions.size.toFloat() },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(6.dp),
                    color = MaterialTheme.colorScheme.primary,
                    trackColor = MaterialTheme.colorScheme.surfaceVariant
                )
            } else {
                LinearProgressIndicator(
                    progress = { secondsLeft / 90f },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(6.dp),
                    color = if (secondsLeft <= 15) WrongCoral else AmberSecondary,
                    trackColor = MaterialTheme.colorScheme.surfaceVariant
                )
            }

            Column(
                modifier = Modifier
                    .weight(1f)
                    .verticalScroll(rememberScrollState())
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                // Header tag row + Combo badge
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    QuestionTagRow(question = currentQuestion)
                    if (combo >= 2) {
                        Surface(
                            color = Color(0xFFFFE7C2),
                            shape = RoundedCornerShape(50)
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(3.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.LocalFireDepartment,
                                    contentDescription = null,
                                    tint = AmberSecondary,
                                    modifier = Modifier.size(16.dp)
                                )
                                Text(
                                    text = "$combo 連擊",
                                    color = AmberSecondary,
                                    fontWeight = FontWeight.ExtraBold,
                                    style = MaterialTheme.typography.labelMedium
                                )
                            }
                        }
                    }
                }

                // Render the specific question body
                when (currentQuestion) {
                    is ZhuyinQuestion -> ZhuyinQuestionBody(
                        question = currentQuestion,
                        selectedIndex = selectedAnswer,
                        isSubmitted = isSubmitted,
                        showHint = showHint,
                        onSelectOption = ::submitAnswer,
                        onSpeak = onSpeak
                    )

                    is TypoQuestion -> TypoQuestionBody(
                        question = currentQuestion,
                        selectedCharIndex = selectedAnswer,
                        isSubmitted = isSubmitted,
                        showHint = showHint,
                        onSelectCharIndex = ::submitAnswer,
                        onSpeak = onSpeak
                    )

                    is SentenceUsageQuestion -> SentenceUsageQuestionBody(
                        question = currentQuestion,
                        selectedIndex = selectedAnswer,
                        isSubmitted = isSubmitted,
                        showHint = showHint,
                        onSelectOption = ::submitAnswer,
                        onSpeak = onSpeak
                    )
                }

                if (config.mode == SessionMode.COMPETITION && isSubmitted && lastEarnedPoints > 0) {
                    Surface(
                        color = Color(0xFFFFF3C4),
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = "+$lastEarnedPoints 分！" + if (combo >= 3) "（連擊倍率啟動！）" else "",
                            color = AmberSecondary,
                            fontWeight = FontWeight.ExtraBold,
                            textAlign = TextAlign.Center,
                            modifier = Modifier.padding(vertical = 8.dp)
                        )
                    }
                }

                AnimatedVisibility(visible = isSubmitted) {
                    ExplanationBanner(
                        isCorrect = isCurrentCorrect,
                        question = currentQuestion,
                        onSpeak = onSpeak,
                        masteredJustNow = masteredJustNow
                    )
                }

                Spacer(modifier = Modifier.height(12.dp))
            }

            // Bottom action bar once submitted
            if (isSubmitted) {
                Surface(
                    tonalElevation = 4.dp,
                    shadowElevation = 6.dp,
                    color = MaterialTheme.colorScheme.surface
                ) {
                    val isLast = currentIndex + 1 >= questions.size ||
                        (config.mode == SessionMode.COMPETITION && hearts <= 0)
                    Button(
                        onClick = ::goNext,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp)
                            .height(54.dp),
                        shape = RoundedCornerShape(16.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = if (isCurrentCorrect) CorrectGreen else MaterialTheme.colorScheme.primary
                        )
                    ) {
                        Text(
                            text = if (isLast) "查看成績結算" else "下一題",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.ExtraBold
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Icon(Icons.AutoMirrored.Rounded.ArrowForward, contentDescription = null)
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun SessionSummaryScreen(
    config: SessionConfig,
    entries: List<AnsweredEntry>,
    competitionScore: Int,
    maxCombo: Int,
    onRestart: () -> Unit,
    onReviewWrongOnes: (List<WordQuestion>) -> Unit,
    onExit: () -> Unit
) {
    val total = entries.size.coerceAtLeast(1)
    val correctCount = entries.count { it.isCorrect }
    val accuracy = (correctCount * 100) / total
    val wrongQuestions = entries.filter { !it.isCorrect }.map { it.question }

    val quizScore100 = if (config.questions.isNotEmpty()) {
        (correctCount * 100) / config.questions.size
    } else accuracy

    val rankLabel = when (config.mode) {
        SessionMode.COMPETITION -> when {
            competitionScore >= 2500 -> "翰林院狀元"
            competitionScore >= 1600 -> "金榜題名・榜眼"
            competitionScore >= 1000 -> "神速小達人・探花"
            competitionScore >= 500 -> "勤學舉人"
            else -> "國字新秀"
        }

        else -> when {
            accuracy == 100 -> "S 級・國字滿分狀元"
            accuracy >= 90 -> "A+ 級・頂尖學霸"
            accuracy >= 80 -> "A 級・表現超棒"
            accuracy >= 60 -> "B 級・穩定進步中"
            else -> "C 級・複習錯題會更強！"
        }
    }

    val starCount = when {
        accuracy >= 95 -> 5
        accuracy >= 80 -> 4
        accuracy >= 60 -> 3
        accuracy >= 40 -> 2
        else -> 1
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("${config.title}・成績單", fontWeight = FontWeight.ExtraBold) },
                navigationIcon = {
                    IconButton(onClick = onExit) {
                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "返回")
                    }
                }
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
            item {
                Card(
                    shape = RoundedCornerShape(24.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(22.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.EmojiEvents,
                            contentDescription = null,
                            tint = GoldStar,
                            modifier = Modifier.size(54.dp)
                        )
                        Text(
                            text = if (config.mode == SessionMode.COMPETITION) {
                                "$competitionScore 分"
                            } else {
                                "$quizScore100 分"
                            },
                            fontSize = 44.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = MaterialTheme.colorScheme.onPrimaryContainer
                        )
                        Surface(
                            color = MaterialTheme.colorScheme.primary,
                            shape = RoundedCornerShape(50)
                        ) {
                            Text(
                                text = rankLabel,
                                color = Color.White,
                                fontWeight = FontWeight.ExtraBold,
                                modifier = Modifier.padding(horizontal = 16.dp, vertical = 6.dp)
                            )
                        }
                        Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                            repeat(5) { idx ->
                                Icon(
                                    imageVector = Icons.Rounded.Star,
                                    contentDescription = null,
                                    tint = if (idx < starCount) GoldStar else Color.Gray.copy(alpha = 0.3f),
                                    modifier = Modifier.size(28.dp)
                                )
                            }
                        }

                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(top = 6.dp),
                            horizontalArrangement = Arrangement.SpaceEvenly
                        ) {
                            SummaryMetric("答對題數", "$correctCount / ${entries.size}")
                            SummaryMetric("正確率", "$accuracy%")
                            SummaryMetric("最高連擊", "$maxCombo 連擊")
                        }
                    }
                }
            }

            // Category accuracy breakdown
            item {
                val byType = QuestionType.entries.mapNotNull { type ->
                    val typeItems = entries.filter { it.question.type == type }
                    if (typeItems.isEmpty()) null else Triple(type, typeItems.count { it.isCorrect }, typeItems.size)
                }
                if (byType.isNotEmpty()) {
                    Card(
                        shape = RoundedCornerShape(18.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Text("各題型表現分析", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.ExtraBold)
                            byType.forEach { (type, right, count) ->
                                val pct = (right * 100) / count
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Text(type.label, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.SemiBold)
                                    Text(
                                        text = "$right / $count ($pct%)",
                                        fontWeight = FontWeight.Bold,
                                        color = if (pct >= 80) CorrectGreen else WrongCoral
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // Action Buttons
            item {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    if (wrongQuestions.isNotEmpty()) {
                        Button(
                            onClick = { onReviewWrongOnes(wrongQuestions) },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(52.dp),
                            shape = RoundedCornerShape(16.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = BossCrimson)
                        ) {
                            Text("馬上重練這次答錯的 ${wrongQuestions.size} 題", fontWeight = FontWeight.ExtraBold)
                        }
                    }
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        OutlinedButton(
                            onClick = onRestart,
                            modifier = Modifier
                                .weight(1f)
                                .height(50.dp),
                            shape = RoundedCornerShape(16.dp)
                        ) {
                            Icon(Icons.Rounded.Refresh, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("再挑戰一次", fontWeight = FontWeight.Bold)
                        }
                        Button(
                            onClick = onExit,
                            modifier = Modifier
                                .weight(1f)
                                .height(50.dp),
                            shape = RoundedCornerShape(16.dp)
                        ) {
                            Text("回到主頁", fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }

            // Full review list
            item {
                Text(
                    text = "逐題解答與解析",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.ExtraBold
                )
            }

            itemsIndexed(entries) { idx, entry ->
                val q = entry.question
                val titleText = when (q) {
                    is ZhuyinQuestion -> "「${q.targetWord}」的「${q.targetChar}」➜ ${q.options[q.correctIndex]}"
                    is TypoQuestion -> "${q.wrongChar} ➜ ${q.correctChar}（${q.correctWord}）"
                    is SentenceUsageQuestion -> "詞語造句：${q.targetWord}"
                }
                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = MaterialTheme.colorScheme.surface,
                    border = BorderStroke(
                        1.dp,
                        if (entry.isCorrect) CorrectGreen.copy(alpha = 0.4f) else WrongCoral.copy(alpha = 0.5f)
                    ),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(
                                imageVector = if (entry.isCorrect) Icons.Rounded.CheckCircle else Icons.Rounded.Close,
                                contentDescription = null,
                                tint = if (entry.isCorrect) CorrectGreen else WrongCoral,
                                modifier = Modifier.size(20.dp)
                            )
                            Text(
                                text = "${idx + 1}. $titleText",
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.ExtraBold
                            )
                        }
                        Text(
                            text = q.explanation,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun SummaryMetric(label: String, value: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(
            text = value,
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.ExtraBold,
            color = MaterialTheme.colorScheme.onPrimaryContainer
        )
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.75f)
        )
    }
}
