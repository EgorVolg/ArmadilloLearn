package com.armadillolearn.feature.add_word.ui

import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.runtime.derivedStateOf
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
import com.armadillolearn.core.ui.theme.AlphaSpacer
import com.armadillolearn.core.ui.theme.DebounceDelayMs
import com.armadillolearn.core.ui.theme.DragThreshold
import com.armadillolearn.core.ui.theme.InputBackgroundDark
import com.armadillolearn.core.ui.theme.InputBackgroundLight
import com.armadillolearn.core.ui.theme.LocalIsDarkTheme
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
import com.armadillolearn.data.repository.Suggestion
import com.armadillolearn.data.repository.fetchSuppliesFromApi
import com.armadillolearn.data.repository.fetchTranslateFromApi
import com.armadillolearn.feature.add_word.components.WordsViewModel
import com.armadillolearn.feature.add_word.components.ValidationResult
import com.armadillolearn.feature.add_word.components.getFlagId
import kotlinx.coroutines.launch
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.map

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

    val originalLanguage = remember { mutableStateOf(viewModel.originLang.value) }
    val translationLanguage = remember { mutableStateOf(viewModel.translationLang.value) }

    val originalFlagId by remember { derivedStateOf { getFlagId(originalLanguage.value) } }
    val translationFlagId by remember { derivedStateOf { getFlagId(translationLanguage.value) } }

    val showFlagList = remember { mutableStateOf(false) }
    val wordState = rememberTextFieldState()
    val wordVariants = remember { mutableStateOf(emptyList<Suggestion>()) }
    val translationState = rememberTextFieldState()
    val translationVariants = remember { mutableStateOf(emptyList<Suggestion>()) }
    val coroutineScope = rememberCoroutineScope()
    val focusManager = LocalFocusManager.current
    val translationFocusRequester = remember { FocusRequester() }
    val showWordsList = remember { mutableStateOf(false) }
    var isSwap by remember { mutableStateOf(false) }

    val showTranslationList = isTranslationFocused && translationVariants.value.isNotEmpty()
    val showOriginList = isWordFocused && wordVariants.value.isNotEmpty()

    fun toggleFlagList() {
        showFlagList.value = !showFlagList.value

    }

    fun swapFlag() {
        isSwap = !isSwap
        val tempLang = originalLanguage.value
        originalLanguage.value = translationLanguage.value
        translationLanguage.value = tempLang

        val tempWordState = wordState.text
        wordState.edit {
            replace(0, length, translationState.text.toString())
        }
        translationState.edit {
            replace(0, length, tempWordState.toString())
        }

        val tempVariants = wordVariants.value
        wordVariants.value = translationVariants.value
        translationVariants.value = tempVariants
    }

    fun onFlagSelected(flag: String) {
        translationLanguage.value = flag
        originalLanguage.value = "ru"

        coroutineScope.launch {
            val word = wordState.text.toString()
            if (word.isNotEmpty()) {
                translationVariants.value = fetchTranslateFromApi(
                    originalLanguage.value, translationLanguage.value, word = word
                )
            }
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
        val isOriginalRussian = originalLanguage.value == "ru"
        val wordToSave =
            if (isOriginalRussian) wordState.text.toString() else translationState.text.toString()
        val translationToSave =
            if (isOriginalRussian) translationState.text.toString() else wordState.text.toString()

        viewModel.save(
            context = context,
            wordText = wordToSave,
            translationText = translationToSave,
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

    LaunchedEffect(originalLanguage.value, translationLanguage.value) {
        snapshotFlow {
            val word = wordState.text.toString().trim()
            val translation = translationState.text.toString().trim()
            // Если заполнено поле word — используем его как источник
            // Иначе если заполнено translation — используем его как источник
            if (word.isNotEmpty()) {
                word to true
            } else if (translation.isNotEmpty()) {
                translation to false
            } else {
                "" to true
            }
        }.distinctUntilChanged()
            .debounce(timeoutMillis = DebounceDelayMs)
            .collectLatest { (text, wordIsSource) ->
                if (text.isEmpty()) return@collectLatest

                if (wordIsSource) {
                    wordVariants.value = try {
                        fetchSuppliesFromApi(originalLanguage.value, text)
                    } catch (e: Exception) {
                        emptyList()
                    }
                    translationVariants.value = try {
                        fetchTranslateFromApi(
                            original = originalLanguage.value,
                            translation = translationLanguage.value,
                            word = text
                        )
                    } catch (e: Exception) {
                        emptyList()
                    }
                } else {
                    wordVariants.value = try {
                        fetchTranslateFromApi(
                            original = translationLanguage.value,
                            translation = originalLanguage.value,
                            word = text
                        )
                    } catch (e: Exception) {
                        emptyList()
                    }
                    translationVariants.value = try {
                        fetchSuppliesFromApi(translationLanguage.value, text)
                    } catch (e: Exception) {
                        emptyList()
                    }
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
                .background(
                    MaterialTheme.colorScheme.surfaceVariant,
                    RoundedCornerShape(RadiusPopup)
                )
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
                            MaterialTheme.colorScheme.onBackground.copy(alpha = AlphaSpacer),
                            RoundedCornerShape(RadiusSpacer)
                        )
                        .width(SizeSpacerWidth)
                        .height(SizeSpacerHeight)
                )
            }

            PopUpHeader(
                originalFlagId,
                translationFlagId,
                closeFlagList = { toggleFlagList() },
                swapFlag = ::swapFlag
            )


            WordInput(
                title = stringResource(R.string.word),
                state = wordState,
                showList = showOriginList,
                error = wordError,
                onFocusChange = ::onFocusChangeWord,
                wordList = wordVariants.value,
                onWordSelected = ::onWordSelected,
                flag = originalFlagId,
                imeAction = ImeAction.Next,
                onImeAction = {
                    translationFocusRequester.requestFocus()
                })

            WordInput(
                modifier = Modifier.focusRequester(translationFocusRequester),
                title = stringResource(R.string.translation),
                state = translationState,
                showList = showTranslationList,
                error = translationError,
                onFocusChange = ::onFocusChangeTranslation,
                wordList = translationVariants.value,
                onWordSelected = ::onWordSelected,
                flag = translationFlagId,
                imeAction = ImeAction.Done,
                onImeAction = {
                    focusManager.clearFocus()
                })

            Button(
                modifier = Modifier.fillMaxWidth(), colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.errorContainer,
                    contentColor = MaterialTheme.colorScheme.onBackground,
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
                        .background(
                            MaterialTheme.colorScheme.errorContainer,
                            RoundedCornerShape(RadiusFlagDot)
                        ),
                )
                val isDarkFlag = LocalIsDarkTheme.current
                val flagListBackground =
                    if (isDarkFlag) InputBackgroundDark else InputBackgroundLight

                Column(
                    modifier = Modifier
                        .background(flagListBackground, RoundedCornerShape(RadiusFlagList))
                        .border(1.dp, MaterialTheme.colorScheme.outline, RoundedCornerShape(RadiusFlagList))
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