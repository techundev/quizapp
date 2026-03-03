package com.techun.dev.quizapp.domain.usecases

import com.techun.dev.quizapp.domain.models.QuizSettings
import com.techun.dev.quizapp.domain.repository.SettingsRepository

class SaveSettingsUseCase(private val settingsRepository: SettingsRepository) {
    suspend operator fun invoke(settings: QuizSettings) = settingsRepository.saveSettings(settings)
}