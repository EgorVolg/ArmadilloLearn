package com.armadillolearn.feature.home

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import com.armadillolearn.feature.add_word.components.WordsViewModel
import com.armadillolearn.feature.add_word.components.ValidationResult

@Composable
fun HomeScreen(
    viewModel: WordsViewModel,
    onShowWindow: () -> Unit,
    showToast: (ValidationResult) -> Unit
) {
    val allWords by viewModel.allWords.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .fillMaxHeight()
    ) {
        if (allWords.isEmpty()) {
            EmptyScreen(onShowWindow)
        } else {
            CardsList(
                viewModel = viewModel,
                onShowWindow = onShowWindow,
                showToast = showToast
            )
        }
    }
}
