package com.armadillolearn.feature.add_word

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.armadillolearn.data.repository.UserWord
import com.armadillolearn.data.repository.WordFromDictionary
import com.armadillolearn.data.repository.getUserWords
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

import com.armadillolearn.data.repository.addUserWord
import com.armadillolearn.data.repository.deleteUserWord
import com.armadillolearn.data.repository.fetchWordFromApi

val flagsList: List<Pair<String, String>> = listOf(
    "it" to "it",
    "gb" to "en",
    "bg" to "bg",
)

class AddWordPopUpView : ViewModel() {
    private val _allWords = MutableStateFlow<List<UserWord>>(emptyList())
    val allWords: StateFlow<List<UserWord>> = _allWords.asStateFlow()
    private val _words = MutableStateFlow<List<UserWord>>(emptyList())
    val words: StateFlow<List<UserWord>> = _words.asStateFlow()
    val searchQuery = MutableStateFlow("")
    val selectedFilter = MutableStateFlow("Word")

    val wordError = MutableStateFlow(false)
    val translationError = MutableStateFlow(false)
    val hasAttemptedSave = MutableStateFlow(false)
    val flagState = MutableStateFlow("gb")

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
        }
    }

    private var lastFetchTime = 0L
    private val throttleInterval = 300L

    fun chooseLanguage() {
        
    }

    fun fetchFromApi(lang: String, word: String): List<WordFromDictionary> {
        val now = System.currentTimeMillis()
        if (now - lastFetchTime < throttleInterval) {
            return emptyList()
        }
        lastFetchTime = now
        return fetchWordFromApi(lang, word)
    }

    fun validate(word: String, translation: String) {
        wordError.value = validateWord(word)
        translationError.value = validateTranslation(translation)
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

        addWordAndReload(
            context, UserWord(
                words = listOf(wordText), translations = listOf(translationText)
            )
        )

        onSuccess()
        showToast(
            ValidationResult(
                isValid = true, message = "Word saved successfully"
            )
        )
    }
}