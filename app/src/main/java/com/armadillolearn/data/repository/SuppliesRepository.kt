package com.armadillolearn.data.repository

import android.util.Log
import com.armadillolearn.data.SuppliesApiService
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

suspend fun fetchSuppliesFromApi(lang: String, word: String): List<Suggestion> {
    return withContext(Dispatchers.IO) {
        try {
            Log.d("SuppliesRepository", "Fetching supplies: lang=$lang, word=$word")
            val supplies = SuppliesApiService.fetchSuppliesFromApi(lang, word)
            Log.d("SuppliesRepository", "Supplies result: $supplies")
            if (supplies == null) {
                Log.d("SuppliesRepository", "Supplies is null, returning empty")
                return@withContext emptyList()
            }
            listOf(Suggestion(supplies))
        } catch (e: Exception) {
            Log.e("SuppliesRepository", "Error fetching supplies from API", e)
            emptyList()
        }
    }
}