package com.example.armadillolearn.feature.home

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import com.example.armadillolearn.feature.add_word.AddWordPopUpView
import com.example.armadillolearn.feature.add_word.ValidationResult
import androidx.compose.ui.platform.LocalContext
import androidx.compose.runtime.LaunchedEffect

@Composable
fun HomeScreen(
    onShowWindow: () -> Unit, showToast: (ValidationResult) -> Unit
) {
    val viewModel: AddWordPopUpView = viewModel()
    val allWords by viewModel.allWords.collectAsState()
    val context = LocalContext.current

    LaunchedEffect(Unit) {
        viewModel.loadWords(context)
    }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .fillMaxHeight()
    ) {
        if (allWords.isEmpty()) {
            EmptyScreen(onShowWindow)
        } else {
            CardsList(onShowWindow, showToast)
        }
    }
}
