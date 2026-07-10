package com.armadillolearn.feature.add_word.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.material3.MaterialTheme
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.layout.Box
import com.armadillolearn.core.ui.theme.Accent
import com.armadillolearn.core.ui.theme.Text
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import com.armadillolearn.core.ui.theme.Cards
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.foundation.layout.size
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.Alignment
import androidx.compose.ui.zIndex
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.foundation.gestures.detectVerticalDragGestures
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.snapshotFlow
import androidx.compose.runtime.collectAsState
import com.armadillolearn.R
import com.armadillolearn.data.repository.Suggestion
import com.armadillolearn.data.repository.fetchTranslateFromApi
import com.armadillolearn.feature.add_word.components.AddWordPopUpView
import com.armadillolearn.feature.add_word.components.ValidationResult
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
fun AddWordPopUpScreen(
    viewModel: AddWordPopUpView, onShowWindow: () -> Unit, showToast: (ValidationResult) -> Unit
) {
    var offsetY by remember { mutableFloatStateOf(0f) }
    var isWordFocused by remember { mutableStateOf(false) }
    var isTranslationFocused by remember { mutableStateOf(false) }
    val context = LocalContext.current

    val wordError by viewModel.wordError.collectAsState()
    val translationError by viewModel.translationError.collectAsState()

    val flagState by viewModel.flagState.collectAsState()
    val apiLanguage =
        remember(viewModel.flagState.value) { mapToApiLanguage(viewModel.flagState.value) }
    val flagId = context.resources.getIdentifier(flagState, "drawable", context.packageName)
        .takeIf { it != 0 } ?: R.drawable.gb
    val showFlagList = remember { mutableStateOf(false) }

    val wordState = rememberTextFieldState()
    val translationState = rememberTextFieldState()
    val translationVariants = remember { mutableStateOf(emptyList<Suggestion>()) }

    val showWordsList = remember { mutableStateOf(false) }
    val showTranslationList = remember { mutableStateOf(false) }


    fun closeFlagList() {
        showFlagList.value = !showFlagList.value
    }

    fun onFlagSelected(flag: String) {
        viewModel.flagState.value = flag
        closeFlagList()
    }

    fun onFocusChangeWord(isFocused: Boolean) {
        isWordFocused = isFocused
    }

    fun onFocusChangeTranslation(isFocused: Boolean) {
        isTranslationFocused = isFocused
    }

    fun saveResult() {
        viewModel.save(
            context = context,
            wordText = wordState.text.toString(),
            translationText = translationState.text.toString(),
            onSuccess = { onShowWindow() },
            showToast = showToast
        )
    }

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

    LaunchedEffect(
        apiLanguage
    ) {
        snapshotFlow { wordState.text.toString() }.map { it.trim() }.distinctUntilChanged()
            .filter { it.isNotEmpty() }.collect { i ->
                delay(300L)

                if (apiLanguage != null) {
                    translationVariants.value =
                        fetchTranslateFromApi(apiLanguage, wordState.text.toString())

                } else {
                    translationVariants.value = emptyList()
                }
            }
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
                        }) { change, dragAmount ->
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

            PopUpHeader(
                flagId = flagId, closeFlagList = { closeFlagList() })

            WordInput(
                title = "Word",
                state = wordState,
                showList = false,
                error = wordError,
                isFocused = isWordFocused,
                onFocusChange = ::onFocusChangeWord,
                wordList = emptyList()
            )

            WordInput(
                title = "Translation",
                state = translationState,
                showList = showTranslationList.value && translationState.text.toString().isNotEmpty(),
                error = translationError,
                isFocused = isTranslationFocused,
                onFocusChange = ::onFocusChangeTranslation,
                wordList = translationVariants.value
            )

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
                        onFlagSelected = ::onFlagSelected
                    )
                }
            }
        }
    }
}