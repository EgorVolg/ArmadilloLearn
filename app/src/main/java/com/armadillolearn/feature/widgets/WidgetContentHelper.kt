package com.armadillolearn.feature.widgets

import android.appwidget.AppWidgetManager
import android.content.ComponentName
import android.content.Context
import android.widget.RemoteViews
import com.armadillolearn.R
import com.armadillolearn.data.repository.getUserWords
import kotlinx.coroutines.runBlocking

object WidgetContentHelper {

    fun getWidgetRemoteViews(
        context: Context,
        appWidgetId: Int,
        layoutResId: Int,
        maxWords: Int = Int.MAX_VALUE
    ): RemoteViews {
        val words = runBlocking { getUserWords(context) }
        val views = RemoteViews(context.packageName, layoutResId)

        val wordsToShow = if (words.size > maxWords) words.take(maxWords) else words

        val containerViews = ArrayList<RemoteViews>()

        for (word in wordsToShow) {
            val row = RemoteViews(context.packageName, R.layout.widget_word_row)
            val wordText = word.words.firstOrNull()?.split(",")?.first()?.trim()
                ?: word.words.getOrElse(0) { "" }
            val translationText = word.translations.firstOrNull()?.split(",")?.first()?.trim()
                ?: word.translations.getOrElse(0) { "" }
            row.setTextViewText(R.id.word_text, wordText)
            row.setTextViewText(R.id.translation_text, translationText)
            containerViews.add(row)
        }

        if (containerViews.isEmpty()) {
            val emptyRow = RemoteViews(context.packageName, R.layout.widget_word_row)
            emptyRow.setTextViewText(R.id.word_text, "No words yet")
            emptyRow.setTextViewText(R.id.translation_text, "")
            containerViews.add(emptyRow)
        }

        views.removeAllViews(R.id.widget_content_container)

        for (row in containerViews) {
            views.addView(R.id.widget_content_container, row)
        }

        return views
    }

    fun updateAllWidgets(context: Context) {
        val appWidgetManager = AppWidgetManager.getInstance(context)

        val widgetConfigs = listOf(
            Small2x1WidgetReceiver::class.java to R.layout.widget_small_2x1_layout,
            Medium3x2WidgetReceiver::class.java to R.layout.widget_medium_3x2_layout,
            Large4x2WidgetReceiver::class.java to R.layout.widget_large_4x2_layout,
            Large4x3WidgetReceiver::class.java to R.layout.widget_large_4x3_layout,
            Full4x4WidgetReceiver::class.java to R.layout.widget_full_4x4_layout
        )

        for ((widgetClass, layoutRes) in widgetConfigs) {
            val ids = appWidgetManager.getAppWidgetIds(
                ComponentName(context, widgetClass)
            )
            for (appWidgetId in ids) {
                val views = getWidgetRemoteViews(context, appWidgetId, layoutRes)
                appWidgetManager.updateAppWidget(appWidgetId, views)
            }
        }
    }
}