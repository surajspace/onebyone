package com.surajspace.onebyone.ui.main

import android.Manifest
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.DeleteOutline
import androidx.compose.material.icons.filled.NotificationsNone
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilledIconButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation3.runtime.NavKey
import com.surajspace.onebyone.OneByOneApp
import com.surajspace.onebyone.R
import com.surajspace.onebyone.data.local.TrackableEntity
import com.surajspace.onebyone.ui.theme.OneByOneTheme
import kotlinx.coroutines.launch

@Composable
fun MainScreen(
  onItemClick: (NavKey) -> Unit,
  modifier: Modifier = Modifier,
) {
  val app = LocalContext.current.applicationContext as OneByOneApp
  val viewModel: MainScreenViewModel = viewModel {
    MainScreenViewModel(app.container.trackableRepository)
  }
  val uiState by viewModel.uiState.collectAsStateWithLifecycle()
  val snackbarHostState = remember { SnackbarHostState() }
  val scope = rememberCoroutineScope()

  val notificationHelper = app.container.notificationHelper
  val pendingCount =
    (uiState as? MainScreenUiState.Success)?.let { it.items.size - it.completedCount } ?: 0

  val permissionLauncher =
    rememberLauncherForActivityResult(ActivityResultContracts.RequestPermission()) { granted ->
      if (granted) {
        notificationHelper.showTestNotification(pendingCount)
      } else {
        scope.launch {
          snackbarHostState.showSnackbar("Notification permission denied")
        }
      }
    }

  val onTriggerTestNotification = {
    if (notificationHelper.hasNotificationPermission()) {
      notificationHelper.showTestNotification(pendingCount)
      scope.launch { snackbarHostState.showSnackbar("Notification sent") }
      Unit
    } else {
      permissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
    }
  }

  MainScreenContent(
    uiState = uiState,
    snackbarHostState = snackbarHostState,
    onAddItem = viewModel::addItem,
    onToggleItem = viewModel::toggleItem,
    onDeleteItem = viewModel::deleteItem,
    onTestNotification = onTriggerTestNotification,
    modifier = modifier,
  )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
internal fun MainScreenContent(
  uiState: MainScreenUiState,
  snackbarHostState: SnackbarHostState,
  onAddItem: (String) -> Unit,
  onToggleItem: (TrackableEntity) -> Unit,
  onDeleteItem: (TrackableEntity) -> Unit,
  onTestNotification: () -> Unit,
  modifier: Modifier = Modifier,
) {
  var draftTitle by rememberSaveable { mutableStateOf("") }

  val submitDraft = {
    if (draftTitle.isNotBlank()) {
      onAddItem(draftTitle)
      draftTitle = ""
    }
  }

  Scaffold(
    modifier = modifier,
    snackbarHost = { SnackbarHost(snackbarHostState) },
    topBar = {
      CenterAlignedTopAppBar(
        title = { Text(stringResource(R.string.app_name)) },
        actions = {
          IconButton(onClick = onTestNotification) {
            Icon(
              imageVector = Icons.Default.NotificationsNone,
              contentDescription = "Send test notification",
            )
          }
        },
        colors =
          TopAppBarDefaults.topAppBarColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer,
            titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer,
          ),
      )
    },
  ) { innerPadding ->
    Column(
      modifier =
        Modifier
          .fillMaxSize()
          .padding(innerPadding)
          .padding(horizontal = 16.dp, vertical = 12.dp),
    ) {
      Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp),
      ) {
        OutlinedTextField(
          value = draftTitle,
          onValueChange = { draftTitle = it },
          modifier = Modifier.weight(1f),
          placeholder = { Text("Add something to track today...") },
          singleLine = true,
          keyboardOptions = KeyboardOptions(imeAction = ImeAction.Done),
          keyboardActions = KeyboardActions(onDone = { submitDraft() }),
        )
        FilledIconButton(
          onClick = submitDraft,
          enabled = draftTitle.isNotBlank(),
        ) {
          Icon(imageVector = Icons.Default.Add, contentDescription = "Add item")
        }
      }

      Spacer(modifier = Modifier.height(16.dp))

      when (uiState) {
        MainScreenUiState.Loading -> {
          Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center,
          ) {
            CircularProgressIndicator()
          }
        }

        is MainScreenUiState.Error -> {
          Text(
            text = "Error loading data: ${uiState.throwable.message}",
            color = MaterialTheme.colorScheme.error,
          )
        }

        is MainScreenUiState.Success -> {
          Text(
            text = "Today: ${uiState.completedCount} / ${uiState.items.size} completed",
            style = MaterialTheme.typography.titleSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
          )
          Spacer(modifier = Modifier.height(8.dp))

          if (uiState.items.isEmpty()) {
            Box(
              modifier = Modifier.fillMaxSize(),
              contentAlignment = Alignment.Center,
            ) {
              Text(
                text = "No items yet. Add one above to test local Room storage.",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
              )
            }
          } else {
            LazyColumn(
              modifier = Modifier.fillMaxSize(),
              verticalArrangement = Arrangement.spacedBy(8.dp),
            ) {
              items(uiState.items, key = { it.id }) { item ->
                TrackableRow(
                  item = item,
                  onToggle = { onToggleItem(item) },
                  onDelete = { onDeleteItem(item) },
                )
              }
            }
          }
        }
      }
    }
  }
}

@Composable
private fun TrackableRow(
  item: TrackableEntity,
  onToggle: () -> Unit,
  onDelete: () -> Unit,
) {
  Card(
    modifier = Modifier.fillMaxWidth(),
    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLow),
  ) {
    Row(
      modifier = Modifier.fillMaxWidth().padding(horizontal = 8.dp, vertical = 4.dp),
      verticalAlignment = Alignment.CenterVertically,
    ) {
      Checkbox(
        checked = item.isCompletedToday,
        onCheckedChange = { onToggle() },
      )
      Text(
        text = item.title,
        modifier = Modifier.weight(1f).padding(horizontal = 8.dp),
        style = MaterialTheme.typography.bodyLarge,
        textDecoration = if (item.isCompletedToday) TextDecoration.LineThrough else null,
      )
      IconButton(onClick = onDelete) {
        Icon(
          imageVector = Icons.Default.DeleteOutline,
          contentDescription = "Delete item",
        )
      }
    }
  }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun MainScreenPreview() {
  OneByOneTheme {
    MainScreenContent(
      uiState =
        MainScreenUiState.Success(
          items =
            listOf(
              TrackableEntity(id = 1, title = "Morning workout", isCompletedToday = true),
              TrackableEntity(id = 2, title = "Read 20 pages", isCompletedToday = false),
            ),
          completedCount = 1,
        ),
      snackbarHostState = remember { SnackbarHostState() },
      onAddItem = {},
      onToggleItem = {},
      onDeleteItem = {},
      onTestNotification = {},
    )
  }
}
