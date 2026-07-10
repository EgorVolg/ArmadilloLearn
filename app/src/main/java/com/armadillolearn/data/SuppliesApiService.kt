package com.armadillolearn.data

import java.io.BufferedReader
import java.io.InputStreamReader
import java.net.HttpURLConnection
import java.net.URL

object SuppliesApiService {
    fun fetchSuppliesFromApi(lang: String, word: String): String? {
        return try {
            val url = URL("https://$lang.wikipedia.org/w/api.php?action=opensearch&search=$word&limit=15&format=json")
            val connection = url.openConnection() as HttpURLConnection
            connection.requestMethod = "GET"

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