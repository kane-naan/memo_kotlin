package com.hukusyuyou.st42_kadai01_memo

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.hukusyuyou.st42_kadai01_memo.ui.theme.add.AddScreen
import com.hukusyuyou.st42_kadai01_memo.ui.theme.home.HomeScreen

// NavController記載
@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    NavHost(
        navController = navController,
        startDestination = "home"
    ) {
        // 画面の設定
        composable("home") {
            HomeScreen(
                // 指定した画面に進む
                onNavigateToAdd = {
                    navController.navigate("add")
                }
            )
        }

        composable("add") {
            AddScreen(
                // 画面戻る
                onNavigateToBack = {
                    navController.navigate("home")
                }
            )
        }

    }
}