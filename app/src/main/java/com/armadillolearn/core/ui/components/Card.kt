package com.armadillolearn.core.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.armadillolearn.R
import com.armadillolearn.core.ui.theme.CardTextDark
import com.armadillolearn.core.ui.theme.CardTextLight
import com.armadillolearn.core.ui.theme.LocalIsDarkTheme
import com.armadillolearn.core.ui.theme.PaddingCardTop
import com.armadillolearn.core.ui.theme.PaddingCardInner
import com.armadillolearn.core.ui.theme.PaddingIconButton
import com.armadillolearn.core.ui.theme.RadiusCard
import com.armadillolearn.core.ui.theme.RadiusIconButton
import com.armadillolearn.core.ui.theme.SizeIconButton
import com.armadillolearn.core.ui.theme.wordCardTranslation
import com.armadillolearn.core.ui.theme.wordCardWord
import com.armadillolearn.data.repository.UserWord
import androidx.compose.ui.platform.LocalContext
import com.armadillolearn.feature.add_word.components.WordsViewModel
import com.armadillolearn.feature.add_word.components.ValidationResult

@Composable
fun Card(
    item: UserWord,
    viewModel: WordsViewModel,
    showToast: (ValidationResult) -> Unit
) {
    val context = LocalContext.current
    val deleteMessage = stringResource(R.string.word_deleted_successfully, item.words[0])

    fun deleteWord() {
        viewModel.deleteWordAndReload(context, item)
        showToast(
            ValidationResult(
                isValid = true,
                message = deleteMessage
            )
        )
    }

    val isDark = LocalIsDarkTheme.current
    val cardTextColor = if (isDark) CardTextDark else MaterialTheme.colorScheme.onPrimary

    Row(
        modifier = Modifier
            .padding(top = PaddingCardTop)
            .fillMaxWidth()
            .border(1.dp, MaterialTheme.colorScheme.primary, RoundedCornerShape(RadiusCard))
            .background(MaterialTheme.colorScheme.surfaceVariant, RoundedCornerShape(RadiusCard)),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {

        Column(
            modifier = Modifier
                .padding(horizontal = PaddingCardInner, vertical = 19.dp)
                .fillMaxWidth(0.5f)
        ) {
            Text(
                text = item.words.joinToString(),
                style = MaterialTheme.typography.wordCardWord,
                color = cardTextColor,
                modifier = Modifier.padding(bottom = 4.dp)
            )
            Text(
                text = item.translations.joinToString(),
                color = MaterialTheme.colorScheme.onSurface,
                style = MaterialTheme.typography.wordCardTranslation
            )
        }

        IconButton(
            onClick = {
                deleteWord()
            }, modifier = Modifier
                .padding(PaddingIconButton)
                .background(
                    Color(0xFFF0A06C).copy(alpha = 0.16f),
                    RoundedCornerShape(RadiusIconButton)
                )
        ) {
            Icon(
                modifier = Modifier.size(SizeIconButton),
                painter = painterResource(id = R.drawable.remove_ico),
                contentDescription = stringResource(R.string.remove)
            )
        }
    }
}