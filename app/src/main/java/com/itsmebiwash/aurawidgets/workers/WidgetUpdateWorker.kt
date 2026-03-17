package com.itsmebiwash.aurawidgets.workers

import android.content.Context
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters

/**
 * Worker for performing periodic updates on widgets without draining battery.
 */
class WidgetUpdateWorker(
    appContext: Context,
    workerParams: WorkerParameters
) : CoroutineWorker(appContext, workerParams) {

    override suspend fun doWork(): Result {
        // Implement logic to refresh data (like weather) and trigger Glance updates
        // E.g., WeatherWidget().updateAll(applicationContext)
        return Result.success()
    }
}
