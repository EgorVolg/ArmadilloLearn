package com.armadillolearn.feature.widgets

import android.appwidget.AppWidgetProvider
import android.content.Context
import android.content.Intent
import android.util.Log

abstract class BaseWidgetReceiver : AppWidgetProvider() {

    companion object {
        const val ACTION_REFRESH_WORDS = "com.armadillolearn.action.REFRESH_WORDS"
        private const val TAG = "WidgetReceiver"
    }

    override fun onReceive(context: Context, intent: Intent) {
        if (intent.action == ACTION_REFRESH_WORDS) {
            Log.d(TAG, "Refresh action received for ${this::class.java.simpleName}")
            val pendingResult = goAsync()
            Thread {
                try {
                    WidgetContentHelper.shuffleAndUpdateAllWidgets(context)
                    Log.d(TAG, "All widgets updated successfully")
                } catch (e: Exception) {
                    Log.e(TAG, "Failed to update widgets", e)
                } finally {
                    pendingResult.finish()
                }
            }.start()
        } else {
            super.onReceive(context, intent)
        }
    }
}