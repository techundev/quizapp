package com.techun.dev.quizapp.data.datastore.greetings

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class GreetingsDataStore(private val dataStore: DataStore<Preferences>) {

    companion object {
        val KEY_LAST_OPEN_DATE = stringPreferencesKey("last_open_date")
    }

    val lastOpenDateFlow: Flow<String?> = dataStore.data.map { prefs ->
        prefs[KEY_LAST_OPEN_DATE]
    }

    suspend fun saveLastOpenDate(date: String) {
        dataStore.edit { prefs ->
            prefs[KEY_LAST_OPEN_DATE] = date
        }
    }
}