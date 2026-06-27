package com.example.armadillolearn.feature.home

import com.example.armadillolearn.Word
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.ui.Alignment
import com.example.armadillolearn.core.ui.components.Card
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.armadillolearn.core.ui.components.AddButton
import com.example.armadillolearn.core.ui.components.SearchWord


@Composable
fun CardsList(items: List<Word>, modifier: Modifier = Modifier) {
    Box(modifier = modifier) {
        Column {
            SearchWord()
            LazyColumn(modifier = Modifier.weight(1f)) {
                items(items) { item ->
                    Card(word = item.word, translation = item.translation, onDelete = {})
                }
                item { Spacer(modifier = Modifier.height(100.dp)) }
            }


        }

        AddButton(
            onClick = {},
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(16.dp)
        )
    }
}
