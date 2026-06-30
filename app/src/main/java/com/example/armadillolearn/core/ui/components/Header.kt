package com.example.armadillolearn.core.ui.components

import android.content.Context
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.Alignment
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.armadillolearn.R

import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material3.MaterialTheme

@Composable
fun Header(onThemeToggle: () -> Unit, cardCount: Int = 0) {

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .statusBarsPadding()
                .padding(bottom = 24.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.height(55.dp)) {
                Text(
                    text = "Мои слова",
                    style = MaterialTheme.typography.displayMedium
                )

                if (cardCount > 0) {
                    Text(
                        text = "$cardCount карточек",
                        style = MaterialTheme.typography.bodySmall
                    )
                }

            }

            Image(
                painter = painterResource(R.drawable.potted_plant),
                contentDescription = "Toggle theme",
                modifier = Modifier.clickable { onThemeToggle() }
            )
        }
}
