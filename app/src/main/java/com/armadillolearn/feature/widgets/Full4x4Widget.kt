package com.armadillolearn.feature.widgets

import android.appwidget.AppWidgetManager
import android.content.Context
import com.armadillolearn.R

class Full4x4WidgetReceiver : BaseWidgetReceiver() {
    override fun onUpdate(
        context: Context,
        appWidgetManager: AppWidgetManager,
        appWidgetIds: IntArray
    ) {
        for (appWidgetId in appWidgetIds) {
            val views = WidgetContentHelper.getWidgetRemoteViews(
                context = context,
                layoutResId = R.layout.widget_full_4x4_layout,
                maxWords = 10
            )
            appWidgetManager.updateAppWidget(appWidgetId, views)
        }
    }
}