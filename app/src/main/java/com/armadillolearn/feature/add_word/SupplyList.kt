package com.armadillolearn.feature.add_word

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.armadillolearn.core.ui.theme.Primary
import com.armadillolearn.core.ui.theme.Text
import com.armadillolearn.data.repository.WordFromDictionary

@Composable
fun SupplyWordsList(
    word: List<WordFromDictionary>
) {
    LazyColumn(
        modifier = Modifier
            .fillMaxWidth()
            .fillMaxHeight(0.5f)
            .background(
                Text, RoundedCornerShape(bottomStart = 24.dp, bottomEnd = 24.dp)
            )
            .padding(12.dp), verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(word) { item ->
            Text(
                modifier = Modifier.clickable {
                    // TODO: handle word suggestion click
                },
                text = item.word,
                color = Primary.copy(alpha = 0.68f),
                style = MaterialTheme.typography.titleMedium
            )
        }
    }
}
