package com.techun.dev.quizapp.di

import androidx.room.Room
import com.techun.dev.quizapp.data.QuizDatabase
import com.techun.dev.quizapp.data.QuizRepositoryImpl
import com.techun.dev.quizapp.domain.repository.QuizRepository
import com.techun.dev.quizapp.domain.usecases.GetQuestionUseCase
import com.techun.dev.quizapp.domain.usecases.GetTopScoresUseCase
import com.techun.dev.quizapp.domain.usecases.LoadQuestionUseCase
import com.techun.dev.quizapp.domain.usecases.SaveScoreUseCase
import com.techun.dev.quizapp.view.home.HomeViewModel
import com.techun.dev.quizapp.view.quiz.QuizViewModel
import com.techun.dev.quizapp.view.ranking.RankingViewModel
import com.techun.dev.quizapp.view.settings.SettingViewModel
import org.koin.android.ext.koin.androidContext
import org.koin.core.module.dsl.bind
import org.koin.core.module.dsl.factoryOf
import org.koin.core.module.dsl.singleOf
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

private const val QUIZ_DATABASE = "quiz_database"
val roomModule = module {
    single {
        Room.databaseBuilder(
            context = androidContext(),
            klass = QuizDatabase::class.java,
            name = QUIZ_DATABASE
        )
            .fallbackToDestructiveMigration(false)
            .build()
    }

    single {
        get<QuizDatabase>().questionDao()
    }
    single {
        get<QuizDatabase>().scoreDao()
    }
}

val quizModule = module {
    singleOf(::QuizRepositoryImpl) { bind<QuizRepository>() }
    factoryOf(::GetQuestionUseCase)
    factoryOf(::SaveScoreUseCase)
    viewModelOf(::QuizViewModel)
}

val rankingModule = module {
    factoryOf(::GetTopScoresUseCase)
    viewModelOf(::RankingViewModel)
}

val homeModule = module {
    factoryOf(::LoadQuestionUseCase)
    viewModelOf(::HomeViewModel)
}

val settingsModule = module {
    viewModelOf(::SettingViewModel)
}
