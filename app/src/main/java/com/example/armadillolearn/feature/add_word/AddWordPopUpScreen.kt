package com.example.armadillolearn.feature.add_word

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.material3.MaterialTheme
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.layout.Box
import com.example.armadillolearn.core.ui.theme.Accent
import com.example.armadillolearn.core.ui.theme.Text
import androidx.compose.material3.OutlinedTextField
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.width
import androidx.compose.ui.graphics.Color
import com.example.armadillolearn.core.ui.theme.Cards
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.foundation.layout.PaddingValues
import com.example.armadillolearn.core.ui.theme.Primary
import androidx.compose.ui.res.painterResource
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.size
import com.example.armadillolearn.data.repository.UserWord
import androidx.compose.ui.platform.LocalContext
import androidx.compose.material3.Icon
import androidx.compose.ui.Alignment
import androidx.compose.ui.draw.clip
import androidx.compose.ui.zIndex
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.foundation.gestures.detectVerticalDragGestures
import com.example.armadillolearn.R
import com.example.armadillolearn.core.ui.theme.ErrorRed


@Composable
fun AddWordPopUpScreen(
    viewModel: AddWordPopUpView, onShowWindow: () -> Unit, showToast: (ValidationResult) -> Unit
) {
    val context = LocalContext.current
    val wordState = rememberTextFieldState()
    val translationState = rememberTextFieldState()

    var offsetY by remember { mutableFloatStateOf(0f) }
    var hasAttemptedSave by remember { mutableStateOf(false) }
    var wordError by remember { mutableStateOf(false) }
    var translationError by remember { mutableStateOf(false) }
    val flagState = remember { mutableStateOf("gb") }
    val showFlagList = remember { mutableStateOf(false) }
    val flagId = context.resources.getIdentifier(flagState.value, "drawable", context.packageName)
        .takeIf { it != 0 } ?: R.drawable.gb
    val showWordsList = remember { mutableStateOf(false) }
    val showTranslationList = remember { mutableStateOf(false) }
    var isWordFocused by remember { mutableStateOf(false) }
    var isTranslationFocused by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        snapshotFlow { Pair(wordState.text.toString(), isWordFocused) }.collect { (text, focused) ->
            showWordsList.value = text.isNotEmpty() && focused
        }
    }

    LaunchedEffect(Unit) {
        snapshotFlow {
            Pair(
                translationState.text.toString(), isTranslationFocused
            )
        }.collect { (text, focused) ->
            showTranslationList.value = text.isNotEmpty() && focused
        }
    }

    fun closeFlagList() {
        showFlagList.value = !showFlagList.value
    }

    fun validate() {
        wordError = validateWord(wordState.text.toString())
        translationError = validateTranslation(translationState.text.toString())
    }

    fun saveResult() {
        hasAttemptedSave = true
        validate()
        if (wordError || translationError) {
            return
        }
        val wordText = wordState.text.toString()
        val translationText = translationState.text.toString()

        viewModel.addWordAndReload(
            context, UserWord(
                words = listOf(wordText), translations = listOf(translationText)
            )
        )

        onShowWindow()
        showToast(
            ValidationResult(
                isValid = true, message = "Word saved successfully"
            )
        )
    }

    fun onFlagSelected(flag: String) {
        flagState.value = flag
        closeFlagList()
    }

    Box(
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier
                .graphicsLayer {
                    translationY = offsetY.coerceAtLeast(0f)
                }
                .background(Cards, RoundedCornerShape(30.dp))
                .padding(
                    bottom = 24.dp, top = 18.dp, start = 18.dp, end = 18.dp
                )
                .pointerInput(Unit) {
                    detectVerticalDragGestures(
                        onDragEnd = {
                            if (offsetY > 100f) {
                                onShowWindow()
                            } else {
                                offsetY = 0f
                            }
                        }
                    ) { change, dragAmount ->
                        change.consume()
                        offsetY = (offsetY + dragAmount).coerceAtLeast(0f)
                    }
                },
            verticalArrangement = Arrangement.spacedBy(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally

        ) {
            Box(
                modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.Center
            ) {
                Spacer(
                    modifier = Modifier
                        .background(
                            Text.copy(alpha = 0.34f), RoundedCornerShape(30.dp)
                        )
                        .width(48.dp)
                        .height(5.dp)
                )
            }

            Column(

            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = "Add word", style = MaterialTheme.typography.headlineLarge
                    )

                    Box(
                        modifier = Modifier
                            .width(50.dp)
                            .height(30.dp)
                            .clip(RoundedCornerShape(18.dp))
                            .clickable() { closeFlagList() }
                            .background(Accent), contentAlignment = Alignment.Center) {

                        Icon(
                            modifier = Modifier
                                .size(24.dp)
                                .offset(x = 8.dp)
                                .clip(RoundedCornerShape(100.dp)),
                            painter = painterResource(id = R.drawable.ru),
                            contentDescription = "Flag",
                            tint = Color.Unspecified
                        )

                        Icon(
                            modifier = Modifier
                                .size(24.dp)
                                .offset(x = (-8).dp)
                                .clip(RoundedCornerShape(100.dp)),
                            painter = painterResource(id = flagId),
                            contentDescription = "Flag",
                            tint = Color.Unspecified
                        )
                    }
                }
            }

            Column {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .border(
                            if (wordError) 2.dp else 0.dp, ErrorRed, RoundedCornerShape(
                                topStart = 24.dp,
                                topEnd = 24.dp,
                                bottomStart = if (!showWordsList.value) 24.dp else 0.dp,
                                bottomEnd = if (!showWordsList.value) 24.dp else 0.dp
                            )
                        )
                        .background(
                            Text, RoundedCornerShape(
                                topStart = 24.dp,
                                topEnd = 24.dp,
                                bottomStart = if (!showWordsList.value) 24.dp else 0.dp,
                                bottomEnd = if (!showWordsList.value) 24.dp else 0.dp
                            )
                        ),
                    verticalArrangement = Arrangement.spacedBy(0.dp),
                ) {
                    Text(
                        modifier = Modifier.padding(
                            start = 14.dp, end = 14.dp, top = 12.dp, bottom = 7.dp
                        ),
                        text = if (wordError) "Field Word cannot be empty!" else "Word",
                        color = if (wordError) ErrorRed else Primary.copy(alpha = 0.68f),
                        style = MaterialTheme.typography.labelSmall
                    )
                    OutlinedTextField(
                        modifier = Modifier
                            .padding(start = 14.dp, end = 14.dp, bottom = 12.dp)
                            .heightIn(min = 36.dp)
                            .onFocusChanged { focusState ->
                                isWordFocused = focusState.isFocused
                            },
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedContainerColor = Color.Transparent,
                            unfocusedContainerColor = Color.Transparent,
                            focusedBorderColor = Color.Transparent,
                            unfocusedBorderColor = Color.Transparent,
                        ),
                        textStyle = MaterialTheme.typography.titleMedium.copy(Primary),
                        state = wordState,
                        shape = RoundedCornerShape(
                            topStart = 0.dp,
                            topEnd = 0.dp,
                            bottomStart = if (!showWordsList.value) 24.dp else 0.dp,
                            bottomEnd = if (!showWordsList.value) 24.dp else 0.dp
                        ),
                        contentPadding = PaddingValues(start = 0.dp),
                        placeholder = {
                            Text(
                                text = "Enter the word",
                                color = Primary.copy(alpha = 0.68f),
                                style = MaterialTheme.typography.titleMedium
                            )
                        })
                }

                if (showWordsList.value && isWordFocused) {
                    LazyColumn(
                        modifier = Modifier
                            .fillMaxWidth()
                            .fillMaxHeight(0.5f)
                            .background(
                                Text, RoundedCornerShape(bottomStart = 24.dp, bottomEnd = 24.dp)
                            )
                            .padding(12.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        items(50) { index ->
                            Text(
                                modifier = Modifier.clickable {
                                    // TODO: handle word suggestion click
                                },
                                text = "Enter the word",
                                color = Primary.copy(alpha = 0.68f),
                                style = MaterialTheme.typography.titleMedium
                            )
                        }
                    }
                }
            }

            Column {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .border(
                            if (wordError) 2.dp else 0.dp, ErrorRed, RoundedCornerShape(
                                topStart = 24.dp,
                                topEnd = 24.dp,
                                bottomStart = if (!showTranslationList.value) 24.dp else 0.dp,
                                bottomEnd = if (!showTranslationList.value) 24.dp else 0.dp
                            )
                        )
                        .background(
                            Text, RoundedCornerShape(
                                topStart = 24.dp,
                                topEnd = 24.dp,
                                bottomStart = if (!showTranslationList.value) 24.dp else 0.dp,
                                bottomEnd = if (!showTranslationList.value) 24.dp else 0.dp
                            )
                        ),
                    verticalArrangement = Arrangement.spacedBy(0.dp),
                ) {
                    Row() {
                        Text(
                            modifier = Modifier.padding(
                                start = 14.dp, end = 14.dp, top = 12.dp, bottom = 7.dp
                            ),
                            text = if (translationError) "Field Translation cannot be empty!" else "Translation",
                            color = if (translationError) ErrorRed else Primary.copy(alpha = 0.68f),
                            style = MaterialTheme.typography.labelSmall
                        )
                    }
                    OutlinedTextField(
                        modifier = Modifier
                            .padding(start = 14.dp, end = 14.dp, bottom = 12.dp)
                            .heightIn(min = 36.dp)
                            .onFocusChanged { focusState ->
                                isTranslationFocused = focusState.isFocused
                            },
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedContainerColor = Color.Transparent,
                            unfocusedContainerColor = Color.Transparent,
                            focusedBorderColor = Color.Transparent,
                            unfocusedBorderColor = Color.Transparent,
                        ),
                        textStyle = MaterialTheme.typography.titleMedium.copy(Primary),
                        state = translationState,
                        shape = RoundedCornerShape(
                            topStart = 0.dp,
                            topEnd = 0.dp,
                            bottomStart = if (!showTranslationList.value) 24.dp else 0.dp,
                            bottomEnd = if (!showTranslationList.value) 24.dp else 0.dp
                        ),
                        contentPadding = PaddingValues(start = 0.dp),
                        placeholder = {
                            Text(
                                text = "Enter the translation",
                                color = Primary.copy(alpha = 0.68f),
                                style = MaterialTheme.typography.titleMedium
                            )
                        })
                }

                if (showTranslationList.value && isTranslationFocused) {
                    LazyColumn(
                        modifier = Modifier
                            .fillMaxWidth()
                            .fillMaxHeight(0.5f)
                            .background(
                                Text, RoundedCornerShape(bottomStart = 24.dp, bottomEnd = 24.dp)
                            )
                            .padding(12.dp), verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        items(50) { index ->
                            Text(
                                modifier = Modifier.clickable {
                                    // TODO: handle translation suggestion click
                                },
                                text = "Enter the translation",
                                color = Primary.copy(alpha = 0.68f),
                                style = MaterialTheme.typography.titleMedium
                            )
                        }

                    }
                }
            }

            Button(
                modifier = Modifier.fillMaxWidth(), colors = ButtonDefaults.buttonColors(
                    containerColor = Accent, contentColor = Text,
                ), shape = RoundedCornerShape(18.dp), onClick = { saveResult() }) {
                Text(
                    text = "Save",
                    modifier = Modifier.padding(vertical = 7.dp),
                    style = MaterialTheme.typography.labelLarge
                )

            }
        }

        if (showFlagList.value) {
            Column(
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .zIndex(1f)
                    .padding(top = 65.dp, end = 18.dp),
                verticalArrangement = Arrangement.spacedBy(5.dp),
                horizontalAlignment = Alignment.CenterHorizontally,

                ) {
                Spacer(
                    modifier = Modifier
                        .padding(top = 8.dp)
                        .size(10.dp)
                        .background(Accent, RoundedCornerShape(100.dp)),
                )
                Column(
                    modifier = Modifier
                        .background(Accent, RoundedCornerShape(15.dp))
                        .width(50.dp),

                    verticalArrangement = Arrangement.spacedBy(10.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    FlagsList(
                        modifier = Modifier.padding(vertical = 10.dp),
                        flags = flagsList,
                        onFlagSelected = ::onFlagSelected
                    )
                }
            }
        }
    }
}