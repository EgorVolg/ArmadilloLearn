package com.example.armadillolearn.feature.home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.ui.Alignment
import com.example.armadillolearn.core.ui.components.Card
import androidx.compose.material3.Text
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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.material3.MaterialTheme
import androidx.compose.ui.text.style.TextAlign


@Composable
fun CardsList(onShowWindow: () -> Unit, showToast: (ValidationResult) -> Unit) {
    val viewModel: AddWordPopUpView = viewModel()
    val items by viewModel.words.collectAsState()
    val context = LocalContext.current
    val hasSearchResults = items.isNotEmpty()

    Box() {

        Column {
            SearchWord(
                selectedFilter = viewModel.selectedFilter, onSearchChanged = { query, filter ->
                    viewModel.searchWords(query, filter, context)
                })
            if (hasSearchResults) {
                LazyColumn(modifier = Modifier.weight(1f)) {
                    items(items) { item ->
                        Card(item, viewModel = viewModel, showToast)
                    }
                    item { Spacer(modifier = Modifier.height(100.dp)) }
                }
            } else {
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth()
                        .padding(top = 100.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                ) {
                    Text(
                        "Nothing found :(",
                        style = MaterialTheme.typography.titleLarge,
                        textAlign = TextAlign.Center
                    )
                    Spacer(modifier = Modifier.height(100.dp))
                }
            }
        }

        if (hasSearchResults) {
            AddButton(
                onClick = onShowWindow,
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .padding(16.dp)
            )
        }
    }
}
