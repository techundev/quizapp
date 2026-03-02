package com.techun.dev.quizapp.di

import com.techun.dev.quizapp.data.QuizRepositoryImpl
import com.techun.dev.quizapp.domain.repository.QuizRepository
import com.techun.dev.quizapp.domain.usecases.GetQuestionUseCase
import com.techun.dev.quizapp.view.quiz.QuizViewModel
import org.koin.core.module.dsl.bind
import org.koin.core.module.dsl.factoryOf
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val quizModule = module {
    factoryOf(::QuizRepositoryImpl) { bind<QuizRepository>() }
    factoryOf(::GetQuestionUseCase)
    viewModelOf(::QuizViewModel)
}
