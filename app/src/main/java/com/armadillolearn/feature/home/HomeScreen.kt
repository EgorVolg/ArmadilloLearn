package com.armadillolearn.feature.home

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.unit.dp
import com.armadillolearn.core.ui.theme.AppBorderDark
import com.armadillolearn.core.ui.theme.AppBorderLight
import com.armadillolearn.core.ui.theme.LocalIsDarkTheme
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
            .fillMaxSize()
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
