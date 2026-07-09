package com.armadillolearn.feature.add_word

import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.armadillolearn.core.ui.theme.ErrorRed
import com.armadillolearn.core.ui.theme.Primary
import com.armadillolearn.core.ui.theme.Text
import androidx.compose.foundation.text.input.TextFieldState
import com.armadillolearn.data.repository.WordFromDictionary
import com.armadillolearn.data.repository.fetchWordFromApi
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.filter
import kotlinx.coroutines.flow.map

private fun mapToApiLanguage(flagCode: String): String? {
    return when (flagCode) {
        "gb" -> "en"
        "it" -> "it"
        "bg" -> "bg" 
        else -> null
    }
}

@Composable
fun WordInput(
    state: TextFieldState,
    isFocused: Boolean,
    language: String,
    showList: Boolean,
    error: Boolean,
    title: String,
    onFocusChange: (Boolean) -> Unit,
) {
    val apiLanguage = remember(language) { mapToApiLanguage(language) }
    val wordList = remember { mutableStateOf(emptyList<WordFromDictionary>()) }

    LaunchedEffect(apiLanguage) {
        snapshotFlow { state.text.toString() }
            .map { it.trim() }
            .distinctUntilChanged()
            .filter { it.length >= 2 }
            .collect { text ->
                val lang = apiLanguage
                if (lang != null) {
                    delay(300L)
                    wordList.value = fetchWordFromApi(lang, text)
                } else {
                    wordList.value = emptyList()
                }
            }
    }

    Column {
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
            Text(
                modifier = Modifier.padding(
                    start = 14.dp, end = 14.dp, top = 12.dp, bottom = 7.dp
                ),
                text = if (error) "Field $title cannot be empty!" else title,
                color = if (error) ErrorRed else Primary.copy(alpha = 0.68f),
                style = MaterialTheme.typography.labelSmall
            )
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
                        text = "Enter the $title",
                        color = Primary.copy(alpha = 0.68f),
                        style = MaterialTheme.typography.titleMedium
                    )
                })
        }

        if (showList && isFocused) {
            SupplyWordsList(word = wordList.value)
        }
    }
}