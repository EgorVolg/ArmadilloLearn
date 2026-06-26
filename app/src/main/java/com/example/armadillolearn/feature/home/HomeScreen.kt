package com.example.armadillolearn.feature.home


import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable

import androidx.compose.ui.Modifier

@Composable
fun HomeScreen(isEmpty: Boolean = false) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .fillMaxHeight()
    ) {
        if (isEmpty) {
            EmptyScreen()
        } else {
            CardsList()
        }
    }
}