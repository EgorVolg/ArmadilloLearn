package com.armadillolearn.feature.widgets

import android.appwidget.AppWidgetManager
import android.appwidget.AppWidgetProvider
import android.content.Context
import com.armadillolearn.R

class Large4x2WidgetReceiver : AppWidgetProvider() {
    override fun onUpdate(
        context: Context,
        appWidgetManager: AppWidgetManager,
        appWidgetIds: IntArray
    ) {
        for (appWidgetId in appWidgetIds) {
            val views = WidgetContentHelper.getWidgetRemoteViews(
                context = context,
                appWidgetId = appWidgetId,
                layoutResId = R.layout.widget_large_4x2_layout,
                maxWords = 8
            )
            appWidgetManager.updateAppWidget(appWidgetId, views)
        }
    }
}