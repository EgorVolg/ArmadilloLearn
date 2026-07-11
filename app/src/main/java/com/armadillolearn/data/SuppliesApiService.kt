package com.armadillolearn.data

import org.json.JSONArray
import java.io.BufferedReader
import java.io.InputStreamReader
import java.net.HttpURLConnection
import java.net.URL
import java.net.URLEncoder

object SuppliesApiService {
    fun fetchSuppliesFromApi(lang: String, word: String): List<String> {
        return try {
            val encodedWord = URLEncoder.encode(word, "UTF-8")
            val url =
                URL("https://$lang.wiktionary.org/w/api.php?action=opensearch&search=$encodedWord&limit=50&format=json")
            val connection = url.openConnection() as HttpURLConnection
            connection.requestMethod = "GET"
            connection.connectTimeout = 5000
            connection.readTimeout = 5000

            val responseCode = connection.responseCode
            if (responseCode == HttpURLConnection.HTTP_OK) {
                val response = BufferedReader(
                    InputStreamReader(
                        connection.inputStream,
                        "UTF-8"
                    )
                ).use { it.readText() }
                parseSuggestions(response)
            } else {
                emptyList()
            }
        } catch (e: Exception) {
            emptyList()
        }
    }

    private fun parseSuggestions(json: String): List<String> {
        return try {
            val jsonArray = JSONArray(json)
            if (jsonArray.length() > 1) {
                val suggestions = jsonArray.getJSONArray(1)
                (0 until suggestions.length())
                    .map { suggestions.getString(it) }
                    .filter { !containsBanWord(it) }
            } else {
                emptyList()
            }
        } catch (e: Exception) {
            emptyList()
        }
    }
}