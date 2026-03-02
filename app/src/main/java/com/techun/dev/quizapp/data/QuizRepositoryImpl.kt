package com.techun.dev.quizapp.data

import com.techun.dev.quizapp.domain.models.Question
import com.techun.dev.quizapp.domain.models.UserScore
import com.techun.dev.quizapp.domain.repository.QuizRepository

class QuizRepositoryImpl : QuizRepository {
    override suspend fun getRandomQuestions(): List<Question> {
        val mockQuestions = listOf(
            Question(
                id = 1,
                text = "What's the name of this artwork?",
                imageUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/f/f4/The_Kiss_-_Gustav_Klimt_-_Google_Art_Project.jpg/800px-The_Kiss_-_Gustav_Klimt_-_Google_Art_Project.jpg",
                options = listOf(
                    "The Starry Night", "American Gothic", "The Kiss", "The Last Supper"
                ),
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

        return mockQuestions
    }

    override suspend fun saveScore(userScore: UserScore) {
        TODO("Not yet implemented")
    }
}