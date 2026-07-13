package com.armadillolearn.feature.add_word.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource

@Composable
fun PopUpHeader(originalLanguage: Int, translationLanguage: Int, closeFlagList: () -> Unit) {
    Column {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = stringResource(com.armadillolearn.R.string.add_word),
                style = MaterialTheme.typography.headlineLarge
            )

            LanguageSwitcher(
                closeFlagList = { closeFlagList() },
                originalLanguage,
                translationLanguage
            )
        }
    }
}