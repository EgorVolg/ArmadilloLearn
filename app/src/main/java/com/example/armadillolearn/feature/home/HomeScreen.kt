package com.example.armadillolearn.feature.home


import com.example.armadillolearn.Word
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable

import androidx.compose.ui.Modifier

@Composable
fun HomeScreen(items: List<Word>, onShowWindow: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .fillMaxHeight()
    ) {
        if (items.isEmpty()) {
            EmptyScreen(onShowWindow)
        } else {
            CardsList(items, onShowWindow)
        }
    }
}