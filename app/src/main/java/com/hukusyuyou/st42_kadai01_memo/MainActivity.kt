package com.hukusyuyou.st42_kadai01_memo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.hukusyuyou.st42_kadai01_memo.ui.theme.add.AddScreen
import com.hukusyuyou.st42_kadai01_memo.ui.theme.home.HomeScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            // MainContent呼び出し
            MainContent()
        }
    }

    @Composable
    fun MainContent() {
        Column {
            // ナビゲーションの呼び出し
            AppNavigation()
        }
    }

    // プレビュー
    @Preview(
        showBackground = true,
        widthDp = 320,
        heightDp = 640
    )
    @Composable
    fun PreviewExample() {
        MainContent()
    }
}
