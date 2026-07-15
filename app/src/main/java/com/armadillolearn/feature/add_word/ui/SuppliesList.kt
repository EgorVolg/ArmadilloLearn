package com.armadillolearn.feature.add_word.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.armadillolearn.data.repository.Suggestion

@Composable
fun SuppliesList(
    words: List<Suggestion>, onClick: (String) -> Unit
) {
    LazyColumn(
        modifier = Modifier
            .fillMaxWidth()
            .heightIn(max = 200.dp)
            .background(
                MaterialTheme.colorScheme.surface, RoundedCornerShape(bottomStart = 24.dp, bottomEnd = 24.dp)
            )
            .padding(12.dp), verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        if (words.isEmpty()) {
            item {
                Text(
                    text = "No suggestions",
                    color = MaterialTheme.colorScheme.primary.copy(alpha = 0.68f),
                    style = MaterialTheme.typography.titleMedium
                )
            }
        } else {
            items(words) { item ->
                Text(
                    modifier = Modifier.clickable {
                        onClick(item.word)
                    },
                    text = item.word,
                    color = MaterialTheme.colorScheme.primary.copy(alpha = 0.68f),
                    style = MaterialTheme.typography.titleMedium
                )
            }
        }
    }
}
