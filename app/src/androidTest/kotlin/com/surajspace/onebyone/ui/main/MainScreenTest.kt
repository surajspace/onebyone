package com.surajspace.onebyone.ui.main

import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.remember
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import com.surajspace.onebyone.data.local.TrackableEntity
import com.surajspace.onebyone.ui.theme.OneByOneTheme
import org.junit.Rule
import org.junit.Test

class MainScreenTest {
  @get:Rule
  val composeTestRule = createComposeRule()

  @Test
  fun displaysTrackedItems() {
    composeTestRule.setContent {
      OneByOneTheme {
        MainScreenContent(
          uiState =
            MainScreenUiState.Success(
              items = listOf(TrackableEntity(id = 1, title = "Read 20 pages")),
              completedCount = 0,
            ),
          snackbarHostState = remember { SnackbarHostState() },
          onAddItem = {},
          onToggleItem = {},
          onDeleteItem = {},
          onTestNotification = {},
        )
      }
    }
    composeTestRule.onNodeWithText("Read 20 pages").assertExists()
  }
}
