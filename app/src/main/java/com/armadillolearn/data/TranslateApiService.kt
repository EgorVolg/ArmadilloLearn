package com.armadillolearn.data

import com.google.gson.stream.JsonReader
import java.io.StringReader
import java.io.BufferedReader
import java.io.InputStreamReader
import java.net.HttpURLConnection
import java.net.URL

object TranslateApiService {
    private const val key =
        "dict.1.1.20260710T172703Z.b99fd3467e84b251.4fe311c5cbafbccd0ffd74f351f75a1e17656277"
    private const val BASE_URL =
        "https://dictionary.yandex.net/api/v1/dicservice.json/lookup?key=$key"

    fun fetchTranslationFromApi(lang: String, word: String): List<String>? {
        return try {
            val url = URL("$BASE_URL&lang=$lang-ru&text=$word")
            val connection = url.openConnection() as HttpURLConnection
            connection.requestMethod = "GET"
            connection.connectTimeout = 5000
            connection.readTimeout = 5000

            val responseCode = connection.responseCode
            if (responseCode == HttpURLConnection.HTTP_OK) {
                val reader = BufferedReader(InputStreamReader(connection.inputStream))
                val response = reader.readText()
                reader.close()
                parseTranslations(response)
            } else {
                null
            }
        } catch (e: Exception) {
            null
        }
    }


    private fun parseTranslations(json: String): List<String>? {
        return try {
            val result = LinkedHashSet<String>()
            val reader = JsonReader(StringReader(json))

            reader.beginObject()

            while (reader.hasNext()) {
                when (reader.nextName()) {
                    "def" -> {
                        reader.beginArray()

                        while (reader.hasNext()) {
                            reader.beginObject()

                            while (reader.hasNext()) {
                                when (reader.nextName()) {
                                    "tr" -> {
                                        reader.beginArray()

                                        while (reader.hasNext()) {
                                            reader.beginObject()

                                            while (reader.hasNext()) {
                                                when (reader.nextName()) {
                                                    "text" -> {
                                                        val text = reader.nextString()
                                                        if (text.isNotEmpty()) {
                                                            result.add(text)
                                                        }
                                                    }

                                                    "syn" -> {
                                                        reader.beginArray()

                                                        while (reader.hasNext()) {
                                                            reader.beginObject()

                                                            while (reader.hasNext()) {
                                                                when (reader.nextName()) {
                                                                    "text" -> {
                                                                        val text =
                                                                            reader.nextString()
                                                                        if (text.isNotEmpty()) {
                                                                            result.add(text)
                                                                        }
                                                                    }

                                                                    else -> reader.skipValue()
                                                                }
                                                            }

                                                            reader.endObject()
                                                        }

                                                        reader.endArray()
                                                    }

                                                    else -> reader.skipValue()
                                                }
                                            }

                                            reader.endObject()
                                        }

                                        reader.endArray()
                                    }

                                    else -> reader.skipValue()
                                }
                            }

                            reader.endObject()
                        }

                        reader.endArray()
                    }

                    else -> reader.skipValue()
                }
            }

            reader.endObject()

            result.toList()
        } catch (_: Exception) {
            null
        }
    }
}