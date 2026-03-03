package com.techun.dev.quizapp.view.ranking

import androidx.lifecycle.ViewModel
import com.techun.dev.quizapp.domain.models.UserScore
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class RankingViewModel : ViewModel() {
    val mockRanking = listOf(
        UserScore(playerName = "Anakin_Sky", points = 95),
        UserScore(playerName = "Ahsoka_Tano", points = 88),
        UserScore(playerName = "DinDjarin", points = 82),
        UserScore(playerName = "GroguFan", points = 75),
        UserScore(playerName = "ObiWan_Kenobi", points = 70),
        UserScore(playerName = "Techun_Dev", points = 65),
        UserScore(playerName = "DroidLover", points = 58),
        UserScore(playerName = "KyloRen_99", points = 45),
        UserScore(playerName = "Rey_Skywalker", points = 30),
        UserScore(playerName = "Chewbacca", points = 12)
    )

    private val _uiState = MutableStateFlow(RankingUiState(scores = mockRanking))
    val uiState: StateFlow<RankingUiState> = _uiState.asStateFlow()

}

data class RankingUiState(
    val scores: List<UserScore> = emptyList()
)