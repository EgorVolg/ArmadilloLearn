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
import com.armadillolearn.core.ui.theme.InputBackgroundDark
import com.armadillolearn.core.ui.theme.InputBackgroundLight
import com.armadillolearn.core.ui.theme.InputIconColor
import com.armadillolearn.core.ui.theme.LocalIsDarkTheme
import com.armadillolearn.core.ui.theme.TextDark
import com.armadillolearn.data.repository.Suggestion

@Composable
fun SuppliesList(
    words: List<Suggestion>, onClick: (String) -> Unit
) {
    val isDark = LocalIsDarkTheme.current
    val listBackground = if (isDark) InputBackgroundDark else InputBackgroundLight
    val listTextColor = if (isDark) TextDark else InputIconColor

    LazyColumn(
        modifier = Modifier
            .fillMaxWidth()
            .heightIn(max = 200.dp)
            .background(
                listBackground, RoundedCornerShape(bottomStart = 24.dp, bottomEnd = 24.dp)
            )
            .padding(12.dp), verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        if (words.isEmpty()) {
            item {
                Text(
                    text = "No suggestions",
                    color = listTextColor.copy(alpha = 0.68f),
                    style = MaterialTheme.typography.titleMedium
                )
            }
        } else {
            items(words) { item ->
                Text(
                    modifier = Modifier.clickable {
                        onClick(item.word.replaceFirstChar { it.uppercase() })
                    },
                    text = item.word.replaceFirstChar { it.uppercase() },
                    color = listTextColor,
                    style = MaterialTheme.typography.titleMedium
                )
            }
        }
    }
}
