package com.tendchen.chinesewords.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.EmojiEvents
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
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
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
import com.tendchen.chinesewords.data.bank.MiniGameBank
import com.tendchen.chinesewords.data.model.MeaningLinkPair
import com.tendchen.chinesewords.data.model.TypoWhackItem
import com.tendchen.chinesewords.ui.theme.AmberSecondary
import com.tendchen.chinesewords.ui.theme.CorrectGreen
import com.tendchen.chinesewords.ui.theme.CorrectGreenContainer
import com.tendchen.chinesewords.ui.theme.GoldStar
import com.tendchen.chinesewords.ui.theme.TypoOrange
import com.tendchen.chinesewords.ui.theme.TypoOrangeSoft
import com.tendchen.chinesewords.ui.theme.UsagePurple
import com.tendchen.chinesewords.ui.theme.UsagePurpleSoft
import com.tendchen.chinesewords.ui.theme.WrongCoral
import com.tendchen.chinesewords.ui.theme.WrongCoralContainer
import com.tendchen.chinesewords.ui.theme.ZhuyinBlue
import com.tendchen.chinesewords.ui.theme.ZhuyinBlueSoft
import kotlinx.coroutines.delay

// =========================================================================
// MINI-GAME 1: 注音翻翻樂 (Zhuyin Memory Match)
// =========================================================================

private data class MemoryTile(
    val uid: String,
    val pairId: String,
    val text: String,
    val isZhuyin: Boolean,
    val tip: String
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ZhuyinMemoryGameScreen(
    isHard: Boolean,
    onWin: () -> Unit,
    onExit: () -> Unit
) {
    var gameSeed by remember { mutableIntStateOf(0) }

    val deck = remember(isHard, gameSeed) {
        val pool = MiniGameBank.zhuyinPairs.filter { it.isHard == isHard }.shuffled().take(6)
        pool.flatMap { p ->
            listOf(
                MemoryTile("${p.id}_w", p.id, p.displayWord, isZhuyin = false, tip = p.tip),
                MemoryTile("${p.id}_z", p.id, p.zhuyin, isZhuyin = true, tip = p.tip)
            )
        }.shuffled()
    }

    val matchedIds = remember(isHard, gameSeed) { mutableStateListOf<String>() }
    var firstFlippedIdx by remember(isHard, gameSeed) { mutableStateOf<Int?>(null) }
    var secondFlippedIdx by remember(isHard, gameSeed) { mutableStateOf<Int?>(null) }
    var isChecking by remember(isHard, gameSeed) { mutableStateOf(false) }
    var moves by remember(isHard, gameSeed) { mutableIntStateOf(0) }
    var lastTip by remember(isHard, gameSeed) { mutableStateOf("翻開兩張卡片，將國字和正確注音配成一對！") }
    var hasRecordedWin by remember(isHard, gameSeed) { mutableStateOf(false) }

    val allMatched = matchedIds.size == deck.size / 2

    LaunchedEffect(firstFlippedIdx, secondFlippedIdx) {
        val f = firstFlippedIdx
        val s = secondFlippedIdx
        if (f != null && s != null) {
            isChecking = true
            moves += 1
            val cardA = deck[f]
            val cardB = deck[s]
            if (cardA.pairId == cardB.pairId && cardA.isZhuyin != cardB.isZhuyin) {
                delay(350L)
                matchedIds += cardA.pairId
                lastTip = "配對成功！${cardA.tip}"
            } else {
                delay(750L)
                lastTip = "再試一次！記住這兩張卡片的位置喔～"
            }
            firstFlippedIdx = null
            secondFlippedIdx = null
            isChecking = false
        }
    }

    LaunchedEffect(allMatched) {
        if (allMatched && !hasRecordedWin) {
            hasRecordedWin = true
            onWin()
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = if (isHard) "注音翻翻樂・魔王版" else "注音翻翻樂",
                        fontWeight = FontWeight.ExtraBold
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onExit) {
                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "返回")
                    }
                },
                actions = {
                    IconButton(onClick = { gameSeed += 1 }) {
                        Icon(Icons.Rounded.Refresh, contentDescription = "重新開始")
                    }
                }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(color = ZhuyinBlueSoft, shape = RoundedCornerShape(50)) {
                    Text(
                        text = "已完成 ${matchedIds.size} / 6 對",
                        color = ZhuyinBlue,
                        fontWeight = FontWeight.ExtraBold,
                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp)
                    )
                }
                Surface(color = MaterialTheme.colorScheme.surfaceVariant, shape = RoundedCornerShape(50)) {
                    Text(
                        text = "翻牌步數：$moves 步",
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp)
                    )
                }
            }

            Surface(
                color = if (allMatched) CorrectGreenContainer else MaterialTheme.colorScheme.secondaryContainer,
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = if (allMatched) "恭喜全數配對成功！總共用了 $moves 步！" else lastTip,
                    color = if (allMatched) CorrectGreen else MaterialTheme.colorScheme.onSecondaryContainer,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.padding(12.dp)
                )
            }

            if (allMatched) {
                val stars = when {
                    moves <= 9 -> 3
                    moves <= 13 -> 2
                    else -> 1
                }
                Card(
                    shape = RoundedCornerShape(22.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.EmojiEvents,
                            contentDescription = null,
                            tint = GoldStar,
                            modifier = Modifier.size(56.dp)
                        )
                        Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            repeat(3) { i ->
                                Icon(
                                    imageVector = Icons.Rounded.Star,
                                    contentDescription = null,
                                    tint = if (i < stars) GoldStar else Color.Gray.copy(alpha = 0.3f),
                                    modifier = Modifier.size(36.dp)
                                )
                            }
                        }
                        Text(
                            text = "太厲害了！記憶與注音都滿分！",
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.ExtraBold
                        )
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            OutlinedButton(
                                onClick = onExit,
                                modifier = Modifier.weight(1f),
                                shape = RoundedCornerShape(14.dp)
                            ) { Text("回遊樂場") }
                            Button(
                                onClick = { gameSeed += 1 },
                                modifier = Modifier.weight(1f),
                                shape = RoundedCornerShape(14.dp)
                            ) { Text("再玩一局") }
                        }
                    }
                }
            } else {
                Column(
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                    modifier = Modifier.weight(1f)
                ) {
                    deck.chunked(3).forEachIndexed { rowIdx, rowCards ->
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            rowCards.forEachIndexed { colIdx, tile ->
                                val idx = rowIdx * 3 + colIdx
                                val isMatched = tile.pairId in matchedIds
                                val isFaceUp = isMatched || idx == firstFlippedIdx || idx == secondFlippedIdx

                                val cardBg = when {
                                    isMatched -> CorrectGreenContainer
                                    isFaceUp && tile.isZhuyin -> Color(0xFFFFF3C4)
                                    isFaceUp -> ZhuyinBlueSoft
                                    else -> ZhuyinBlue
                                }
                                val borderColor = when {
                                    isMatched -> CorrectGreen
                                    isFaceUp -> ZhuyinBlue
                                    else -> ZhuyinBlue
                                }

                                Surface(
                                    modifier = Modifier
                                        .weight(1f)
                                        .aspectRatio(1.05f),
                                    shape = RoundedCornerShape(18.dp),
                                    color = cardBg,
                                    border = BorderStroke(2.dp, borderColor.copy(alpha = 0.6f)),
                                    shadowElevation = if (isMatched) 0.dp else 3.dp,
                                    onClick = {
                                        if (isChecking || isMatched || idx == firstFlippedIdx) return@Surface
                                        if (firstFlippedIdx == null) {
                                            firstFlippedIdx = idx
                                        } else if (secondFlippedIdx == null) {
                                            secondFlippedIdx = idx
                                        }
                                    }
                                ) {
                                    Box(
                                        contentAlignment = Alignment.Center,
                                        modifier = Modifier.padding(6.dp)
                                    ) {
                                        if (isFaceUp) {
                                            Text(
                                                text = tile.text,
                                                fontSize = if (tile.isZhuyin) 22.sp else 18.sp,
                                                fontWeight = FontWeight.ExtraBold,
                                                color = if (isMatched) CorrectGreen else MaterialTheme.colorScheme.onSurface,
                                                textAlign = TextAlign.Center
                                            )
                                        } else {
                                            Text(
                                                text = "？",
                                                fontSize = 30.sp,
                                                fontWeight = FontWeight.ExtraBold,
                                                color = Color.White
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

// =========================================================================
// MINI-GAME 2: 錯字抓抓樂 (Typo Whack Speed Game)
// =========================================================================

private data class WhackRound(
    val typoItem: TypoWhackItem,
    val cards: List<String>,
    val imposterIndex: Int
)

private fun generateWhackRound(isHard: Boolean): WhackRound {
    val pool = MiniGameBank.typoWhackItems.filter { if (isHard) it.isHard else true }
    val picked = pool.random()
    val distractors = MiniGameBank.correctWordsPool
        .filter { it != picked.correctWord }
        .shuffled()
        .take(5)
    val all = (distractors + picked.wrongWord).shuffled()
    return WhackRound(
        typoItem = picked,
        cards = all,
        imposterIndex = all.indexOf(picked.wrongWord)
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TypoWhackGameScreen(
    isHard: Boolean,
    onScoreFinished: (Int) -> Unit,
    onExit: () -> Unit
) {
    var gameSeed by remember { mutableIntStateOf(0) }
    var timeLeft by remember(isHard, gameSeed) { mutableIntStateOf(45) }
    var score by remember(isHard, gameSeed) { mutableIntStateOf(0) }
    var combo by remember(isHard, gameSeed) { mutableIntStateOf(0) }
    var solvedCount by remember(isHard, gameSeed) { mutableIntStateOf(0) }
    var round by remember(isHard, gameSeed) { mutableStateOf(generateWhackRound(isHard)) }
    var feedbackText by remember(isHard, gameSeed) { mutableStateOf("快找出 6 個詞語裡唯一的錯別字！") }
    var feedbackPositive by remember(isHard, gameSeed) { mutableStateOf(true) }
    var isOver by remember(isHard, gameSeed) { mutableStateOf(false) }

    LaunchedEffect(isHard, gameSeed) {
        while (timeLeft > 0) {
            delay(1000L)
            timeLeft -= 1
        }
        isOver = true
        onScoreFinished(score)
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = if (isHard) "錯字抓抓樂・魔王版" else "錯字抓抓樂",
                        fontWeight = FontWeight.ExtraBold
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onExit) {
                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "返回")
                    }
                },
                actions = {
                    Surface(
                        color = if (timeLeft <= 10) WrongCoralContainer else TypoOrangeSoft,
                        shape = RoundedCornerShape(50),
                        modifier = Modifier.padding(end = 12.dp)
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Icon(
                                Icons.Rounded.Timer,
                                contentDescription = null,
                                tint = if (timeLeft <= 10) WrongCoral else TypoOrange,
                                modifier = Modifier.size(16.dp)
                            )
                            Text(
                                text = "${timeLeft}s",
                                fontWeight = FontWeight.ExtraBold,
                                color = if (timeLeft <= 10) WrongCoral else TypoOrange
                            )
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
            LinearProgressIndicator(
                progress = { timeLeft / 45f },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(6.dp),
                color = if (timeLeft <= 10) WrongCoral else TypoOrange
            )

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "得分：$score 分",
                        style = MaterialTheme.typography.headlineMedium,
                        fontWeight = FontWeight.ExtraBold,
                        color = TypoOrange
                    )
                    if (combo >= 2) {
                        Surface(color = Color(0xFFFFE7C2), shape = RoundedCornerShape(50)) {
                            Row(
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(
                                    Icons.Rounded.LocalFireDepartment,
                                    contentDescription = null,
                                    tint = AmberSecondary,
                                    modifier = Modifier.size(16.dp)
                                )
                                Text(
                                    text = "$combo 連擊",
                                    color = AmberSecondary,
                                    fontWeight = FontWeight.ExtraBold
                                )
                            }
                        }
                    }
                }

                if (isOver) {
                    Card(
                        shape = RoundedCornerShape(24.dp),
                        colors = CardDefaults.cardColors(containerColor = TypoOrangeSoft),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(24.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Icon(
                                Icons.Rounded.EmojiEvents,
                                contentDescription = null,
                                tint = GoldStar,
                                modifier = Modifier.size(58.dp)
                            )
                            Text("時間到！抓錯字大師結算", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.ExtraBold)
                            Text("$score 分", fontSize = 42.sp, fontWeight = FontWeight.ExtraBold, color = TypoOrange)
                            Text("總共抓出 $solvedCount 個搗蛋錯別字！", style = MaterialTheme.typography.bodyLarge)
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                OutlinedButton(
                                    onClick = onExit,
                                    modifier = Modifier.weight(1f),
                                    shape = RoundedCornerShape(14.dp)
                                ) { Text("回遊樂場") }
                                Button(
                                    onClick = { gameSeed += 1 },
                                    modifier = Modifier.weight(1f),
                                    shape = RoundedCornerShape(14.dp),
                                    colors = ButtonDefaults.buttonColors(containerColor = TypoOrange)
                                ) { Text("再戰 45 秒") }
                            }
                        }
                    }
                } else {
                    Surface(
                        color = if (feedbackPositive) CorrectGreenContainer else WrongCoralContainer,
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = feedbackText,
                            color = if (feedbackPositive) CorrectGreen else WrongCoral,
                            fontWeight = FontWeight.Bold,
                            textAlign = TextAlign.Center,
                            modifier = Modifier.padding(12.dp)
                        )
                    }

                    // 3 rows x 2 columns of big idiom cards
                    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        round.cards.chunked(2).forEachIndexed { rowIdx, rowItems ->
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                rowItems.forEachIndexed { colIdx, wordText ->
                                    val idx = rowIdx * 2 + colIdx
                                    Surface(
                                        modifier = Modifier
                                            .weight(1f)
                                            .height(92.dp),
                                        shape = RoundedCornerShape(20.dp),
                                        color = MaterialTheme.colorScheme.surface,
                                        border = BorderStroke(1.5.dp, TypoOrange.copy(alpha = 0.35f)),
                                        shadowElevation = 3.dp,
                                        onClick = {
                                            if (idx == round.imposterIndex) {
                                                combo += 1
                                                solvedCount += 1
                                                val gained = 100 + (combo - 1) * 25
                                                score += gained
                                                val t = round.typoItem
                                                feedbackPositive = true
                                                feedbackText = "抓到了！+${gained}分｜${t.wrongChar} ➜ ${t.correctChar}（${t.correctWord}：${t.tip}）"
                                                round = generateWhackRound(isHard)
                                            } else {
                                                combo = 0
                                                score = (score - 30).coerceAtLeast(0)
                                                feedbackPositive = false
                                                feedbackText = "「$wordText」是正確的詞語喔！再仔細找找錯字！(-30分)"
                                            }
                                        }
                                    ) {
                                        Box(contentAlignment = Alignment.Center) {
                                            Text(
                                                text = wordText,
                                                fontSize = 24.sp,
                                                fontWeight = FontWeight.ExtraBold,
                                                letterSpacing = 3.sp
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

// =========================================================================
// MINI-GAME 3: 詞義連連看 (Meaning Link)
// =========================================================================

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MeaningLinkGameScreen(
    isHard: Boolean,
    onScoreFinished: (Int) -> Unit,
    onExit: () -> Unit
) {
    val totalWaves = 3
    var gameSeed by remember { mutableIntStateOf(0) }
    var waveIndex by remember(isHard, gameSeed) { mutableIntStateOf(0) }
    var score by remember(isHard, gameSeed) { mutableIntStateOf(0) }
    var combo by remember(isHard, gameSeed) { mutableIntStateOf(0) }
    var isOver by remember(isHard, gameSeed) { mutableStateOf(false) }

    val waves: List<List<MeaningLinkPair>> = remember(isHard, gameSeed) {
        val pool = MiniGameBank.meaningLinkPairs.filter { if (isHard) it.isHard else !it.isHard }
            .ifEmpty { MiniGameBank.meaningLinkPairs }
            .shuffled()
        pool.chunked(4).take(totalWaves)
    }

    val currentWavePairs = waves.getOrElse(waveIndex) { emptyList() }
    val leftWords = remember(waveIndex, gameSeed, isHard) { currentWavePairs.shuffled() }
    val rightMeanings = remember(waveIndex, gameSeed, isHard) { currentWavePairs.shuffled() }

    val matchedIds = remember(waveIndex, gameSeed, isHard) { mutableStateListOf<String>() }
    var selectedLeftId by remember(waveIndex, gameSeed, isHard) { mutableStateOf<String?>(null) }
    var feedback by remember(waveIndex, gameSeed, isHard) { mutableStateOf("先點選左邊的詞語，再點選右邊對應的意思！") }
    var feedbackGood by remember(waveIndex, gameSeed, isHard) { mutableStateOf(true) }

    fun handleRightClick(meaningPair: MeaningLinkPair) {
        val leftId = selectedLeftId ?: run {
            feedbackGood = false
            feedback = "請先點選左邊的詞語卡片喔！"
            return
        }
        if (leftId == meaningPair.id) {
            matchedIds += leftId
            selectedLeftId = null
            combo += 1
            val pts = 100 + (combo - 1) * 20
            score += pts
            feedbackGood = true
            feedback = "配對正確！+${pts}分（${meaningPair.word}＝${meaningPair.meaning}）"

            if (matchedIds.size == currentWavePairs.size) {
                if (waveIndex + 1 < waves.size) {
                    waveIndex += 1
                } else {
                    isOver = true
                    onScoreFinished(score)
                }
            }
        } else {
            combo = 0
            score = (score - 20).coerceAtLeast(0)
            selectedLeftId = null
            feedbackGood = false
            feedback = "意思不太對喔，再想一下這個詞語的涵義！"
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = if (isHard) "詞義連連看・魔王版" else "詞義連連看",
                        fontWeight = FontWeight.ExtraBold
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onExit) {
                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "返回")
                    }
                },
                actions = {
                    IconButton(onClick = { gameSeed += 1 }) {
                        Icon(Icons.Rounded.Refresh, contentDescription = "重新開始")
                    }
                }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(color = UsagePurpleSoft, shape = RoundedCornerShape(50)) {
                    Text(
                        text = "第 ${waveIndex + 1} / ${waves.size} 回合",
                        color = UsagePurple,
                        fontWeight = FontWeight.ExtraBold,
                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp)
                    )
                }
                Text(
                    text = "得分：$score 分",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.ExtraBold,
                    color = UsagePurple
                )
            }

            if (isOver) {
                Card(
                    shape = RoundedCornerShape(24.dp),
                    colors = CardDefaults.cardColors(containerColor = UsagePurpleSoft),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Icon(
                            Icons.Rounded.AutoAwesome,
                            contentDescription = null,
                            tint = UsagePurple,
                            modifier = Modifier.size(56.dp)
                        )
                        Text("全部回合通關成功！", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.ExtraBold)
                        Text("$score 分", fontSize = 42.sp, fontWeight = FontWeight.ExtraBold, color = UsagePurple)
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            OutlinedButton(
                                onClick = onExit,
                                modifier = Modifier.weight(1f),
                                shape = RoundedCornerShape(14.dp)
                            ) { Text("回遊樂場") }
                            Button(
                                onClick = { gameSeed += 1 },
                                modifier = Modifier.weight(1f),
                                shape = RoundedCornerShape(14.dp),
                                colors = ButtonDefaults.buttonColors(containerColor = UsagePurple)
                            ) { Text("再玩一次") }
                        }
                    }
                }
            } else {
                Surface(
                    color = if (feedbackGood) CorrectGreenContainer else WrongCoralContainer,
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = feedback,
                        color = if (feedbackGood) CorrectGreen else WrongCoral,
                        fontWeight = FontWeight.Bold,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.padding(12.dp)
                    )
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    // Left column: Words
                    Column(
                        modifier = Modifier.weight(0.42f),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        leftWords.forEach { item ->
                            val isMatched = item.id in matchedIds
                            val isSelected = selectedLeftId == item.id
                            Surface(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(78.dp),
                                shape = RoundedCornerShape(16.dp),
                                color = when {
                                    isMatched -> CorrectGreenContainer
                                    isSelected -> UsagePurple
                                    else -> MaterialTheme.colorScheme.surface
                                },
                                border = BorderStroke(
                                    width = if (isSelected) 2.5.dp else 1.dp,
                                    color = when {
                                        isMatched -> CorrectGreen
                                        isSelected -> UsagePurple
                                        else -> UsagePurple.copy(alpha = 0.35f)
                                    }
                                ),
                                onClick = {
                                    if (!isMatched) selectedLeftId = item.id
                                }
                            ) {
                                Box(contentAlignment = Alignment.Center, modifier = Modifier.padding(6.dp)) {
                                    Text(
                                        text = item.word,
                                        fontSize = 18.sp,
                                        fontWeight = FontWeight.ExtraBold,
                                        color = when {
                                            isMatched -> CorrectGreen
                                            isSelected -> Color.White
                                            else -> MaterialTheme.colorScheme.onSurface
                                        },
                                        textAlign = TextAlign.Center
                                    )
                                }
                            }
                        }
                    }

                    // Right column: Meanings
                    Column(
                        modifier = Modifier.weight(0.58f),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        rightMeanings.forEach { item ->
                            val isMatched = item.id in matchedIds
                            Surface(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(78.dp),
                                shape = RoundedCornerShape(16.dp),
                                color = if (isMatched) CorrectGreenContainer else MaterialTheme.colorScheme.surface,
                                border = BorderStroke(
                                    width = 1.dp,
                                    color = if (isMatched) CorrectGreen else MaterialTheme.colorScheme.outline.copy(alpha = 0.5f)
                                ),
                                onClick = {
                                    if (!isMatched) handleRightClick(item)
                                }
                            ) {
                                Box(
                                    contentAlignment = Alignment.CenterStart,
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                                ) {
                                    Text(
                                        text = item.meaning,
                                        style = MaterialTheme.typography.bodyMedium,
                                        fontWeight = FontWeight.SemiBold,
                                        color = if (isMatched) CorrectGreen else MaterialTheme.colorScheme.onSurface
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
