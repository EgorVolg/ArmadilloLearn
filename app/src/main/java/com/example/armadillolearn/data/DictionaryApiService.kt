package com.example.armadillolearn.data

import org.json.JSONArray
import java.io.BufferedReader
import java.io.InputStreamReader
import java.net.HttpURLConnection
import java.net.URL

object DictionaryApiService {
    private const val BASE_URL = "https://freedictionaryapi.com/api/v1/entries"

    fun fetchWord(lang: String, word: String): String? {
        return try {
            val url = URL("$BASE_URL/$lang/$word?translations=true")
            val connection = url.openConnection() as HttpURLConnection
            connection.requestMethod = "GET"
            connection.connectTimeout = 5000
            connection.readTimeout = 5000

            val responseCode = connection.responseCode
            if (responseCode == HttpURLConnection.HTTP_OK) {
                val reader = BufferedReader(InputStreamReader(connection.inputStream))
                val response = reader.readText()
                reader.close()
                response
            } else {
                null
            }
        } catch (e: Exception) {
            null
        }
    }
}