package com.techun.dev.quizapp.domain.usecases

import com.techun.dev.quizapp.domain.repository.QuizRepository

class LoadQuestionUseCase(
    private val repository: QuizRepository
) {
    suspend operator fun invoke() {
        repository.loadQuestion()
    }
}