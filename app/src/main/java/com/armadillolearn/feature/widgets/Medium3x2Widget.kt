package com.armadillolearn.feature.widgets

import android.content.Context
import androidx.glance.GlanceId
import androidx.glance.appwidget.GlanceAppWidget
import androidx.glance.appwidget.GlanceAppWidgetReceiver
import androidx.glance.appwidget.provideContent
import com.armadillolearn.data.repository.getUserWords

class Medium3x2Widget : GlanceAppWidget() {
    override suspend fun provideGlance(context: Context, id: GlanceId) {
        val words = getUserWords(context)
        provideContent { WidgetContent(words = words) }
    }
}

class Medium3x2WidgetReceiver : GlanceAppWidgetReceiver() {
    override val glanceAppWidget: GlanceAppWidget = Medium3x2Widget()
}