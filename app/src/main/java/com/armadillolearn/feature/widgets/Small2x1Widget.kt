package com.armadillolearn.feature.widgets

import android.appwidget.AppWidgetManager
import android.appwidget.AppWidgetProvider
import android.content.Context
import com.armadillolearn.R

class Small2x1WidgetReceiver : AppWidgetProvider() {
    override fun onUpdate(
        context: Context,
        appWidgetManager: AppWidgetManager,
        appWidgetIds: IntArray
    ) {
        for (appWidgetId in appWidgetIds) {
            val views = WidgetContentHelper.getWidgetRemoteViews(
                context = context,
                appWidgetId = appWidgetId,
                layoutResId = R.layout.widget_small_2x1_layout,
                maxWords = 5
            )
            appWidgetManager.updateAppWidget(appWidgetId, views)
        }
    }
}