package com.armadillolearn.feature.add_word.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.armadillolearn.R

@Composable
fun PopUpHeader(
    originalLanguage: Int,
    translationLanguage: Int,
    closeFlagList: () -> Unit,
    swapFlag: () -> Unit
) {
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

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                IconButton(
                    modifier = Modifier
                        .size(24.dp),
                    onClick = swapFlag
                ) {
                    Icon(
                        painterResource(R.drawable.sync),
                        contentDescription = stringResource(R.string.sync),
                        modifier = Modifier
                            .size(24.dp),
                    )
                }

                LanguageSwitcher(
                    closeFlagList = { closeFlagList() },
                    originalLanguage,
                    translationLanguage
                )
            }
        }
    }
}