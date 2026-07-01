package com.example.armadillolearn.feature.add_word

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.armadillolearn.data.repository.Word
import com.example.armadillolearn.data.repository.getWords
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

import com.example.armadillolearn.data.repository.addWord
import com.example.armadillolearn.data.repository.deleteWord

class AddWordPopUpView : ViewModel() {
    private val _allWords = MutableStateFlow<List<Word>>(emptyList())
    val allWords: StateFlow<List<Word>> = _allWords.asStateFlow()
    private val _words = MutableStateFlow<List<Word>>(emptyList())
    val words: StateFlow<List<Word>> = _words.asStateFlow()
    val searchQuery = MutableStateFlow("")
    val selectedFilter = MutableStateFlow("Word")


    fun loadWords(context: Context) {
        viewModelScope.launch {
            val loadedWords = getWords(context)
            _allWords.value = loadedWords
            _words.value = loadedWords
        }
    }

    fun searchWords(query: String, filter: String, context: Context) {
        viewModelScope.launch {
            searchQuery.value = query
            selectedFilter.value = filter
            val allWords = if (_allWords.value.isEmpty()) getWords(context) else _allWords.value

            if (query.isEmpty()) {
                _words.value = allWords
            } else {
                _words.value = allWords.filter { word ->
                    val normalizedQuery = query.replace(" ", "")
                    when (filter) {
                        "Word" -> word.words.any { it.replace(" ", "").contains(normalizedQuery, ignoreCase = true) }
                        "Translation" -> word.translations.any { it.replace(" ", "").contains(normalizedQuery, ignoreCase = true) }
                        else -> word.words.any { it.replace(" ", "").contains(normalizedQuery, ignoreCase = true) }
                    }
                }
            }
        }
    }

    fun addWordAndReload(context: Context, word: Word): Boolean {
        return addWord(context, word).also {
            if (it) {
                loadWords(context)
            }
        }
    }

    fun deleteWordAndReload(context: Context, word: Word) {
        viewModelScope.launch {
            deleteWord(context, word.id)
            loadWords(context)
        }
    }
}