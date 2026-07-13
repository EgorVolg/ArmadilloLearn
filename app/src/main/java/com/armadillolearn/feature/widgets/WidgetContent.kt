package com.armadillolearn.feature.widgets

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.glance.GlanceModifier
import androidx.glance.ImageProvider
import androidx.glance.appwidget.cornerRadius
import androidx.glance.background
import androidx.glance.layout.Alignment
import androidx.glance.layout.Column
import androidx.glance.layout.Row
import androidx.glance.layout.fillMaxHeight
import androidx.glance.layout.fillMaxWidth
import androidx.glance.layout.padding
import androidx.glance.text.FontWeight
import androidx.glance.text.Text
import androidx.glance.text.TextStyle
import androidx.glance.unit.ColorProvider
import com.armadillolearn.R
import com.armadillolearn.data.repository.UserWord

@Composable
fun WidgetContent(words: List<UserWord> = emptyList()) {
    Column(
        modifier = GlanceModifier.fillMaxWidth().fillMaxHeight()
            .background(ImageProvider(R.drawable.ic_launcher_playstore))
            .background(ColorProvider(Color.White.copy(alpha = 0.25f)))
            .cornerRadius(24.dp)
            .padding(12.dp)
    ) {
        if (words.isEmpty()) {
            Text(
                text = "No words yet",
                style = TextStyle(
                    color = ColorProvider(Color.Black),
                    fontSize = 14.sp
                ),
                modifier = GlanceModifier.padding(8.dp)
            )
        } else {
            Column(
                modifier = GlanceModifier.fillMaxWidth().fillMaxHeight()
            ) {
                words.forEach { word ->
                    WordCardGlance(word = word)
                }
            }
        }
    }
}

@Composable
private fun WordCardGlance(word: UserWord) {
    Row(
        modifier = GlanceModifier
            .fillMaxWidth()
            .padding(vertical = 4.dp)
            .background(
                ColorProvider(Color.White.copy(alpha = 0.7f))
            )
            .cornerRadius(12.dp)
            .padding(horizontal = 8.dp, vertical = 6.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(
            modifier = GlanceModifier.defaultWeight()
        ) {
            Text(
                text = word.words.joinToString(),
                style = TextStyle(
                    color = ColorProvider(Color.Black),
                    fontWeight = FontWeight.Bold,
                    fontSize = 13.sp
                )
            )
            Text(
                text = word.translations.joinToString(),
                style = TextStyle(
                    color = ColorProvider(Color.DarkGray),
                    fontSize = 11.sp
                )
            )
        }
    }
}