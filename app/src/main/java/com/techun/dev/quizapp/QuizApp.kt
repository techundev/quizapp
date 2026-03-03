package com.techun.dev.quizapp

import android.app.Application
import com.techun.dev.quizapp.di.homeModule
import com.techun.dev.quizapp.di.quizModule
import com.techun.dev.quizapp.di.rankingModule
import com.techun.dev.quizapp.di.roomModule
import com.techun.dev.quizapp.di.settingsModule
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.startKoin

class QuizApp : Application() {
    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidLogger()
            androidContext(this@QuizApp)
            modules(
                roomModule,
                homeModule,
                quizModule,
                rankingModule,
                settingsModule
            )
        }
    }
}