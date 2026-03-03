package com.techun.dev.quizapp.data.datastore

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey

import com.techun.dev.quizapp.domain.models.AppLanguage
import com.techun.dev.quizapp.domain.models.QuizMode
import com.techun.dev.quizapp.domain.models.QuizSettings
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map


class SettingsDataStore(private val dataStore: DataStore<Preferences>) {
    companion object {
        val KEY_MODE = stringPreferencesKey("quiz_mode")
        val KEY_COUNT = intPreferencesKey("question_count")
        val KEY_LANGUAGE = stringPreferencesKey("app_language")
    }

    val settingsFlow: Flow<QuizSettings> = dataStore.data.map { prefs ->
        QuizSettings(
            mode = QuizMode.valueOf(prefs[KEY_MODE] ?: QuizMode.PRACTICE.name),
            questionCount = prefs[KEY_COUNT] ?: 10,
            language = AppLanguage.valueOf(prefs[KEY_LANGUAGE] ?: AppLanguage.SPANISH.name)
        )
    }

    suspend fun saveSettings(settings: QuizSettings) {
        dataStore.edit { prefs ->
            prefs[KEY_MODE] = settings.mode.name
            prefs[KEY_COUNT] = settings.questionCount
            prefs[KEY_LANGUAGE] = settings.language.name
        }
    }
}