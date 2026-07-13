package com.armadillolearn.data.repository

import android.util.Log
import com.armadillolearn.data.TranslateApiService
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

suspend fun fetchTranslateFromApi(
    original: String,
    translation: String,
    word: String
): List<Suggestion> {
    return withContext(Dispatchers.IO) {
        try {
            val translations =
                TranslateApiService.fetchTranslationFromApi(original, translation, word)
            Log.d("FetchTranslate", "Translations: $translations")
            if (translations.isNullOrEmpty()) {
                return@withContext emptyList()
            }
            translations.map { Suggestion(it) }
        } catch (e: Exception) {
            emptyList()
        }
    }
}