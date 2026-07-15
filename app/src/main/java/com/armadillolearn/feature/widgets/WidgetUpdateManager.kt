package com.armadillolearn.feature.widgets

import android.content.Context

object WidgetUpdateManager {
    fun updateAllWidgets(context: Context) {
        WidgetContentHelper.updateAllWidgets(context)
    }
}