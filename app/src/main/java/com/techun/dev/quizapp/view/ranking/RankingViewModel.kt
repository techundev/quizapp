package com.techun.dev.quizapp.view.ranking

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.techun.dev.quizapp.domain.models.UserScore
import com.techun.dev.quizapp.domain.usecases.GetTopScoresUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class RankingViewModel(
    private val getTopScores: GetTopScoresUseCase
) : ViewModel() {
    private val _uiState = MutableStateFlow(RankingUiState())
    val uiState: StateFlow<RankingUiState> = _uiState.asStateFlow()

    init {
        loadScore()
    }

    private fun loadScore() = viewModelScope.launch {
        getTopScores().collect { scores ->
            _uiState.update { it.copy(scores = scores) }
        }
    }

}

data class RankingUiState(
    val scores: List<UserScore> = emptyList()
)