package com.techun.dev.quizapp.view.quiz

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.techun.dev.quizapp.domain.models.Question
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class QuizViewModel : ViewModel() {
    val mockQuestions = listOf(
        Question(
            id = 1,
            text = "What's the name of this artwork?",
            imageUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/f/f4/The_Kiss_-_Gustav_Klimt_-_Google_Art_Project.jpg/800px-The_Kiss_-_Gustav_Klimt_-_Google_Art_Project.jpg",
            options = listOf("The Starry Night", "American Gothic", "The Kiss", "The Last Supper"),
            correctAnswerIndex = 2
        ), Question(
            id = 2,
            text = "Who painted the Sistine Chapel ceiling?",
            imageUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/7/73/God_2_Creation_of_Adam.jpg/800px-God_2_Creation_of_Adam.jpg",
            options = listOf("Leonardo da Vinci", "Michelangelo", "Raphael", "Donatello"),
            correctAnswerIndex = 1
        ), Question(
            id = 3,
            text = "In which city is this museum located?",
            imageUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/a/a2/Louvre_Museum_Wikimedia_Commons.jpg/800px-Louvre_Museum_Wikimedia_Commons.jpg",
            options = listOf("London", "Rome", "Paris", "Madrid"),
            correctAnswerIndex = 2
        ), Question(
            id = 4,
            text = "What art movement is this painting from?",
            imageUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/e/ea/Van_Gogh_-_Starry_Night_-_Google_Art_Project.jpg/800px-Van_Gogh_-_Starry_Night_-_Google_Art_Project.jpg",
            options = listOf("Impressionism", "Post-Impressionism", "Surrealism", "Baroque"),
            correctAnswerIndex = 1
        ), Question(
            id = 5,
            text = "What is the name of this famous portrait?",
            imageUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/e/ec/Mona_Lisa_by_Leonardo_da_Vinci_from_C2RMF_retouched.jpg/600px-Mona_Lisa_by_Leonardo_da_Vinci_from_C2RMF_retouched.jpg",
            options = listOf(
                "The Girl with a Pearl Earring", "Mona Lisa", "The Birth of Venus", "Olympia"
            ),
            correctAnswerIndex = 1
        )
    )

    private val _uiState = MutableStateFlow(QuizUiState(questions = mockQuestions))
    val uiState: StateFlow<QuizUiState> = _uiState.asStateFlow()

    var totalScore by mutableStateOf(0)
        private set
    private var timerJob: Job? = null

    init {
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

        viewModelScope.launch {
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
        _uiState.update {
            QuizUiState(questions = mockQuestions)
        }
        totalScore = 0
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
    val isScoreSaved: Boolean = false
)