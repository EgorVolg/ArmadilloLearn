package com.example.armadillolearn.feature.home

import com.example.armadillolearn.Word
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import com.example.armadillolearn.core.ui.components.Card
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.armadillolearn.core.ui.components.SearchWord


@Composable
fun CardsList(items: List<Word>) {
    Column() {
        SearchWord()
        LazyColumn(
        ) {
            items(items) { item ->
                Card(word = item.word, translation = item.translation, onDelete = {})
            }
        }
    }
}
