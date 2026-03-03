package com.techun.dev.quizapp.view.settings

import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import com.techun.dev.quizapp.view.core.components.QuizTopAppBar

@Composable
fun SettingScreen(
    onBackClick: () -> Unit
) {
    Scaffold(
        topBar = {
            QuizTopAppBar(onBackClicked = { onBackClick() })
        }) { paddingValues ->


    }
}