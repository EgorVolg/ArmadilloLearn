package com.example.armadillolearn.data.repository

import android.content.Context
import android.util.Log
import org.json.JSONArray
import org.json.JSONObject
import java.io.File

data class Word(
    val id: String = java.util.UUID.randomUUID().toString(),
    val words: List<String>,
    val translations: List<String>,
    val createdAt: Long = System.currentTimeMillis()
)

private const val WORDS_FILE_NAME = "words.json"

private fun loadWordsFromFile(context: Context): List<Word> {
    return try {
        val file = File(context.filesDir, WORDS_FILE_NAME)
        if (!file.exists()) return emptyList()

        val jsonString = file.readText()
        val jsonArray = JSONArray(jsonString)

        (0 until jsonArray.length()).map { index ->
            val jsonObject = jsonArray.getJSONObject(index)
            Word(
                id = jsonObject.getString("id"),
                words = jsonObject.getJSONArray("words").let { arr ->
                    (0 until arr.length()).map { arr.getString(it) }
                },
                translations = jsonObject.getJSONArray("translations").let { arr ->
                    (0 until arr.length()).map { arr.getString(it) }
                },
                createdAt = jsonObject.getLong("createdAt")
            )
        }
    } catch (e: Exception) {
        Log.e("WordRepository", "Error loading words from file", e)
        emptyList()
    }
}

private fun saveWordsToFile(context: Context, words: List<Word>) {
    try {
        val jsonArray = JSONArray()
        words.forEach { word ->
            val jsonObject = JSONObject().apply {
                put("id", word.id)
                put("words", JSONArray(word.words))
                put("translations", JSONArray(word.translations))
                put("createdAt", word.createdAt)
            }
            jsonArray.put(jsonObject)
        }

        val file = File(context.filesDir, WORDS_FILE_NAME)
        file.writeText(jsonArray.toString())
        Log.d("WordRepository", "Saved ${words.size} words to file")
    } catch (e: Exception) {
        Log.e("WordRepository", "Error saving words to file", e)
    }
}

fun getWords(context: Context): List<Word> {
    val savedWords = loadWordsFromFile(context)
    return savedWords
}

fun addWord(context: Context, word: Word): Boolean {
    return try {
        val currentWords = loadWordsFromFile(context).toMutableList()
        currentWords.add(word)
        saveWordsToFile(context, currentWords)
        true
    } catch (e: Exception) {
        Log.e("WordRepository", "Error adding word", e)
        false
    }
}

fun deleteWord(context: Context, id: String) {
    val currentWords = loadWordsFromFile(context).toMutableList()
    currentWords.removeAll { it.id == id }
    saveWordsToFile(context, currentWords)
}



