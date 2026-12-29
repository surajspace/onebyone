package com.surajspace.onebyone.ui.main

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.surajspace.onebyone.data.local.TrackableEntity
import com.surajspace.onebyone.data.repository.TrackableRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class MainScreenViewModel(
  private val repository: TrackableRepository,
) : ViewModel() {
  val uiState: StateFlow<MainScreenUiState> =
    repository.items
      .map<List<TrackableEntity>, MainScreenUiState> { items ->
        MainScreenUiState.Success(
          items = items,
          completedCount = items.count { it.isCompletedToday },
        )
      }
      .catch { emit(MainScreenUiState.Error(it)) }
      .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), MainScreenUiState.Loading)

  fun addItem(title: String) {
    viewModelScope.launch { repository.add(title) }
  }

  fun toggleItem(item: TrackableEntity) {
    viewModelScope.launch { repository.toggleCompleted(item.id, item.isCompletedToday) }
  }

  fun deleteItem(item: TrackableEntity) {
    viewModelScope.launch { repository.delete(item.id) }
  }
}

sealed interface MainScreenUiState {
  data object Loading : MainScreenUiState

  data class Error(val throwable: Throwable) : MainScreenUiState

  data class Success(
    val items: List<TrackableEntity>,
    val completedCount: Int,
  ) : MainScreenUiState
}
