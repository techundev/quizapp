package com.techun.dev.quizapp.data.datastore

import com.techun.dev.quizapp.domain.models.QuizSettings
import com.techun.dev.quizapp.domain.repository.SettingsRepository
import kotlinx.coroutines.flow.Flow

class SettingsRepositoryImpl(
    private val dataStore: SettingsDataStore
) : SettingsRepository {
    override fun getSettings(): Flow<QuizSettings> {
        TODO("Not yet implemented")
    }

    override suspend fun saveSettings(settings: QuizSettings) {
        TODO("Not yet implemented")
    }
}