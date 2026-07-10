package com.armadillolearn.data.repository

import com.armadillolearn.data.TranslateApiService
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

suspend fun fetchTranslateFromApi(lang: String, word: String): List<Suggestion> {
    return withContext(Dispatchers.IO) {
        try {
            val translations = TranslateApiService.fetchTranslationFromApi(lang, word)
            if (translations.isNullOrEmpty()) {
                return@withContext emptyList()
            }
            translations.map { Suggestion(it) }
        } catch (e: Exception) {
            emptyList()
        }
    }
}