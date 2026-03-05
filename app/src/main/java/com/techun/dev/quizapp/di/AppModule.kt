package com.techun.dev.quizapp.di

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.PreferenceDataStoreFactory
import androidx.datastore.preferences.core.Preferences
import androidx.room.Room
import com.techun.dev.quizapp.data.database.QuizDatabase
import com.techun.dev.quizapp.data.database.QuizRepositoryImpl
import com.techun.dev.quizapp.data.datastore.greetings.GreetingsDataStore
import com.techun.dev.quizapp.data.datastore.greetings.GreetingsRepositoryImpl
import com.techun.dev.quizapp.data.datastore.settings.SettingsDataStore
import com.techun.dev.quizapp.data.datastore.settings.SettingsRepositoryImpl
import com.techun.dev.quizapp.domain.repository.GreetingsRepository
import com.techun.dev.quizapp.domain.repository.QuizRepository
import com.techun.dev.quizapp.domain.repository.SettingsRepository
import com.techun.dev.quizapp.domain.usecases.GetQuestionUseCase
import com.techun.dev.quizapp.domain.usecases.GetSettingsUseCase
import com.techun.dev.quizapp.domain.usecases.GetTopScoresUseCase
import com.techun.dev.quizapp.domain.usecases.GetGreetingsMessageUseCase
import com.techun.dev.quizapp.domain.usecases.LoadQuestionUseCase
import com.techun.dev.quizapp.domain.usecases.SaveScoreUseCase
import com.techun.dev.quizapp.domain.usecases.SaveSettingsUseCase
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
            context = androidContext(), klass = QuizDatabase::class.java, name = QUIZ_DATABASE
        ).fallbackToDestructiveMigration(false).build()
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
    single {
        GreetingsDataStore(
            dataStore = androidContext().provideQuizSettingsDataStore("greetings_data")
        )
    }
    singleOf(::GreetingsRepositoryImpl) { bind<GreetingsRepository>() }
    factoryOf(::GetGreetingsMessageUseCase)
    factoryOf(::LoadQuestionUseCase)
    viewModelOf(::HomeViewModel)
}

val settingsModule = module {
    single {
        SettingsDataStore(
            dataStore = androidContext().provideQuizSettingsDataStore("quiz_settings")
        )
    }

    singleOf(::SettingsRepositoryImpl) { bind<SettingsRepository>() }
    factoryOf(::GetSettingsUseCase)
    factoryOf(::SaveSettingsUseCase)
    viewModelOf(::SettingViewModel)
}

fun Context.provideQuizSettingsDataStore(name: String): DataStore<Preferences> {
    return PreferenceDataStoreFactory.create(
        produceFile = {
            filesDir.resolve("datastore/$name.preferences_pb")
        })
}