package com.surajspace.onebyone.notifications

import android.Manifest
import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.content.pm.PackageManager
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import androidx.core.content.ContextCompat
import com.surajspace.onebyone.R

class NotificationHelper(private val context: Context) {
  companion object {
    const val CHANNEL_REMINDERS = "onebyone_reminders"
    private const val TEST_NOTIFICATION_ID = 1001
  }

  fun ensureChannelsCreated() {
    val channel =
      NotificationChannel(
        CHANNEL_REMINDERS,
        "Daily Reminders",
        NotificationManager.IMPORTANCE_DEFAULT,
      ).apply {
        description = "Daily tracking prompts and status alerts from OneByOne"
      }
    val manager = context.getSystemService(NotificationManager::class.java)
    manager?.createNotificationChannel(channel)
  }

  fun hasNotificationPermission(): Boolean =
    ContextCompat.checkSelfPermission(
      context,
      Manifest.permission.POST_NOTIFICATIONS,
    ) == PackageManager.PERMISSION_GRANTED

  fun showTestNotification(pendingItemsCount: Int): Boolean {
    if (!hasNotificationPermission()) return false

    val message =
      when (pendingItemsCount) {
        0 -> "All caught up for today!"
        1 -> "You have 1 item left to check off today."
        else -> "You have $pendingItemsCount items left to check off today."
      }

    val notification =
      NotificationCompat.Builder(context, CHANNEL_REMINDERS)
        .setSmallIcon(R.mipmap.ic_launcher)
        .setContentTitle("OneByOne")
        .setContentText(message)
        .setPriority(NotificationCompat.PRIORITY_DEFAULT)
        .setAutoCancel(true)
        .build()

    NotificationManagerCompat.from(context).notify(TEST_NOTIFICATION_ID, notification)
    return true
  }
}
