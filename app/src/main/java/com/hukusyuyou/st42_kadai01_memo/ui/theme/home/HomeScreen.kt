package com.hukusyuyou.st42_kadai01_memo.ui.theme.home

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class) // TopAppBarを使用するために必要
@Composable
fun HomeScreen(
    onNavigateToAdd: () -> Unit,
) {
    Scaffold(
        //  画面上部のバー
        topBar = {
            TopAppBar(
                title = { Text("メモアプリ") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.primary,
                )
            )
        },

        // 右下のボタン
        floatingActionButton = {
            FloatingActionButton(onClick = onNavigateToAdd) {
                Text("+")
            }
        },

        // メインコンテンツ領域
        content = { innerPadding ->
            Column(
                modifier = Modifier
                    .padding(innerPadding)
            ) {
                Text(
                    text = "ここにDBに登録されたデータを表示",
                    modifier = Modifier.padding(16.dp)
                )


            }
        }
    )
}