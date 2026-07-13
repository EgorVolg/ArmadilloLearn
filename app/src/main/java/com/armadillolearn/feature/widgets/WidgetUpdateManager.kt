package com.armadillolearn.feature.widgets

import android.content.Context
import androidx.glance.appwidget.updateAll

object WidgetUpdateManager {
    suspend fun updateAllWidgets(context: Context) {
        Small2x1Widget().updateAll(context)
        Medium3x2Widget().updateAll(context)
        Large4x2Widget().updateAll(context)
        Large4x3Widget().updateAll(context)
        Full4x4Widget().updateAll(context)
    }
}
