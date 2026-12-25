package com.tendchen.chinesewords

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.tendchen.chinesewords.ui.ChineseWordsApp
import com.tendchen.chinesewords.ui.theme.ChineseWordsTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ChineseWordsTheme {
                ChineseWordsApp()
            }
        }
    }
}
