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
import com.example.armadillolearn.data.repository.getWords

@Composable
fun HomeScreen(
    onShowWindow: () -> Unit, showToast: (ValidationResult) -> Unit
) {
    val viewModel: AddWordPopUpView = viewModel()
    val items by viewModel.words.collectAsState()
    val context = LocalContext.current

    LaunchedEffect(Unit) {
        viewModel.loadWords(context)
    }

    val wordsCount = getWords(context).size

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .fillMaxHeight()
    ) {
        if (wordsCount == 0) {
            EmptyScreen(onShowWindow)
        } else {
            CardsList(onShowWindow, showToast)
        }
    }
}
