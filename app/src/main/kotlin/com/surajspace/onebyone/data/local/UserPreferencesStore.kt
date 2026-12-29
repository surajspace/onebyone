package com.surajspace.onebyone.data.local

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.longPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "onebyone_prefs")

class UserPreferencesStore(private val context: Context) {
  private val lastBackgroundRunKey = longPreferencesKey("last_background_run_epoch_ms")

  val lastBackgroundRunEpochMs: Flow<Long?> =
    context.dataStore.data.map { prefs -> prefs[lastBackgroundRunKey] }

  suspend fun recordBackgroundRun(epochMs: Long = System.currentTimeMillis()) {
    context.dataStore.edit { prefs ->
      prefs[lastBackgroundRunKey] = epochMs
    }
  }
}
