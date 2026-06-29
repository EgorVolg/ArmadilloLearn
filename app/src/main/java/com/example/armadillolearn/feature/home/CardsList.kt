package com.example.armadillolearn.feature.home

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.ui.Alignment
import com.example.armadillolearn.core.ui.components.Card
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.armadillolearn.core.ui.components.AddButton
import com.example.armadillolearn.core.ui.components.SearchWord
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import com.example.armadillolearn.feature.add_word.AddWordPopUpView
import com.example.armadillolearn.feature.add_word.ValidationResult


@Composable
fun CardsList(onShowWindow: () -> Unit, showToast: (ValidationResult) -> Unit) {
    val viewModel: AddWordPopUpView = viewModel()
    val items by viewModel.words.collectAsState()

    Box() {
        Column {
            SearchWord()
            LazyColumn(modifier = Modifier.weight(1f)) {
                items(items) { item ->
                    Card(item, viewModel = viewModel, showToast)
                }
                item { Spacer(modifier = Modifier.height(100.dp)) }
            }
        }

        AddButton(
            onClick = onShowWindow,
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(16.dp)
        )
    }
}
