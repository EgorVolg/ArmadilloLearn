package com.armadillolearn.feature.add_word.ui

import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectVerticalDragGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp
import androidx.compose.ui.zIndex
import com.armadillolearn.R
import androidx.compose.ui.res.stringResource
import com.armadillolearn.core.ui.theme.Accent
import com.armadillolearn.core.ui.theme.AlphaSpacer
import com.armadillolearn.core.ui.theme.Cards
import com.armadillolearn.core.ui.theme.DebounceDelayMs
import com.armadillolearn.core.ui.theme.DragThreshold
import com.armadillolearn.core.ui.theme.PaddingCardBottom
import com.armadillolearn.core.ui.theme.PaddingCardHorizontal
import com.armadillolearn.core.ui.theme.PaddingCardTop
import com.armadillolearn.core.ui.theme.PaddingFlagDotTop
import com.armadillolearn.core.ui.theme.PaddingFlagListEnd
import com.armadillolearn.core.ui.theme.PaddingFlagListTop
import com.armadillolearn.core.ui.theme.PaddingFlagListVertical
import com.armadillolearn.core.ui.theme.RadiusButton
import com.armadillolearn.core.ui.theme.RadiusFlagDot
import com.armadillolearn.core.ui.theme.RadiusFlagList
import com.armadillolearn.core.ui.theme.RadiusPopup
import com.armadillolearn.core.ui.theme.RadiusSpacer
import com.armadillolearn.core.ui.theme.SizeFlagDot
import com.armadillolearn.core.ui.theme.SizeFlagListWidth
import com.armadillolearn.core.ui.theme.SizeSpacerHeight
import com.armadillolearn.core.ui.theme.SizeSpacerWidth
import com.armadillolearn.core.ui.theme.Text
import com.armadillolearn.data.repository.Suggestion
import com.armadillolearn.data.repository.fetchSuppliesFromApi
import com.armadillolearn.data.repository.fetchTranslateFromApi
import com.armadillolearn.feature.add_word.components.WordsViewModel
import com.armadillolearn.feature.add_word.components.Flags
import com.armadillolearn.feature.add_word.components.ValidationResult
import kotlinx.coroutines.launch
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.distinctUntilChanged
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
    viewModel: WordsViewModel, onShowWindow: () -> Unit, showToast: (ValidationResult) -> Unit
) {
    var offsetY by remember { mutableFloatStateOf(0f) }
    var isWordFocused by remember { mutableStateOf(false) }
    var isTranslationFocused by remember { mutableStateOf(false) }
    val context = LocalContext.current

    val wordError by viewModel.wordError.collectAsState()
    val translationError by viewModel.translationError.collectAsState()

    val flagState by viewModel.flagState.collectAsState()
    val apiLanguage = remember(viewModel.flagState) { mapToApiLanguage(viewModel.flagState.value) }
    val flagId = Flags.entries.find { it.code == flagState }?.iconRes ?: R.drawable.gb
    val showFlagList = remember { mutableStateOf(false) }

    val wordState = rememberTextFieldState()
    val wordVariants = remember { mutableStateOf(emptyList<Suggestion>()) }
    val translationState = rememberTextFieldState()
    val translationVariants = remember { mutableStateOf(emptyList<Suggestion>()) }
    val coroutineScope = rememberCoroutineScope()
    val focusManager = LocalFocusManager.current
    val translationFocusRequester = remember { FocusRequester() }

    val showWordsList = remember { mutableStateOf(false) }
    val showTranslationList = remember { mutableStateOf(false) }

    fun toggleFlagList() {
        showFlagList.value = !showFlagList.value
    }

    fun onFlagSelected(flag: String) {
        viewModel.flagState.value = flag
        val lang = mapToApiLanguage(flag)
        coroutineScope.launch {
            translationVariants.value = if (lang == null) emptyList()
            else fetchTranslateFromApi(
                lang = lang,
                word = wordState.text.toString()
            )
        }
        showFlagList.value = false
    }

    fun onFocusChangeWord(isFocused: Boolean) {
        isWordFocused = isFocused
    }

    fun onFocusChangeTranslation(isFocused: Boolean) {
        isTranslationFocused = isFocused
    }

    fun onWordSelected(word: String) {
        if (isWordFocused) {
            wordState.edit {
                replace(0, length, word)
            }
            showWordsList.value = false
        } else if (isTranslationFocused) {
            translationState.edit {
                if (translationState.text.isNotEmpty()) {
                    append(", $word")
                } else {
                    replace(0, length, word)
                }
            }
        }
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
        snapshotFlow {
            Pair(
                wordState.text.toString(), isWordFocused
            )
        }.collect { (text, focused) ->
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


    LaunchedEffect(Unit) {
        val lang = "ru"
        snapshotFlow { wordState.text.toString() }.map { it.trim() }.distinctUntilChanged()
            .debounce(timeoutMillis = DebounceDelayMs).collectLatest { text ->
                wordVariants.value = try {
                    fetchSuppliesFromApi(lang, text)
                } catch (e: Exception) {
                    emptyList()
                }
            }
    }

    LaunchedEffect(
        apiLanguage
    ) {
        snapshotFlow { wordState.text.toString() }.map { it.trim() }.distinctUntilChanged()
            .debounce(timeoutMillis = DebounceDelayMs).collectLatest { text ->

                translationVariants.value = if (apiLanguage == null) emptyList()
                else try {
                    fetchTranslateFromApi(apiLanguage, text)
                } catch (e: Exception) {
                    emptyList()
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
                .background(Cards, RoundedCornerShape(RadiusPopup))
                .padding(
                    bottom = PaddingCardBottom,
                    top = PaddingCardTop,
                    start = PaddingCardHorizontal,
                    end = PaddingCardHorizontal
                )
                .pointerInput(Unit) {
                    detectVerticalDragGestures(
                        onDragEnd = {
                            if (offsetY > DragThreshold) {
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
                            Text.copy(alpha = AlphaSpacer), RoundedCornerShape(RadiusSpacer)
                        )
                        .width(SizeSpacerWidth)
                        .height(SizeSpacerHeight)
                )
            }

            PopUpHeader(
                flagId = flagId, closeFlagList = { toggleFlagList() })

            WordInput(
                title = stringResource(R.string.word),
                state = wordState,
                showList = showWordsList.value && wordState.text.toString().isNotEmpty(),
                error = wordError,
                onFocusChange = ::onFocusChangeWord,
                wordList = wordVariants.value,
                onWordSelected = ::onWordSelected,
                flag = "ru",
                imeAction = ImeAction.Next,
                onImeAction = {
                    translationFocusRequester.requestFocus()
                }
            )

            WordInput(
                modifier = Modifier.focusRequester(translationFocusRequester),
                title = stringResource(R.string.translation),
                state = translationState,
                showList = isTranslationFocused,
                error = translationError,
                onFocusChange = ::onFocusChangeTranslation,
                wordList = translationVariants.value,
                onWordSelected = ::onWordSelected,
                flag = flagState,
                imeAction = ImeAction.Done,
                onImeAction = {
                    focusManager.clearFocus()
                }
            )

            Button(
                modifier = Modifier.fillMaxWidth(), colors = ButtonDefaults.buttonColors(
                    containerColor = Accent, contentColor = Text,
                ), shape = RoundedCornerShape(RadiusButton), onClick = { saveResult() }) {
                Text(
                    text = stringResource(R.string.save),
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
                    .padding(top = PaddingFlagListTop, end = PaddingFlagListEnd),
                verticalArrangement = Arrangement.spacedBy(5.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                Spacer(
                    modifier = Modifier
                        .padding(top = PaddingFlagDotTop)
                        .size(SizeFlagDot)
                        .background(Accent, RoundedCornerShape(RadiusFlagDot)),
                )
                Column(
                    modifier = Modifier
                        .background(Accent, RoundedCornerShape(RadiusFlagList))
                        .width(SizeFlagListWidth),

                    verticalArrangement = Arrangement.spacedBy(10.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    FlagsList(
                        modifier = Modifier.padding(vertical = PaddingFlagListVertical),
                        onFlagSelected = ::onFlagSelected
                    )
                }
            }
        }
    }
}