package com.techun.dev.quizapp.domain.repository

import com.techun.dev.quizapp.domain.models.Question
import com.techun.dev.quizapp.domain.models.UserScore

interface QuizRepository {
    suspend fun getRandomQuestions(): List<Question>
    suspend fun loadQuestion()
    suspend fun saveScore(userScore: UserScore)
}