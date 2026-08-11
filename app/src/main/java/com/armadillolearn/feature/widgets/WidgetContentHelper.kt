package com.armadillolearn.feature.widgets

import android.app.PendingIntent
import android.appwidget.AppWidgetManager
import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.graphics.Bitmap
import android.os.Build
import android.view.View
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

        val rowIds = getRowIds(layoutResId)

        if (limitedWords.isEmpty()) {
            // No words — show a placeholder in the first row
            val (wordId, translationId) = rowIds.first()
            views.setViewVisibility(wordId, View.VISIBLE)
            views.setViewVisibility(translationId, View.GONE)
            views.setTextViewText(wordId, "No words yet")
        } else {
            for (index in rowIds.indices) {
                val (wordId, translationId) = rowIds[index]
                val hasWord = index < limitedWords.size
                views.setViewVisibility(wordId, if (hasWord) View.VISIBLE else View.GONE)
                views.setViewVisibility(translationId, if (hasWord) View.VISIBLE else View.GONE)
                if (hasWord) {
                    val word = limitedWords[index]
                    val wordText = word.words.firstOrNull()?.split(",")?.first()?.trim()
                        ?: word.words.getOrElse(0) { "" }
                    val translationText = word.translations.firstOrNull()?.split(",")?.first()?.trim()
                        ?: word.translations.getOrElse(0) { "" }
                    views.setTextViewText(wordId, wordText)
                    views.setTextViewText(translationId, translationText)
                }
            }
        }

        return views
    }

    /**
     * Returns the pairs of (word, translation) view ids defined statically in each
     * widget layout. Static rows are used instead of RemoteViews.addView() because
     * dynamically added views are not rendered reliably by the Xiaomi/MIUI/HyperOS
     * launcher (which was showing only the widget title).
     */
    private fun getRowIds(layoutResId: Int): List<Pair<Int, Int>> = when (layoutResId) {
        R.layout.widget_small_3x2_layout -> listOf(
            R.id.word_text_1 to R.id.translation_text_1,
            R.id.word_text_2 to R.id.translation_text_2,
            R.id.word_text_3 to R.id.translation_text_3,
        )
        R.layout.widget_medium_3x2_layout -> listOf(
            R.id.word_text_1 to R.id.translation_text_1,
            R.id.word_text_2 to R.id.translation_text_2,
            R.id.word_text_3 to R.id.translation_text_3,
            R.id.word_text_4 to R.id.translation_text_4,
            R.id.word_text_5 to R.id.translation_text_5,
        )
        R.layout.widget_large_4x2_layout -> listOf(
            R.id.word_text_1 to R.id.translation_text_1,
            R.id.word_text_2 to R.id.translation_text_2,
            R.id.word_text_3 to R.id.translation_text_3,
            R.id.word_text_4 to R.id.translation_text_4,
            R.id.word_text_5 to R.id.translation_text_5,
            R.id.word_text_6 to R.id.translation_text_6,
        )
        R.layout.widget_large_4x3_layout -> listOf(
            R.id.word_text_1 to R.id.translation_text_1,
            R.id.word_text_2 to R.id.translation_text_2,
            R.id.word_text_3 to R.id.translation_text_3,
            R.id.word_text_4 to R.id.translation_text_4,
            R.id.word_text_5 to R.id.translation_text_5,
            R.id.word_text_6 to R.id.translation_text_6,
            R.id.word_text_7 to R.id.translation_text_7,
            R.id.word_text_8 to R.id.translation_text_8,
        )
        R.layout.widget_full_4x4_layout -> listOf(
            R.id.word_text_1 to R.id.translation_text_1,
            R.id.word_text_2 to R.id.translation_text_2,
            R.id.word_text_3 to R.id.translation_text_3,
            R.id.word_text_4 to R.id.translation_text_4,
            R.id.word_text_5 to R.id.translation_text_5,
            R.id.word_text_6 to R.id.translation_text_6,
            R.id.word_text_7 to R.id.translation_text_7,
            R.id.word_text_8 to R.id.translation_text_8,
            R.id.word_text_9 to R.id.translation_text_9,
            R.id.word_text_10 to R.id.translation_text_10,
        )
        else -> emptyList()
    }

    fun shuffleAndUpdateAllWidgets(context: Context) {
        val appWidgetManager = AppWidgetManager.getInstance(context)

        val widgetConfigs = listOf(
            Triple(Small3x2WidgetReceiver::class.java, R.layout.widget_small_3x2_layout, 1),
            Triple(Medium3x2WidgetReceiver::class.java, R.layout.widget_medium_3x2_layout, 4),
            Triple(Large4x2WidgetReceiver::class.java, R.layout.widget_large_4x2_layout, 6),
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
            Triple(Medium3x2WidgetReceiver::class.java, R.layout.widget_medium_3x2_layout, 4),
            Triple(Large4x2WidgetReceiver::class.java, R.layout.widget_large_4x2_layout, 6),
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