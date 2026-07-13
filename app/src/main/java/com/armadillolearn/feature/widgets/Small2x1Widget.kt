package com.armadillolearn.feature.widgets

import android.content.Context
import androidx.glance.GlanceId
import androidx.glance.appwidget.GlanceAppWidget
import androidx.glance.appwidget.GlanceAppWidgetReceiver
import androidx.glance.appwidget.provideContent
import com.armadillolearn.data.repository.getUserWords

class Small2x1Widget : GlanceAppWidget() {
    override suspend fun provideGlance(context: Context, id: GlanceId) {
        val words = getUserWords(context)
        provideContent { WidgetContent(words = words) }
    }
}

class Small2x1WidgetReceiver : GlanceAppWidgetReceiver() {
    override val glanceAppWidget: GlanceAppWidget = Small2x1Widget()
}