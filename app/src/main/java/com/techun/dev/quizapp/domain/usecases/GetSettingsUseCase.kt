package com.techun.dev.quizapp.domain.usecases

import com.techun.dev.quizapp.domain.models.QuizSettings
import com.techun.dev.quizapp.domain.repository.SettingsRepository
import kotlinx.coroutines.flow.Flow

class GetSettingsUseCase(private val settingsRepository: SettingsRepository) {
    operator fun invoke(): Flow<QuizSettings> = settingsRepository.getSettings()
}