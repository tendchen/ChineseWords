package com.tendchen.chinesewords.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material.icons.rounded.CloudDone
import androidx.compose.material.icons.rounded.CloudOff
import androidx.compose.material.icons.rounded.Language
import androidx.compose.material.icons.rounded.PhoneAndroid
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.Settings
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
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
import com.tendchen.chinesewords.data.bank.QuestionBank
import com.tendchen.chinesewords.data.repository.UsageStatsSnapshot
import com.tendchen.chinesewords.ui.theme.AmberSecondary
import com.tendchen.chinesewords.ui.theme.CorrectGreen
import com.tendchen.chinesewords.ui.theme.CorrectGreenContainer
import com.tendchen.chinesewords.ui.theme.JadeContainer
import com.tendchen.chinesewords.ui.theme.JadePrimary
import com.tendchen.chinesewords.ui.theme.UsagePurple
import com.tendchen.chinesewords.ui.theme.ZhuyinBlue
import com.tendchen.chinesewords.ui.theme.ZhuyinBlueSoft

@Composable
fun CircledInfoIconButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    tint: Color = Color.White,
    bgColor: Color = Color.White.copy(alpha = 0.22f)
) {
    Surface(
        onClick = onClick,
        shape = CircleShape,
        color = bgColor,
        modifier = modifier.size(40.dp)
    ) {
        Box(contentAlignment = Alignment.Center) {
            Icon(
                imageVector = Icons.Outlined.Info,
                contentDescription = "App 介紹與使用統計",
                tint = tint,
                modifier = Modifier.size(24.dp)
            )
        }
    }
}

@Composable
fun AppInfoStatsDialog(
    stats: UsageStatsSnapshot,
    onRefresh: () -> Unit,
    onUpdateServerUrl: (String) -> Unit,
    onDismiss: () -> Unit
) {
    var showServerSettings by remember { mutableStateOf(false) }
    var urlDraft by remember(stats.syncServerUrl) { mutableStateOf(stats.syncServerUrl) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Icon(
                    imageVector = Icons.Outlined.Info,
                    contentDescription = null,
                    tint = JadePrimary,
                    modifier = Modifier.size(26.dp)
                )
                Text(
                    text = "關於「國字小達人」",
                    fontWeight = FontWeight.ExtraBold
                )
            }
        },
        text = {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                // App Intro Card
                Surface(
                    color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f),
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Text(
                            text = "App 簡介",
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.ExtraBold,
                            color = JadePrimary
                        )
                        Text(
                            text = "專為台灣學童打造的「字音、字形、字義」互動學習工具，支援 Android 手機版與 iPhone／電腦網頁版共存使用！",
                            style = MaterialTheme.typography.bodySmall,
                            lineHeight = 19.sp
                        )
                        Text(
                            text = "• 收錄國小 1~6 年級康軒／南一／翰林與混合課本生字＋語音朗讀\n• 多音字（破音字）寶典＋三大題型：選注音、方格挑錯字、詞語造句\n• 練習／100分測驗／90秒極速競賽＋三款趣味小遊戲\n• 智慧錯題本＋大家常錯＆國一～高三先修（共 ${QuestionBank.allQuestions.size} 題）",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            lineHeight = 19.sp
                        )
                    }
                }

                // Usage Stats Header
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(
                            text = "使用人數與次數統計",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.ExtraBold
                        )
                        Text(
                            text = "統計日期：${stats.todayDate}",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    IconButton(onClick = onRefresh, modifier = Modifier.size(36.dp)) {
                        Icon(
                            imageVector = Icons.Rounded.Refresh,
                            contentDescription = "重新同步統計",
                            tint = JadePrimary
                        )
                    }
                }

                // Sync Status Badge
                Surface(
                    color = if (stats.isSyncedWithServer) CorrectGreenContainer else Color(0xFFFFF3C4),
                    shape = RoundedCornerShape(50)
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(5.dp)
                    ) {
                        Icon(
                            imageVector = if (stats.isSyncedWithServer) Icons.Rounded.CloudDone else Icons.Rounded.CloudOff,
                            contentDescription = null,
                            tint = if (stats.isSyncedWithServer) CorrectGreen else AmberSecondary,
                            modifier = Modifier.size(15.dp)
                        )
                        Text(
                            text = if (stats.isSyncedWithServer) {
                                "已與 Cloudflare 雲端計數器即時同步"
                            } else {
                                "本機統計（設定 Cloudflare Worker 網址即可與 GitHub Pages 網頁版同步）"
                            },
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            color = if (stats.isSyncedWithServer) CorrectGreen else AmberSecondary
                        )
                    }
                }

                // Combined Total Highlight Card
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(18.dp))
                        .background(
                            Brush.linearGradient(listOf(JadePrimary, UsagePurple))
                        )
                        .padding(14.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column {
                            Text(
                                text = "合計累積使用次數",
                                color = Color.White.copy(alpha = 0.9f),
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = "今日合計：${stats.combinedToday} 次",
                                color = Color(0xFFFFE082),
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.Bold
                            )
                        }
                        Text(
                            text = "${stats.combinedTotal} 次",
                            color = Color.White,
                            fontSize = 28.sp,
                            fontWeight = FontWeight.ExtraBold
                        )
                    }
                }

                // Mobile vs Web Breakdown
                PlatformStatRow(
                    title = "手機版（Android）",
                    todayCount = stats.mobileToday,
                    totalCount = stats.mobileTotal,
                    icon = Icons.Rounded.PhoneAndroid,
                    accent = JadePrimary,
                    softBg = JadeContainer
                )
                PlatformStatRow(
                    title = "網頁版（Web / iPhone）",
                    todayCount = stats.webToday,
                    totalCount = stats.webTotal,
                    icon = Icons.Rounded.Language,
                    accent = ZhuyinBlue,
                    softBg = ZhuyinBlueSoft
                )

                // Collapsible Sync URL setting
                TextButton(
                    onClick = { showServerSettings = !showServerSettings },
                    modifier = Modifier.align(Alignment.End)
                ) {
                    Icon(Icons.Rounded.Settings, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = if (showServerSettings) "收起同步網址設定" else "設定跨平台同步伺服器",
                        style = MaterialTheme.typography.labelMedium
                    )
                }

                AnimatedVisibility(visible = showServerSettings) {
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        OutlinedTextField(
                            value = urlDraft,
                            onValueChange = { urlDraft = it },
                            label = { Text("Cloudflare Worker 計數網址") },
                            placeholder = { Text("https://chinese-words-stats.你的帳號.workers.dev") },
                            singleLine = true,
                            modifier = Modifier.fillMaxWidth()
                        )
                        Button(
                            onClick = {
                                onUpdateServerUrl(urlDraft)
                                showServerSettings = false
                            },
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text("儲存並立即同步", fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }
        },
        confirmButton = {
            TextButton(onClick = onDismiss) {
                Text("關閉", fontWeight = FontWeight.ExtraBold)
            }
        }
    )
}

@Composable
private fun PlatformStatRow(
    title: String,
    todayCount: Int,
    totalCount: Int,
    icon: ImageVector,
    accent: Color,
    softBg: Color
) {
    Surface(
        shape = RoundedCornerShape(16.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, accent.copy(alpha = 0.3f)),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(softBg),
                contentAlignment = Alignment.Center
            ) {
                Icon(icon, contentDescription = null, tint = accent, modifier = Modifier.size(22.dp))
            }
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.ExtraBold
                )
                Spacer(modifier = Modifier.height(2.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(14.dp)) {
                    Text(
                        text = "當天：$todayCount 次",
                        style = MaterialTheme.typography.bodySmall,
                        fontWeight = FontWeight.Bold,
                        color = accent
                    )
                    Text(
                        text = "累積：$totalCount 次",
                        style = MaterialTheme.typography.bodySmall,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
    }
}
