package com.surajspace.onebyone.worker

import android.content.Context
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import com.surajspace.onebyone.OneByOneApp

/**
 * Battery-friendly background worker foundation.
 * Currently records its last execution timestamp in DataStore;
 * future Google Drive / Google Sheets sync will run here.
 */
class SyncPlaceholderWorker(
  appContext: Context,
  params: WorkerParameters,
) : CoroutineWorker(appContext, params) {
  override suspend fun doWork(): Result {
    val container = (applicationContext as OneByOneApp).container
    container.userPreferences.recordBackgroundRun()
    return Result.success()
  }
}
