package com.techun.dev.quizapp.view.home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.techun.dev.quizapp.R
import com.techun.dev.quizapp.view.core.components.QuizButton
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun HomeScreen(
    homeViewModel: HomeViewModel = koinViewModel(),
    navigateToPlay: () -> Unit,
    navigateToRanking: () -> Unit,
    navigateToSettings: () -> Unit,
    navigateToAbout: () -> Unit
) {
    val isLoading = homeViewModel.isLoading

    Scaffold { paddingValues ->
        Box(
            modifier = Modifier
                .padding(paddingValues)
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background),
            contentAlignment = Alignment.Center
        ) {
            if (isLoading) {
                CircularProgressIndicator(color = MaterialTheme.colorScheme.primary)
            } else {
                Column(modifier = Modifier.fillMaxWidth()) {
                    QuizButton(text = stringResource(R.string.home_screen_action_play), onclick = { navigateToPlay() })
                    Spacer(modifier = Modifier.height(16.dp))
                    QuizButton(text = stringResource(R.string.home_screen_action_ranking), onclick = { navigateToRanking() })
                    Spacer(modifier = Modifier.height(16.dp))
                    QuizButton(text = stringResource(R.string.home_screen_action_settings), onclick = { navigateToSettings() })
                    Spacer(modifier = Modifier.height(16.dp))
                    QuizButton(text = stringResource(R.string.home_screen_action_about), onclick = { navigateToAbout() })
                }
            }
        }
    }
}