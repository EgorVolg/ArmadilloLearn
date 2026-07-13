package com.armadillolearn.data

import android.util.Log
import com.armadillolearn.BuildConfig
import com.google.gson.stream.JsonReader
import java.io.StringReader
import java.io.BufferedReader
import java.io.InputStreamReader
import java.net.HttpURLConnection
import java.net.URL

object TranslateApiService {
    private val key = BuildConfig.YANDEX_DICT_API_KEY
    private val BASE_URL get() =
        "https://dictionary.yandex.net/api/v1/dicservice.json/lookup?key=$key"

    fun fetchTranslationFromApi(original: String, translation: String, word: String): List<String>? {
        Log.d("CAT", "Word variants: ${word}, ${original}, ${translation}")

        return try {
            val url = URL("$BASE_URL&lang=$original-$translation&text=$word")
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