package com.example.armadillolearn.core.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Text
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.Modifier


import androidx.compose.runtime.Composable
import com.example.armadillolearn.R


@Composable()
fun Header() {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(text = "Мои слова")
        Text(text = "24 карточки")
        Image(
            painter = painterResource(id = R.drawable.ic_launcher_playstore),
            contentDescription = "Cactus"
        )

    }
}