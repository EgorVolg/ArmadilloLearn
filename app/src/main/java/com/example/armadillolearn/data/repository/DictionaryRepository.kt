package com.example.armadillolearn.data.repository

import android.util.Log
import com.example.armadillolearn.data.DictionaryApiService
import org.json.JSONArray
import org.json.JSONObject

data class WordFromDictionary(
    val word: String,
    val wordType: String,
    val definition: String
)

private fun JSONArray.toList(): List<JSONObject> =
    (0 until length()).map { getJSONObject(it) }

fun fetchWordFromApi(lang: String, word: String): List<WordFromDictionary> {
    return try {
        val json = DictionaryApiService.fetchWord(lang, word) ?: return emptyList()
        JSONArray(json).toList().flatMap { entry ->
            val wordText = entry.getString("word")
            entry.getJSONArray("meanings").toList().flatMap { meaning ->
                val partOfSpeech = meaning.getString("partOfSpeech")
                meaning.getJSONArray("definitions").toList().map { def ->
                    WordFromDictionary(
                        word = wordText,
                        wordType = partOfSpeech,
                        definition = def.getString("definition")
                    )
                }
            }
        }
    } catch (e: Exception) {
        Log.e("DictionaryRepository", "Error fetching word from API", e)
        emptyList()
    }
}
