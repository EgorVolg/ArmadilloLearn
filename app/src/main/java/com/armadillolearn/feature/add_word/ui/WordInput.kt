package com.armadillolearn.feature.add_word.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable 
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp
import com.armadillolearn.core.ui.theme.ErrorRed
import com.armadillolearn.core.ui.theme.Primary
import com.armadillolearn.core.ui.theme.Text
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.ui.Alignment
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import com.armadillolearn.R
import com.armadillolearn.data.repository.Suggestion
import com.armadillolearn.feature.add_word.components.Flags


@Composable
fun WordInput(
    modifier: Modifier = Modifier,
    state: TextFieldState,
    showList: Boolean,
    error: Boolean,
    title: String,
    onFocusChange: (Boolean) -> Unit,
    wordList: List<Suggestion>,
    onWordSelected: (String) -> Unit,
    flag: String,
    imeAction: ImeAction = ImeAction.Next,
    onImeAction: () -> Unit = {}
) {
    fun handleWordSelected(word: String) {
        onWordSelected(word)
    }

    val flagIconRes = Flags.entries.find { it.code == flag }?.iconRes ?: R.drawable.ru

    Column(modifier = modifier) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .border(
                    if (error) 2.dp else 0.dp, ErrorRed, RoundedCornerShape(
                        topStart = 24.dp,
                        topEnd = 24.dp,
                        bottomStart = if (!showList) 24.dp else 0.dp,
                        bottomEnd = if (!showList) 24.dp else 0.dp
                    )
                )
                .background(
                    Text, RoundedCornerShape(
                        topStart = 24.dp,
                        topEnd = 24.dp,
                        bottomStart = if (!showList) 24.dp else 0.dp,
                        bottomEnd = if (!showList) 24.dp else 0.dp
                    )
                ),
            verticalArrangement = Arrangement.spacedBy(0.dp),
        ) {
            Row(
                modifier = Modifier.padding(
                    start = 14.dp, end = 14.dp, top = 12.dp, bottom = 7.dp
                ),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(4.dp)
            ) {

                Image(
                    modifier = Modifier.height(10.dp),
                    painter = painterResource(id = flagIconRes),
                    contentDescription = "Arrow down"
                )

                Text(
                    text = if (error) stringResource(
                        R.string.field_cannot_be_empty, title
                    ) else title,
                    color = if (error) ErrorRed else Primary.copy(alpha = 0.68f),
                    style = MaterialTheme.typography.labelSmall
                )

            }
            OutlinedTextField(
                modifier = Modifier
                    .padding(start = 14.dp, end = 14.dp, bottom = 12.dp)
                    .heightIn(min = 36.dp)
                    .onFocusChanged {
                        onFocusChange(it.isFocused)
                    },
                colors = OutlinedTextFieldDefaults.colors(
                    focusedContainerColor = Color.Transparent,
                    unfocusedContainerColor = Color.Transparent,
                    focusedBorderColor = Color.Transparent,
                    unfocusedBorderColor = Color.Transparent,
                ),
                textStyle = MaterialTheme.typography.titleMedium.copy(Primary),
                state = state,
                shape = RoundedCornerShape(
                    topStart = 0.dp,
                    topEnd = 0.dp,
                    bottomStart = if (!showList) 24.dp else 0.dp,
                    bottomEnd = if (!showList) 24.dp else 0.dp
                ),
                contentPadding = PaddingValues(start = 0.dp),
                placeholder = {
                    Text(
                        text = stringResource(R.string.enter_the, title),
                        color = Primary.copy(alpha = 0.68f),
                        style = MaterialTheme.typography.titleMedium
                    )
                },
                keyboardOptions = KeyboardOptions(imeAction = imeAction),
                onKeyboardAction = {
                    onImeAction()
                })
        }

        if (showList) {
            SuppliesList(wordList, onClick = ::handleWordSelected)
        }
    }
}