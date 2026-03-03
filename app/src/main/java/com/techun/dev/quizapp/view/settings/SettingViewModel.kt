package com.techun.dev.quizapp.view.settings

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.techun.dev.quizapp.domain.models.AppLanguage
import com.techun.dev.quizapp.domain.models.QuizMode
import com.techun.dev.quizapp.domain.models.QuizSettings
import com.techun.dev.quizapp.domain.usecases.GetSettingsUseCase
import com.techun.dev.quizapp.domain.usecases.SaveSettingsUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class SettingViewModel(
    private val getSettingsUseCase: GetSettingsUseCase,
    private val saveSettingsUseCase: SaveSettingsUseCase
) : ViewModel() {
    private val _uiState = MutableStateFlow(SettingsUiState())
    val uiState: StateFlow<SettingsUiState> = _uiState.asStateFlow()

    init {
        loadSettings()
    }

    private fun loadSettings() = viewModelScope.launch {
        getSettingsUseCase().collect { settings ->
            _uiState.update {
                it.copy(
                    selectedMode = settings.mode,
                    selectedCount = settings.questionCount,
                    selectedLanguage = settings.language
                )
            }
        }
    }

    fun saveSettings() = viewModelScope.launch {
        saveSettingsUseCase(
            QuizSettings(
                mode = _uiState.value.selectedMode,
                questionCount = _uiState.value.selectedCount,
                language = _uiState.value.selectedLanguage
            )
        )
        _uiState.update { it.copy(showSavedFeedback = true) }
    }

    fun onModeSelected(mode: QuizMode) {
        _uiState.update {
            it.copy(selectedMode = mode)
        }
    }

    fun onCountSelected(count: Int) {
        _uiState.update {
            it.copy(selectedCount = count)
        }
    }

    fun onLanguageSelected(language: AppLanguage) {
        _uiState.update {
            it.copy(selectedLanguage = language)
        }
    }

    fun onFeedbackShown() {
        _uiState.update {
            it.copy(showSavedFeedback = false)
        }
    }
}

data class SettingsUiState(
    val selectedMode: QuizMode = QuizMode.PRACTICE,
    val selectedCount: Int = 10,
    val selectedLanguage: AppLanguage = AppLanguage.SPANISH,
    val showSavedFeedback: Boolean = false,
    val errorMessage: String? = null
)