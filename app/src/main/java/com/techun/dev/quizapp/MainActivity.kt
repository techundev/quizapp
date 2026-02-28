package com.techun.dev.quizapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.techun.dev.quizapp.domain.models.Question
import com.techun.dev.quizapp.ui.theme.QuizAppTheme
import com.techun.dev.quizapp.view.quiz.QuizScreen

class MainActivity : ComponentActivity() {
//    val mockRanking = listOf(
//        UserScore(id = 1, playerName = "Anakin_Sky", points = 95),
//        UserScore(id = 2, playerName = "Ahsoka_Tano", points = 88),
//        UserScore(id = 3, playerName = "DinDjarin", points = 82),
//        UserScore(id = 4, playerName = "GroguFan", points = 75),
//        UserScore(id = 5, playerName = "ObiWan_Kenobi", points = 70),
//        UserScore(id = 6, playerName = "Techun_Dev", points = 65),
//        UserScore(id = 7, playerName = "DroidLover", points = 58),
//        UserScore(id = 8, playerName = "KyloRen_99", points = 45),
//        UserScore(id = 9, playerName = "Rey_Skywalker", points = 30),
//        UserScore(id = 10, playerName = "Chewbacca", points = 12)
//    )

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

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            QuizAppTheme {
                QuizScreen(
                    currentQuestion = mockQuestions[2],
                    currentIndex = 2,
                    totalQuestions = mockQuestions.size,
                    remainingTime = 30,
                    onBackClick = { },
                    onOptionSelected = {})
            }
        }
    }
}