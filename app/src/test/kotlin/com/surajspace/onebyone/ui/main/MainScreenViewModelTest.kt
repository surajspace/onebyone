package com.surajspace.onebyone.ui.main

import com.surajspace.onebyone.data.local.TrackableEntity
import com.surajspace.onebyone.data.repository.TrackableRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class MainScreenViewModelTest {
  private val testDispatcher = StandardTestDispatcher()

  @Before
  fun setUp() {
    Dispatchers.setMain(testDispatcher)
  }

  @After
  fun tearDown() {
    Dispatchers.resetMain()
  }

  @Test
  fun uiState_reflectsItemsAndCompletedCount() = runTest(testDispatcher) {
    val repo = FakeTrackableRepository()
    repo.add("Walk 10k steps")
    repo.add("Drink water")
    val firstItem = repo.items.first().first()
    repo.toggleCompleted(firstItem.id, firstItem.isCompletedToday)

    val viewModel = MainScreenViewModel(repo)
    val state = viewModel.uiState.first { it is MainScreenUiState.Success } as MainScreenUiState.Success

    assertEquals(2, state.items.size)
    assertEquals(1, state.completedCount)
  }
}

private class FakeTrackableRepository : TrackableRepository {
  private val backing = MutableStateFlow<List<TrackableEntity>>(emptyList())
  private var nextId = 1L

  override val items: Flow<List<TrackableEntity>> = backing

  override suspend fun add(title: String) {
    backing.value = backing.value + TrackableEntity(id = nextId++, title = title)
  }

  override suspend fun toggleCompleted(id: Long, currentlyCompleted: Boolean) {
    backing.value =
      backing.value.map {
        if (it.id == id) it.copy(isCompletedToday = !currentlyCompleted) else it
      }
  }

  override suspend fun delete(id: Long) {
    backing.value = backing.value.filterNot { it.id == id }
  }

  override suspend fun getPendingSyncCount(): Int = backing.value.count { it.needsSync }
}
