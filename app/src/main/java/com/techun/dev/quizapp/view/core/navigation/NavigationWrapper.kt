package com.techun.dev.quizapp.view.core.navigation

import androidx.compose.runtime.Composable
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import com.techun.dev.quizapp.view.about.AboutScreen
import com.techun.dev.quizapp.view.core.ex.back
import com.techun.dev.quizapp.view.core.ex.navigateAndClear
import com.techun.dev.quizapp.view.core.ex.navigateTo
import com.techun.dev.quizapp.view.core.navigation.Routes.About
import com.techun.dev.quizapp.view.core.navigation.Routes.Error
import com.techun.dev.quizapp.view.core.navigation.Routes.Home
import com.techun.dev.quizapp.view.core.navigation.Routes.Quiz
import com.techun.dev.quizapp.view.core.navigation.Routes.Ranking
import com.techun.dev.quizapp.view.core.navigation.Routes.Settings
import com.techun.dev.quizapp.view.home.HomeScreen
import com.techun.dev.quizapp.view.quiz.QuizScreen
import com.techun.dev.quizapp.view.ranking.RankingScreen
import com.techun.dev.quizapp.view.settings.SettingScreen

@Composable
fun NavigationWrapper() {
    val backStack = rememberNavBackStack(Home)

    NavDisplay(
        backStack = backStack,
        onBack = {
            backStack.back()
        },
        entryProvider = entryProvider {
            entry<Home> {
                HomeScreen(
                    navigateToPlay = {
                        backStack.navigateTo(Quiz)
                    },
                    navigateToRanking = {
                        backStack.navigateTo(Ranking)
                    },
                    navigateToSettings = {
                        backStack.navigateTo(Settings)
                    },
                    navigateToAbout = {
                        backStack.navigateTo(About)
                    })
            }
            entry<Quiz> {
                QuizScreen(
                    onNavigateToRanking = {
                        backStack.navigateAndClear(Ranking)
                    },
                    onBackClick = {
                        backStack.back()
                    }
                )
            }
            entry<Ranking> {
                RankingScreen(
                    onBackClick = {
                        backStack.back()
                    }
                )
            }
            entry<Settings> {
                SettingScreen(
//                    onBackClick = {
//                        backStack.back()
//                    }
                )
            }
            entry<About> {
                AboutScreen(
                    onBackClick = {
                        backStack.back()
                    }
                )
            }
            entry<Error> { }
        }
    )
}