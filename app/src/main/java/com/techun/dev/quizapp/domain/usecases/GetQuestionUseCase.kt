package com.techun.dev.quizapp.domain.usecases

import com.techun.dev.quizapp.domain.models.Question
import com.techun.dev.quizapp.domain.repository.QuizRepository

class GetQuestionUseCase(
    private val repository: QuizRepository
) {
    suspend operator fun invoke(count: Int = 10): List<Question> {

        return  repository.getRandomQuestions(count)
    }
}