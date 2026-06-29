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
    private val _words = MutableStateFlow<List<Word>>(emptyList())
    val words: StateFlow<List<Word>> = _words.asStateFlow()

    fun loadWords(context: Context) {
        viewModelScope.launch {
            _words.value = getWords(context)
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