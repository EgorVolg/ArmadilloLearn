package com.example.armadillolearn.core.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Icon
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.IconButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.ui.Alignment
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.armadillolearn.R
import com.example.armadillolearn.core.ui.theme.Cards
import com.example.armadillolearn.core.ui.theme.Primary
import com.example.armadillolearn.core.ui.theme.wordCardTranslation
import com.example.armadillolearn.core.ui.theme.wordCardWord

@Composable
fun Card(
    word: String, translation: String, onDelete: () -> Unit
) {
    Row(
        modifier = Modifier
            .padding(top = 18.dp)
            .fillMaxWidth()
            .background(Cards, RoundedCornerShape(20.dp)),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
    ) {

        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = word,
                style = MaterialTheme.typography.wordCardWord,
                modifier = Modifier.padding(bottom = 4.dp)
            )
            Text(text = translation, style = MaterialTheme.typography.wordCardTranslation)
        }

        IconButton(
            onClick = onDelete,
            modifier = Modifier
                .padding(12.dp)
                .background(
                    Primary.copy(alpha = 0.58f),
                    RoundedCornerShape(4.dp)
                )


        ) {
            Icon(
                modifier = Modifier
                    .size(20.dp),
                painter = painterResource(id = R.drawable.remove_ico),
                contentDescription = "Remove"
            )
        }
    }
}
