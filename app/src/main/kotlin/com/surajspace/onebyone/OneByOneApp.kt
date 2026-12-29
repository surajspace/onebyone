package com.surajspace.onebyone

import android.app.Application
import com.surajspace.onebyone.di.AppContainer

class OneByOneApp : Application() {
  lateinit var container: AppContainer
    private set

  override fun onCreate() {
    super.onCreate()
    container = AppContainer(this)
    container.notificationHelper.ensureChannelsCreated()
    container.backgroundWorkScheduler.ensurePeriodicWorkScheduled()
  }
}
