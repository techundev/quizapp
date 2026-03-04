package com.techun.dev.quizapp.data.datastore.settings

import com.techun.dev.quizapp.domain.models.QuizSettings
import com.techun.dev.quizapp.domain.repository.SettingsRepository
import kotlinx.coroutines.flow.Flow

class SettingsRepositoryImpl(
    private val dataStore: SettingsDataStore
) : SettingsRepository {
    override fun getSettings(): Flow<QuizSettings> = dataStore.settingsFlow

    override suspend fun saveSettings(settings: QuizSettings) {
        dataStore.saveSettings(settings)
    }
}