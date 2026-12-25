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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Extension
import androidx.compose.material.icons.rounded.GridView
import androidx.compose.material.icons.rounded.Link
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.TouchApp
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.tendchen.chinesewords.data.model.UserProgressSnapshot
import com.tendchen.chinesewords.ui.theme.BossCrimson
import com.tendchen.chinesewords.ui.theme.TypoOrange
import com.tendchen.chinesewords.ui.theme.TypoOrangeSoft
import com.tendchen.chinesewords.ui.theme.UsagePurple
import com.tendchen.chinesewords.ui.theme.UsagePurpleSoft
import com.tendchen.chinesewords.ui.theme.ZhuyinBlue
import com.tendchen.chinesewords.ui.theme.ZhuyinBlueSoft

@Composable
fun GamesHubScreen(
    progress: UserProgressSnapshot,
    onPlayZhuyinMemory: (isHard: Boolean) -> Unit,
    onPlayTypoWhack: (isHard: Boolean) -> Unit,
    onPlayMeaningLink: (isHard: Boolean) -> Unit,
    modifier: Modifier = Modifier
) {
    var hardMode by remember { mutableStateOf(false) }

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Extension,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.secondary,
                        modifier = Modifier.size(30.dp)
                    )
                    Text(
                        text = "漢字遊樂場",
                        style = MaterialTheme.typography.headlineMedium,
                        fontWeight = FontWeight.ExtraBold
                    )
                }
                Text(
                    text = "邊玩邊記住字音、字形與字義，讓國語越玩越厲害！",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        item {
            Row(
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "遊戲難度：",
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                FilterChip(
                    selected = !hardMode,
                    onClick = { hardMode = false },
                    label = { Text("國小中高年級", fontWeight = FontWeight.Bold) }
                )
                FilterChip(
                    selected = hardMode,
                    onClick = { hardMode = true },
                    label = {
                        Text(
                            text = "魔王常錯字",
                            fontWeight = FontWeight.Bold,
                            color = if (hardMode) BossCrimson else MaterialTheme.colorScheme.onSurface
                        )
                    }
                )
            }
        }

        item {
            MiniGameCard(
                title = "注音翻翻樂",
                categoryBadge = "字音記憶力",
                description = "翻開卡牌，把「國字詞語」和「正確注音」配對成功！用最少步數挑戰三星評價。",
                recordText = "已通關 ${progress.memoryGamesCleared} 次",
                icon = Icons.Rounded.GridView,
                accentColor = ZhuyinBlue,
                softBg = ZhuyinBlueSoft,
                onPlay = { onPlayZhuyinMemory(hardMode) }
            )
        }

        item {
            MiniGameCard(
                title = "錯字抓抓樂",
                categoryBadge = "字形反應力",
                description = "限時 45 秒！6 個成語中藏著 1 個搗蛋錯別字，眼明手快把它抓出來拿連擊高分！",
                recordText = "最高紀錄 ${progress.bestWhackScore} 分",
                icon = Icons.Rounded.TouchApp,
                accentColor = TypoOrange,
                softBg = TypoOrangeSoft,
                onPlay = { onPlayTypoWhack(hardMode) }
            )
        }

        item {
            MiniGameCard(
                title = "詞義連連看",
                categoryBadge = "字義理解力",
                description = "點選左邊的成語詞語，再配對右邊正確的意思！一口氣清空 4 個回合拿高分！",
                recordText = "最高紀錄 ${progress.bestLinkScore} 分",
                icon = Icons.Rounded.Link,
                accentColor = UsagePurple,
                softBg = UsagePurpleSoft,
                onPlay = { onPlayMeaningLink(hardMode) }
            )
        }

        item { Spacer(modifier = Modifier.height(8.dp)) }
    }
}

@Composable
private fun MiniGameCard(
    title: String,
    categoryBadge: String,
    description: String,
    recordText: String,
    icon: ImageVector,
    accentColor: Color,
    softBg: Color,
    onPlay: () -> Unit
) {
    Surface(
        shape = RoundedCornerShape(22.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.5.dp, accentColor.copy(alpha = 0.28f)),
        shadowElevation = 2.dp,
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(56.dp)
                        .clip(RoundedCornerShape(16.dp))
                        .background(softBg),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = icon,
                        contentDescription = null,
                        tint = accentColor,
                        modifier = Modifier.size(32.dp)
                    )
                }
                Column(modifier = Modifier.weight(1f)) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = title,
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.ExtraBold
                        )
                        Surface(
                            color = softBg,
                            shape = RoundedCornerShape(50)
                        ) {
                            Text(
                                text = categoryBadge,
                                color = accentColor,
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                            )
                        }
                    }
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = recordText,
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            Text(
                text = description,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Button(
                onClick = onPlay,
                colors = ButtonDefaults.buttonColors(containerColor = accentColor),
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(46.dp)
            ) {
                Icon(Icons.Rounded.PlayArrow, contentDescription = null)
                Text(text = "開始遊玩", fontWeight = FontWeight.ExtraBold)
            }
        }
    }
}
