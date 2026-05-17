package com.nammaskill.app.data.local

import android.content.Context
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringSetPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

private val Context.dataStore by preferencesDataStore(name = "user_preferences")

@Singleton
class FavoriteTradeManager @Inject constructor(
    @ApplicationContext private val context: Context
) {
    private val FAVORITE_TRADES = stringSetPreferencesKey("favorite_trades")
    private val NOTIFICATIONS_ENABLED = booleanPreferencesKey("notifications_enabled")

    val favoriteTrades: Flow<Set<String>> = context.dataStore.data.map { preferences ->
        preferences[FAVORITE_TRADES] ?: emptySet()
    }

    suspend fun updateFavoriteTrades(trades: Set<String>) {
        context.dataStore.edit { preferences ->
            preferences[FAVORITE_TRADES] = trades
        }
    }

    val isNotificationsEnabled: Flow<Boolean> = context.dataStore.data.map { preferences ->
        preferences[NOTIFICATIONS_ENABLED] ?: true
    }

    suspend fun setNotificationsEnabled(enabled: Boolean) {
        context.dataStore.edit { preferences ->
            preferences[NOTIFICATIONS_ENABLED] = enabled
        }
    }
}
