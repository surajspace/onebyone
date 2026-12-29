package com.surajspace.onebyone.data.repository

import com.surajspace.onebyone.data.local.TrackableDao
import com.surajspace.onebyone.data.local.TrackableEntity
import kotlinx.coroutines.flow.Flow

interface TrackableRepository {
  val items: Flow<List<TrackableEntity>>

  suspend fun add(title: String)

  suspend fun toggleCompleted(id: Long, currentlyCompleted: Boolean)

  suspend fun delete(id: Long)

  suspend fun getPendingSyncCount(): Int
}

class LocalTrackableRepository(
  private val dao: TrackableDao,
) : TrackableRepository {
  override val items: Flow<List<TrackableEntity>> = dao.observeAll()

  override suspend fun add(title: String) {
    val trimmed = title.trim()
    if (trimmed.isEmpty()) return
    dao.insert(TrackableEntity(title = trimmed))
  }

  override suspend fun toggleCompleted(id: Long, currentlyCompleted: Boolean) {
    dao.setCompleted(
      id = id,
      completed = !currentlyCompleted,
      updatedAtEpochMs = System.currentTimeMillis(),
    )
  }

  override suspend fun delete(id: Long) {
    dao.deleteById(id)
  }

  override suspend fun getPendingSyncCount(): Int = dao.getPendingSync().size
}
