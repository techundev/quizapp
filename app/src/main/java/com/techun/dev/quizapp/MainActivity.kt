package com.techun.dev.quizapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.techun.dev.quizapp.domain.models.UserScore
import com.techun.dev.quizapp.ui.theme.QuizAppTheme
import com.techun.dev.quizapp.view.ranking.QuizRankingScreen

class MainActivity : ComponentActivity() {
    val mockRanking = listOf(
        UserScore(id = 1, playerName = "Anakin_Sky", points = 95),
        UserScore(id = 2, playerName = "Ahsoka_Tano", points = 88),
        UserScore(id = 3, playerName = "DinDjarin", points = 82),
        UserScore(id = 4, playerName = "GroguFan", points = 75),
        UserScore(id = 5, playerName = "ObiWan_Kenobi", points = 70),
        UserScore(id = 6, playerName = "Techun_Dev", points = 65),
        UserScore(id = 7, playerName = "DroidLover", points = 58),
        UserScore(id = 8, playerName = "KyloRen_99", points = 45),
        UserScore(id = 9, playerName = "Rey_Skywalker", points = 30),
        UserScore(id = 10, playerName = "Chewbacca", points = 12)
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            QuizAppTheme {
                QuizRankingScreen(
                    rankingList = mockRanking,
                    onBackClick = { }
                )
            }
        }
    }
}