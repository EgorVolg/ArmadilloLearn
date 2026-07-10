package com.armadillolearn.data

import org.json.JSONArray
import java.io.BufferedReader
import java.io.InputStreamReader
import java.net.HttpURLConnection
import java.net.URL

object SuppliesApiService {
    fun fetchSuppliesFromApi(lang: String, word: String): List<String> {
        return try {
            val url = URL("https://$lang.wikipedia.org/w/api.php?action=opensearch&search=$word&limit=15&format=json")
            val connection = url.openConnection() as HttpURLConnection
            connection.requestMethod = "GET"
            connection.connectTimeout = 5000
            connection.readTimeout = 5000

            val responseCode = connection.responseCode
            if (responseCode == HttpURLConnection.HTTP_OK) {
                val reader = BufferedReader(InputStreamReader(connection.inputStream))
                val response = reader.readText()
                reader.close()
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
            // Wikipedia OpenSearch returns: [query, [suggestions], [descriptions], [urls]]
            if (jsonArray.length() > 1) {
                val suggestions = jsonArray.getJSONArray(1)
                (0 until suggestions.length()).map { suggestions.getString(it) }
            } else {
                emptyList()
            }
        } catch (e: Exception) {
            emptyList()
        }
    }
}