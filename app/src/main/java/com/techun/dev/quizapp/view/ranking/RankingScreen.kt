package com.techun.dev.quizapp.view.ranking

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.techun.dev.quizapp.domain.models.UserScore
import com.techun.dev.quizapp.view.ranking.components.QuizRankingItem
import com.techun.dev.quizapp.view.ranking.components.QuizTopAppBar

@Composable
fun QuizRankingScreen(
    rankingList: List<UserScore>,
    onBackClick: () -> Unit
) {
    Scaffold(
        topBar = { QuizTopAppBar(onBackClicked = {}) }) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item { Spacer(modifier = Modifier.height(8.dp)) }

            itemsIndexed(rankingList) { index, score ->
                QuizRankingItem(
                    position = index + 1, name = score.playerName, points = score.points
                )
            }
        }
    }
}

