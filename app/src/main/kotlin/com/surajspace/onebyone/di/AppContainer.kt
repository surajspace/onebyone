package com.surajspace.onebyone.di

import android.content.Context
import com.surajspace.onebyone.data.local.OneByOneDatabase
import com.surajspace.onebyone.data.local.UserPreferencesStore
import com.surajspace.onebyone.data.repository.LocalTrackableRepository
import com.surajspace.onebyone.data.repository.TrackableRepository
import com.surajspace.onebyone.notifications.NotificationHelper
import com.surajspace.onebyone.worker.BackgroundWorkScheduler

class AppContainer(context: Context) {
  private val appContext = context.applicationContext

  val database: OneByOneDatabase by lazy { OneByOneDatabase.build(appContext) }

  val trackableRepository: TrackableRepository by lazy {
    LocalTrackableRepository(database.trackableDao())
  }

  val userPreferences: UserPreferencesStore by lazy { UserPreferencesStore(appContext) }

  val notificationHelper: NotificationHelper by lazy { NotificationHelper(appContext) }

  val backgroundWorkScheduler: BackgroundWorkScheduler by lazy {
    BackgroundWorkScheduler(appContext)
  }
}
