package com.armadillolearn.feature.widgets

import android.appwidget.AppWidgetManager
import android.appwidget.AppWidgetProvider
import android.content.Context
import com.armadillolearn.R

class Small3x2WidgetReceiver : AppWidgetProvider() {
    override fun onUpdate(
        context: Context,
        appWidgetManager: AppWidgetManager,
        appWidgetIds: IntArray
    ) {
        for (appWidgetId in appWidgetIds) {
            val views = WidgetContentHelper.getWidgetRemoteViews(
                context = context,
                layoutResId = R.layout.widget_small_3x2_layout,
                maxWords = 1
            )
            appWidgetManager.updateAppWidget(appWidgetId, views)
        }
    }
}