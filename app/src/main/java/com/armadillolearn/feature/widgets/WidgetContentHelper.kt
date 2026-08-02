package com.armadillolearn.feature.widgets

import android.app.PendingIntent
import android.appwidget.AppWidgetManager
import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.widget.RemoteViews
import com.armadillolearn.MainActivity
import com.armadillolearn.R
import com.armadillolearn.data.repository.getUserWords
import kotlinx.coroutines.runBlocking

object WidgetContentHelper {
    fun getWidgetRemoteViews(
        context: Context,
        layoutResId: Int,
        maxWords: Int = Int.MAX_VALUE
    ): RemoteViews {
        val words = runBlocking { getUserWords(context) }
        val views = RemoteViews(context.packageName, layoutResId)

        val openAppIntent = Intent(context, MainActivity::class.java).apply {
            flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP
        }
        val openAppPendingIntent = PendingIntent.getActivity(
            context,
            0,
            openAppIntent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )
        views.setOnClickPendingIntent(R.id.widget_root, openAppPendingIntent)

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
            Triple(Small2x1WidgetReceiver::class.java, R.layout.widget_small_2x1_layout, 5),
            Triple(Medium3x2WidgetReceiver::class.java, R.layout.widget_medium_3x2_layout, 5),
            Triple(Large4x2WidgetReceiver::class.java, R.layout.widget_large_4x2_layout, 8),
            Triple(Large4x3WidgetReceiver::class.java, R.layout.widget_large_4x3_layout, 10),
            Triple(Full4x4WidgetReceiver::class.java, R.layout.widget_full_4x4_layout, 15)
        )

        for ((widgetClass, layoutRes, maxWords) in widgetConfigs) {
            val ids = appWidgetManager.getAppWidgetIds(
                ComponentName(context, widgetClass)
            )
            for (appWidgetId in ids) {
                val views = getWidgetRemoteViews(context, layoutRes, maxWords)
                appWidgetManager.updateAppWidget(appWidgetId, views)
            }
        }
    }
}