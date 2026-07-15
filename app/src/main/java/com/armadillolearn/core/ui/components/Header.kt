package com.armadillolearn.core.ui.components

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
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.armadillolearn.R

import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material3.MaterialTheme
import com.armadillolearn.core.ui.theme.HeaderSubtextDark
import com.armadillolearn.core.ui.theme.HeaderSubtextLight
import com.armadillolearn.core.ui.theme.LocalIsDarkTheme
import com.armadillolearn.core.ui.theme.PaddingHeaderBottom
import com.armadillolearn.core.ui.theme.SizeHeaderHeight

@Composable
fun Header(onThemeToggle: () -> Unit, cardCount: Int = 0, searchQuery: Boolean) {
    val isDark = LocalIsDarkTheme.current
    val headerSubtextColor = if (isDark) HeaderSubtextDark else HeaderSubtextLight
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .statusBarsPadding()
            .padding(bottom = PaddingHeaderBottom),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(modifier = Modifier.height(SizeHeaderHeight)) {
            if (!searchQuery) {
                Text(
                    color = MaterialTheme.colorScheme.onPrimary,
                    text = stringResource(R.string.my_words), style = MaterialTheme.typography.displayMedium
                )

                if (cardCount > 0) {
                    Text(
                        text = stringResource(R.string.cards_count, cardCount),
                        color = headerSubtextColor,
                        style = MaterialTheme.typography.bodySmall
                    )
                }
            } else {
                Text(
                    text = stringResource(R.string.search), style = MaterialTheme.typography.displayMedium
                )
            }
        }

        if (!searchQuery) {
            Image(
                painter = painterResource(R.drawable.potted_plant),
                contentDescription = stringResource(R.string.toggle_theme),
                modifier = Modifier.clickable { onThemeToggle() })
        } else {
            Text(
                text = stringResource(R.string.found_count, cardCount),
                color = headerSubtextColor,
                style = MaterialTheme.typography.bodySmall
            )
        }
    }
}
