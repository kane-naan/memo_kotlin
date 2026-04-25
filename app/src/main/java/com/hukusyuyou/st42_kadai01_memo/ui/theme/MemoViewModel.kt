package com.hukusyuyou.st42_kadai01_memo.ui.theme

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

data class MemoDataUiState(
    val memoCount: Int = 0,
    val isLoading: Boolean = false,
    val errorMessage: String? = null
)

class MemoViewModel: ViewModel() {
    // 変数定義
    private val _count = MutableStateFlow(0)
    val count : StateFlow<Int> = _count.asStateFlow()

    // 関数
    fun increment(){
        _count.value++
    }

}

@Composable
fun CounterScreenViewModel(
    viewModel: MemoViewModel = viewModel()){
    val count = viewModel.count.collectAsState()
    Column {
        Text("データが保持されている: ${count.value}")
        Button(onClick = {viewModel.increment()}) {
            Text("+1")
        }
    }
}