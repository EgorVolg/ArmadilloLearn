package com.armadillolearn.feature.widgets

import android.appwidget.AppWidgetManager
import android.content.Context
import com.armadillolearn.R

class Large4x2WidgetReceiver : BaseWidgetReceiver() {
    override fun onUpdate(
        context: Context,
        appWidgetManager: AppWidgetManager,
        appWidgetIds: IntArray
    ) {
        for (appWidgetId in appWidgetIds) {
            val views = WidgetContentHelper.getWidgetRemoteViews(
                context = context,
                layoutResId = R.layout.widget_large_4x2_layout,
                maxWords = 4
            )
            appWidgetManager.updateAppWidget(appWidgetId, views)
        }
    }
}