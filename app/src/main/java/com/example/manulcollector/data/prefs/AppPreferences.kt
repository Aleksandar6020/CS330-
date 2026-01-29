package com.example.manulcollector.data.prefs

import android.content.Context
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.longPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

private val Context.dataStore by preferencesDataStore(name = "prefs")

class AppPreferences @Inject constructor(
    @ApplicationContext private val context: Context
) {
    private val store = context.dataStore

    private val apiUrlKey: Preferences.Key<String> = stringPreferencesKey("api_url")
    private val lastSyncAtKey: Preferences.Key<Long> = longPreferencesKey("last_sync_at")

    val apiUrlFlow: Flow<String> = store.data.map { prefs ->
        prefs[apiUrlKey] ?: "http://10.0.2.2:3000/"
    }

    val lastSyncAtFlow: Flow<Long> = store.data.map { prefs ->
        prefs[lastSyncAtKey] ?: 0L
    }

    suspend fun setApiUrl(url: String) {
        store.edit { prefs ->
            prefs[apiUrlKey] = url
        }
    }

    suspend fun setLastSyncAt(ts: Long) {
        store.edit { prefs ->
            prefs[lastSyncAtKey] = ts
        }
    }
}
