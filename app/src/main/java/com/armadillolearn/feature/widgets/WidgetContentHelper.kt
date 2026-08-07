package com.armadillolearn.feature.widgets

import android.app.PendingIntent
import android.appwidget.AppWidgetManager
import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.graphics.Bitmap
import android.os.Build
import android.widget.RemoteViews
import androidx.appcompat.content.res.AppCompatResources
import androidx.core.graphics.drawable.toBitmap
import com.armadillolearn.MainActivity
import com.armadillolearn.R
import com.armadillolearn.data.repository.getUserWords
import kotlinx.coroutines.runBlocking

object WidgetContentHelper {
    fun getWidgetRemoteViews(
        context: Context,
        layoutResId: Int,
        maxWords: Int = Int.MAX_VALUE,
        shuffle: Boolean = false
    ): RemoteViews {
        val words = runBlocking { getUserWords(context) }
        val wordsToShow = if (shuffle) words.shuffled() else words
        val views = RemoteViews(context.packageName, layoutResId)

        val openAppIntent = Intent(context, MainActivity::class.java).apply {
            flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP
        }
        val openAppFlags = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        } else {
            PendingIntent.FLAG_UPDATE_CURRENT
        }
        val openAppPendingIntent = PendingIntent.getActivity(
            context,
            0,
            openAppIntent,
            openAppFlags
        )
        views.setOnClickPendingIntent(R.id.widget_root, openAppPendingIntent)

        val receiverInfo = when (layoutResId) {
            R.layout.widget_medium_3x2_layout -> Medium3x2WidgetReceiver::class.java to 100
            R.layout.widget_large_4x2_layout -> Large4x2WidgetReceiver::class.java to 101
            R.layout.widget_large_4x3_layout -> Large4x3WidgetReceiver::class.java to 102
            R.layout.widget_full_4x4_layout -> Full4x4WidgetReceiver::class.java to 103
            else -> null
        }

        if (receiverInfo != null) {
            val (receiverClass, requestCode) = receiverInfo
            val autorenewDrawable = AppCompatResources.getDrawable(context, R.drawable.autorenew)
            if (autorenewDrawable != null) {
                val bitmap = autorenewDrawable.toBitmap(32, 32, Bitmap.Config.ARGB_8888)
                views.setImageViewBitmap(R.id.autorenew, bitmap)
            }

            val refreshIntent = Intent(context, receiverClass).apply {
                action = BaseWidgetReceiver.ACTION_REFRESH_WORDS
            }
            val refreshPendingIntent = PendingIntent.getBroadcast(
                context,
                requestCode,
                refreshIntent,
                openAppFlags
            )
            views.setOnClickPendingIntent(R.id.autorenew, refreshPendingIntent)
        }

        val limitedWords =
            if (wordsToShow.size > maxWords) wordsToShow.take(maxWords) else wordsToShow

        val containerViews = ArrayList<RemoteViews>()

        for (word in limitedWords) {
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

    fun shuffleAndUpdateAllWidgets(context: Context) {
        val appWidgetManager = AppWidgetManager.getInstance(context)

        val widgetConfigs = listOf(
            Triple(Small3x2WidgetReceiver::class.java, R.layout.widget_small_3x2_layout, 1),
            Triple(Medium3x2WidgetReceiver::class.java, R.layout.widget_medium_3x2_layout, 5),
            Triple(Large4x2WidgetReceiver::class.java, R.layout.widget_large_4x2_layout, 8),
            Triple(Large4x3WidgetReceiver::class.java, R.layout.widget_large_4x3_layout, 8),
            Triple(Full4x4WidgetReceiver::class.java, R.layout.widget_full_4x4_layout, 10)
        )

        for ((widgetClass, layoutRes, maxWords) in widgetConfigs) {
            val ids = appWidgetManager.getAppWidgetIds(
                ComponentName(context, widgetClass)
            )
            for (appWidgetId in ids) {
                val views = getWidgetRemoteViews(context, layoutRes, maxWords, shuffle = true)
                appWidgetManager.updateAppWidget(appWidgetId, views)
            }
        }
    }

    fun updateAllWidgets(context: Context) {
        val appWidgetManager = AppWidgetManager.getInstance(context)

        val widgetConfigs = listOf(
            Triple(Small3x2WidgetReceiver::class.java, R.layout.widget_small_3x2_layout, 1),
            Triple(Medium3x2WidgetReceiver::class.java, R.layout.widget_medium_3x2_layout, 5),
            Triple(Large4x2WidgetReceiver::class.java, R.layout.widget_large_4x2_layout, 8),
            Triple(Large4x3WidgetReceiver::class.java, R.layout.widget_large_4x3_layout, 8),
            Triple(Full4x4WidgetReceiver::class.java, R.layout.widget_full_4x4_layout, 10)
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