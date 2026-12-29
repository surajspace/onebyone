package com.surajspace.onebyone.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Starter local-first entity representing a daily tracked item.
 * Includes [needsSync] and [updatedAtEpochMs] so future Google Drive / Sheets sync
 * can incrementally push dirty rows without changing the core table shape.
 */
@Entity(tableName = "trackables")
data class TrackableEntity(
  @PrimaryKey(autoGenerate = true)
  val id: Long = 0,
  val title: String,
  val isCompletedToday: Boolean = false,
  val updatedAtEpochMs: Long = System.currentTimeMillis(),
  val needsSync: Boolean = true,
)
