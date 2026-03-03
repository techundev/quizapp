package com.techun.dev.quizapp.domain.usecases

import com.techun.dev.quizapp.domain.models.UserScore
import com.techun.dev.quizapp.domain.repository.QuizRepository

class SaveScoreUseCase(
    private val repository: QuizRepository
) {
    suspend operator fun invoke(userScore: UserScore) = repository.saveScore(userScore)
}