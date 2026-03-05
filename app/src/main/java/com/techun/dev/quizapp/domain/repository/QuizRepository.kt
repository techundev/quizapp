package com.techun.dev.quizapp.domain.repository

import com.techun.dev.quizapp.domain.models.Question
import com.techun.dev.quizapp.domain.models.UserScore
import kotlinx.coroutines.flow.Flow

interface QuizRepository {
    suspend fun getRandomQuestions(count: Int): List<Question>
    suspend fun loadQuestion()
    suspend fun saveScore(userScore: UserScore)

    fun getTopScores(): Flow<List<UserScore>>
}