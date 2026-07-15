package com.armadillolearn.feature.widgets

import android.appwidget.AppWidgetManager
import android.appwidget.AppWidgetProvider
import android.content.Context
import com.armadillolearn.R

class Full4x4WidgetReceiver : AppWidgetProvider() {
    override fun onUpdate(
        context: Context,
        appWidgetManager: AppWidgetManager,
        appWidgetIds: IntArray
    ) {
        for (appWidgetId in appWidgetIds) {
            val views = WidgetContentHelper.getWidgetRemoteViews(
                context = context,
                appWidgetId = appWidgetId,
                layoutResId = R.layout.widget_full_4x4_layout,
                maxWords = 15
            )
            appWidgetManager.updateAppWidget(appWidgetId, views)
        }
    }
}