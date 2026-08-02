package com.armadillolearn.feature.add_word.ui

import android.util.Log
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
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.ui.Alignment
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import com.armadillolearn.R
import com.armadillolearn.core.ui.theme.InputBackgroundDark
import com.armadillolearn.core.ui.theme.InputBackgroundLight
import com.armadillolearn.core.ui.theme.InputIconColor
import com.armadillolearn.core.ui.theme.LocalIsDarkTheme
import com.armadillolearn.core.ui.theme.TextDark
import com.armadillolearn.data.repository.Suggestion
import com.armadillolearn.feature.add_word.components.Flags
import com.armadillolearn.feature.add_word.components.getFlagId
import kotlinx.coroutines.flow.collect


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
    flag: Int,
    imeAction: ImeAction = ImeAction.Next,
    onImeAction: () -> Unit = {}
) {
    val isDark = LocalIsDarkTheme.current
    val inputBackground = if (isDark) InputBackgroundDark else InputBackgroundLight
    val inputTextColor = if (isDark) TextDark else InputIconColor

    fun handleWordSelected(word: String) {
        onWordSelected(word)
    }

    LaunchedEffect(state) {
        snapshotFlow { state.text.toString() }
            .collect { text ->
                if (text.isNotEmpty() && text[0].isLowerCase()) {
                    state.edit {
                        replace(0, 1, text[0].uppercase())
                    }
                }
            }
    }

    Column(modifier = modifier) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .border(
                    if (error) 2.dp else 0.dp, MaterialTheme.colorScheme.error, RoundedCornerShape(
                        topStart = 24.dp,
                        topEnd = 24.dp,
                        bottomStart = if (!showList) 24.dp else 0.dp,
                        bottomEnd = if (!showList) 24.dp else 0.dp
                    )
                )
                .background(
                    inputBackground, RoundedCornerShape(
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
                    painter = painterResource(id = flag),
                    contentDescription = "Arrow down"
                )

                Text(
                    text = if (error) stringResource(
                        R.string.field_cannot_be_empty, title
                    ) else title,
                    color = if (error) MaterialTheme.colorScheme.error else inputTextColor.copy(alpha = 0.68f),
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
                textStyle = MaterialTheme.typography.titleMedium.copy(inputTextColor),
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
                        color = inputTextColor.copy(alpha = 0.68f),
                        style = MaterialTheme.typography.titleMedium
                    )
                },
                keyboardOptions = KeyboardOptions(
                    capitalization = KeyboardCapitalization.Sentences,
                    imeAction = imeAction
                ),
                onKeyboardAction = {
                    onImeAction()
                })
        }

        if (showList) {
            SuppliesList(wordList, onClick = ::handleWordSelected)
        }
    }
}