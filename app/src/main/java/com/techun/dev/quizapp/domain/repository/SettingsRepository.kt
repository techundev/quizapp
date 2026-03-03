package com.techun.dev.quizapp.domain.repository

import com.techun.dev.quizapp.domain.models.QuizSettings
import kotlinx.coroutines.flow.Flow

interface SettingsRepository {
    fun getSettings(): Flow<QuizSettings>
    suspend fun saveSettings(settings: QuizSettings)
}