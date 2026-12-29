package com.surajspace.onebyone.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface TrackableDao {
  @Query("SELECT * FROM trackables ORDER BY id DESC")
  fun observeAll(): Flow<List<TrackableEntity>>

  @Query("SELECT * FROM trackables WHERE needsSync = 1")
  suspend fun getPendingSync(): List<TrackableEntity>

  @Insert(onConflict = OnConflictStrategy.REPLACE)
  suspend fun insert(item: TrackableEntity): Long

  @Query(
    """
    UPDATE trackables
    SET isCompletedToday = :completed,
        updatedAtEpochMs = :updatedAtEpochMs,
        needsSync = 1
    WHERE id = :id
    """
  )
  suspend fun setCompleted(id: Long, completed: Boolean, updatedAtEpochMs: Long)

  @Query("DELETE FROM trackables WHERE id = :id")
  suspend fun deleteById(id: Long)
}
