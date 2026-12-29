package com.surajspace.onebyone.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
  entities = [TrackableEntity::class],
  version = 1,
  exportSchema = true,
)
abstract class OneByOneDatabase : RoomDatabase() {
  abstract fun trackableDao(): TrackableDao

  companion object {
    private const val DB_NAME = "onebyone.db"

    fun build(context: Context): OneByOneDatabase =
      Room.databaseBuilder(
        context.applicationContext,
        OneByOneDatabase::class.java,
        DB_NAME,
      ).build()
  }
}
