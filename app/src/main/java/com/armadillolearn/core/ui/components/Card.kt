package com.armadillolearn.core.ui.components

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
import com.armadillolearn.R
import com.armadillolearn.core.ui.theme.Cards
import com.armadillolearn.core.ui.theme.Primary
import com.armadillolearn.core.ui.theme.wordCardTranslation
import com.armadillolearn.core.ui.theme.wordCardWord
import com.armadillolearn.data.repository.UserWord
import androidx.compose.ui.platform.LocalContext
import com.armadillolearn.feature.add_word.components.AddWordPopUpView
import com.armadillolearn.feature.add_word.components.ValidationResult

@Composable
fun Card(
    item: UserWord,
    viewModel: AddWordPopUpView,
    showToast: (ValidationResult) -> Unit
) {
    val context = LocalContext.current

    fun deleteWord() {
        viewModel.deleteWordAndReload(context, item)
        showToast(
            ValidationResult(
                isValid = true,
                message = "Word ${item.words[0]} deleted successfully"
            )
        )
    }

    Row(
        modifier = Modifier
            .padding(top = 18.dp)
            .fillMaxWidth()
            .background(Cards, RoundedCornerShape(20.dp)),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
    ) {

        Column(modifier = Modifier.padding(16.dp).fillMaxWidth(0.8f)) {
            Text(
                text = item.words.joinToString(),
                style = MaterialTheme.typography.wordCardWord,
                modifier = Modifier.padding(bottom = 4.dp)
            )
            Text(
                text = item.translations.joinToString(),
                style = MaterialTheme.typography.wordCardTranslation
            )
        }

        IconButton(
            onClick = {
                deleteWord()
            }, modifier = Modifier
                .padding(12.dp)
                .background(
                    Primary.copy(alpha = 0.58f), RoundedCornerShape(4.dp)
                )
        ) {
            Icon(
                modifier = Modifier.size(20.dp),
                painter = painterResource(id = R.drawable.remove_ico),
                contentDescription = "Remove"
            )
        }
    }
}
