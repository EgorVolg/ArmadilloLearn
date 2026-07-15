package com.armadillolearn.feature.add_word.components

import android.content.Context
import com.armadillolearn.R
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.armadillolearn.data.repository.UserWord
import com.armadillolearn.data.repository.addUserWord
import com.armadillolearn.data.repository.deleteUserWord
import com.armadillolearn.data.repository.getUserWords
import com.armadillolearn.feature.widgets.WidgetUpdateManager
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class WordsViewModel : ViewModel() {
    private val _allWords = MutableStateFlow<List<UserWord>>(emptyList())
    val allWords: StateFlow<List<UserWord>> = _allWords.asStateFlow()
    private val _words = MutableStateFlow<List<UserWord>>(emptyList())
    val words: StateFlow<List<UserWord>> = _words.asStateFlow()
    val searchQuery = MutableStateFlow("")
    val selectedFilter = MutableStateFlow("Word")
    val wordError = MutableStateFlow(false)
    val translationError = MutableStateFlow(false)
    val hasAttemptedSave = MutableStateFlow(false)
    val originLang = MutableStateFlow("ru")
    val translationLang = MutableStateFlow("en")

    fun loadWords(context: Context) {
        viewModelScope.launch {
            val loadedWords = getUserWords(context)
            _allWords.value = loadedWords
            _words.value = loadedWords
        }
    }

    fun searchWords(query: String, filter: String, context: Context) {
        viewModelScope.launch {
            searchQuery.value = query
            selectedFilter.value = filter
            val allWords = if (_allWords.value.isEmpty()) getUserWords(context) else _allWords.value

            if (query.isEmpty()) {
                _words.value = allWords
            } else {
                _words.value = allWords.filter { word ->
                    val normalizedQuery = query.replace(" ", "")
                    when (filter) {
                        "Word" -> word.words.any {
                            it.replace(" ", "").contains(normalizedQuery, ignoreCase = true)
                        }

                        "Translation" -> word.translations.any {
                            it.replace(" ", "").contains(normalizedQuery, ignoreCase = true)
                        }

                        else -> word.words.any {
                            it.replace(" ", "").contains(normalizedQuery, ignoreCase = true)
                        }
                    }
                }
            }
        }
    }

    fun addWordAndReload(context: Context, word: UserWord): Boolean {
        return addUserWord(context, word).also {
            if (it) {
                loadWords(context)
            }
        }
    }

    fun deleteWordAndReload(context: Context, word: UserWord) {
        viewModelScope.launch {
            deleteUserWord(context, word.id)
            loadWords(context)
            WidgetUpdateManager.updateAllWidgets(context)
        }
    }

    fun validate(word: String, translation: String) {
        wordError.value = hasWordError(word)
        translationError.value = hasTranslationError(translation)
    }

    fun save(
        context: Context,
        wordText: String,
        translationText: String,
        onSuccess: () -> Unit,
        showToast: (ValidationResult) -> Unit
    ) {
        hasAttemptedSave.value = true
        validate(wordText, translationText)
        if (wordError.value || translationError.value) {
            return
        }

        val saved = addWordAndReload(
            context, UserWord(words = listOf(wordText), translations = listOf(translationText))
        )
        if (saved) {
            onSuccess()
            viewModelScope.launch {
                WidgetUpdateManager.updateAllWidgets(context)
            }
            showToast(ValidationResult(true, context.getString(R.string.word_saved_successfully)))
        } else {
            showToast(ValidationResult(false, context.getString(R.string.could_not_save_word)))
        }
    }
}