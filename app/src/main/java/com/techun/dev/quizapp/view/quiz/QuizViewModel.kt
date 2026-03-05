package com.techun.dev.quizapp.view.quiz

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.techun.dev.quizapp.domain.models.Question
import com.techun.dev.quizapp.domain.models.UserScore
import com.techun.dev.quizapp.domain.usecases.GetQuestionUseCase
import com.techun.dev.quizapp.domain.usecases.GetSettingsUseCase
import com.techun.dev.quizapp.domain.usecases.SaveScoreUseCase
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch


class QuizViewModel(
    private val getSettingsUseCase: GetSettingsUseCase,
    private val getQuestion: GetQuestionUseCase,
    private val saveScoreUseCase: SaveScoreUseCase
) : ViewModel() {
    private val _uiState = MutableStateFlow(QuizUiState())
    val uiState: StateFlow<QuizUiState> = _uiState.asStateFlow()

    private var timerJob: Job? = null
    private var feedbackJob: Job? = null

    fun loadQuestions() {
        viewModelScope.launch {
            val settings = getSettingsUseCase().first()
            val questions = getQuestion(settings.questionCount)
            _uiState.update {
                it.copy(
                    questions = questions,
                    isLoading = false,
                    timeLeft = settings.mode.timeSeconds,
                    questionTime = settings.mode.timeSeconds
                )
            }
            startTimer()
        }
    }

    private fun startTimer() {
        timerJob?.cancel()
        timerJob = viewModelScope.launch {
            while (_uiState.value.timeLeft > 0) {
                delay(1000)
                _uiState.update { it.copy(timeLeft = it.timeLeft - 1) }
            }
            onTimeOut()
        }
    }

    private fun onTimeOut() {
        onOptionSelected(-1)
    }

    fun onOptionSelected(optionIndex: Int) {
        if (_uiState.value.isShowingFeedback) return

        timerJob?.cancel()

        val currentQuestion = _uiState.value.questions[_uiState.value.currentIndex]
        val isCorrect = optionIndex == currentQuestion.correctAnswerIndex

        if (isCorrect) {
            _uiState.update { it.copy(totalScore = it.totalScore + it.timeLeft) }
        }

        _uiState.update {
            it.copy(
                selectedOptionIndex = optionIndex, isShowingFeedback = true
            )
        }

        feedbackJob?.cancel()
        feedbackJob = viewModelScope.launch {
            delay(2000)
            goToNextQuestion()
        }
    }

    private fun goToNextQuestion() {
        val state = _uiState.value

        if (state.currentIndex < state.questions.size - 1) {
            _uiState.update {
                it.copy(
                    currentIndex = it.currentIndex + 1,
                    timeLeft = state.questionTime,
                    selectedOptionIndex = null,
                    isShowingFeedback = false
                )
            }
            startTimer()
        } else {
            _uiState.update {
                it.copy(
                    isQuizFinished = true, isShowingFeedback = false
                )
            }
        }
    }

    fun saveScore() = viewModelScope.launch {
        runCatching {
            saveScoreUseCase(
                UserScore(
                    playerName = _uiState.value.playerName,
                    points = _uiState.value.totalScore
                )
            )
        }.onSuccess {
            _uiState.update {
                it.copy(
                    isScoreSaved = true, errorMessage = null
                )
            }
        }.onFailure {
            _uiState.update { it.copy(errorMessage = "Error al guardar") }
        }


    }

    fun resetQuiz() {
        timerJob?.cancel()
        feedbackJob?.cancel()
        val questionTime = _uiState.value.questionTime
        _uiState.update {
            QuizUiState(
                timeLeft = questionTime,
                questionTime = questionTime
            )
        }
    }

    fun onExitRequested() {
        timerJob?.cancel()
        feedbackJob?.cancel()
        _uiState.update { it.copy(showExitDialog = true) }
    }

    fun onExitDismissed() {
        _uiState.update { it.copy(showExitDialog = false) }
        if (!_uiState.value.isQuizFinished) startTimer()
    }

    fun onPlayerNameChanged(playerName: String) {
        _uiState.update { state ->
            state.copy(playerName = playerName)
        }
    }
}

data class QuizUiState(
    val questions: List<Question> = emptyList(),
    val playerName: String = "",
    val errorMessage: String? = null,
    val currentIndex: Int = 0,
    val timeLeft: Int = 0,
    val totalScore: Int = 0,
    val questionTime: Int = 0,
    val selectedOptionIndex: Int? = null,
    val isQuizFinished: Boolean = false,
    val isShowingFeedback: Boolean = false,
    val isScoreSaved: Boolean = false,
    val isLoading: Boolean = true,
    val showExitDialog: Boolean = false
)