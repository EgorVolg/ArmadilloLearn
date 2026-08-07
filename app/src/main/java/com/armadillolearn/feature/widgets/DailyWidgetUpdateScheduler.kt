package com.armadillolearn.feature.widgets

import android.content.Context
import androidx.work.ExistingPeriodicWorkPolicy
import androidx.work.PeriodicWorkRequestBuilder
import androidx.work.WorkManager
import java.util.concurrent.TimeUnit

object DailyWidgetUpdateScheduler {

    private const val WORK_NAME = "daily_widget_update"

    fun schedule(context: Context) {
        val request = PeriodicWorkRequestBuilder<DailyWidgetUpdateWorker>(
            1, TimeUnit.DAYS
        ).build()

        WorkManager.getInstance(context).enqueueUniquePeriodicWork(
            WORK_NAME,
            ExistingPeriodicWorkPolicy.KEEP,
            request
        )
    }
}