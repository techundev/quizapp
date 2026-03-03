package com.techun.dev.quizapp.domain.usecases

import com.techun.dev.quizapp.domain.models.UserScore
import com.techun.dev.quizapp.domain.repository.QuizRepository
import kotlinx.coroutines.flow.Flow

class GetTopScoresUseCase(
    private val repository: QuizRepository
) {
    operator fun invoke(): Flow<List<UserScore>> = repository.getTopScores()
}