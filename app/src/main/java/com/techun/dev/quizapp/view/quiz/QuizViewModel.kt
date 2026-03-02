package com.techun.dev.quizapp.view.quiz

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.techun.dev.quizapp.domain.models.Question
import com.techun.dev.quizapp.domain.usecases.GetQuestionUseCase
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class QuizViewModel(private val getQuestion: GetQuestionUseCase) : ViewModel() {
    private val _uiState = MutableStateFlow(QuizUiState())
    val uiState: StateFlow<QuizUiState> = _uiState.asStateFlow()

    var totalScore by mutableStateOf(0)
        private set
    private var timerJob: Job? = null
    private var feedbackJob: Job? = null

    fun loadQuestions() = viewModelScope.launch {
        val questions = getQuestion()
        _uiState.update {
            it.copy(
                questions = questions,
                isLoading = false
            )
        }
        startTimer()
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
        timerJob?.cancel()

        val currentQuestion = _uiState.value.questions[_uiState.value.currentIndex]
        val isCorrect = optionIndex == currentQuestion.correctAnswerIndex

        if (isCorrect) {
            totalScore += _uiState.value.timeLeft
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
                    timeLeft = 5,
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

    fun saveScore(playerName: String) {
        _uiState.update {
            it.copy(
                isScoreSaved = true
            )
        }
    }

    fun resetQuiz() {
        timerJob?.cancel()
        feedbackJob?.cancel()
        totalScore = 0
        _uiState.update {
            QuizUiState()
        }
    }

    fun onExitRequested() {
        timerJob?.cancel()
        feedbackJob?.cancel()
        _uiState.update { it.copy(showExitDialog = true) }
    }

    fun onExitDismissed() {
        _uiState.update { it.copy(showExitDialog = false) }
        startTimer()
    }
}

data class QuizUiState(
    val questions: List<Question> = emptyList(),
    val currentIndex: Int = 0,
    val timeLeft: Int = 5,
    val isQuizFinished: Boolean = false,
    val selectedOptionIndex: Int? = null,
    val isShowingFeedback: Boolean = false,
    val isScoreSaved: Boolean = false,
    val isLoading: Boolean = true,
    val showExitDialog: Boolean = false
)