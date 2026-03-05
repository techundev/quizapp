package com.techun.dev.quizapp.view.ranking

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.techun.dev.quizapp.R
import com.techun.dev.quizapp.view.core.components.QuizCenterAlignedTopAppBar
import com.techun.dev.quizapp.view.core.components.QuizText
import com.techun.dev.quizapp.view.ranking.components.QuizRankingItem
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun RankingScreen(
    rankingViewModel: RankingViewModel = koinViewModel(), onBackClick: () -> Unit
) {
    val uiState by rankingViewModel.uiState.collectAsStateWithLifecycle()

    Scaffold(
        topBar = {
            QuizCenterAlignedTopAppBar(
                title = stringResource(R.string.ranking_screen_top_scores),
                onBackClicked = { onBackClick() })
        }) { paddingValues ->
        if (uiState.scores.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
                    .background(MaterialTheme.colorScheme.background),
                contentAlignment = Alignment.Center
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.EmojiEvents,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.3f),
                        modifier = Modifier.size(64.dp)
                    )
                    QuizText(
                        text = stringResource(R.string.ranking_screen_empty_data),
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.5f)
                    )
                }
            }
        } else {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
                    .padding(horizontal = 16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                item { Spacer(modifier = Modifier.height(8.dp)) }

                itemsIndexed(uiState.scores) { index, score ->
                    QuizRankingItem(
                        position = index + 1,
                        name = score.playerName,
                        points = score.points
                    )
                }
            }
        }
    }
}

