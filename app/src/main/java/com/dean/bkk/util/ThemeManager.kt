package com.dean.bkk.util

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.first

val Context.themeDataStore: DataStore<Preferences> by preferencesDataStore(name = "theme_settings")

class ThemeManager(private val context: Context) {
    private val THEME_KEY = booleanPreferencesKey("is_dark_mode")

    suspend fun getTheme(): Boolean {
        return context.themeDataStore.data.first()[THEME_KEY] ?: false
    }

    suspend fun toggleTheme() {
        context.themeDataStore.edit { preferences ->
            val current = preferences[THEME_KEY] ?: false
            preferences[THEME_KEY] = !current
        }
    }
}