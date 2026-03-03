package com.techun.dev.quizapp.view.core.navigation

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

sealed class Routes : NavKey {
    @Serializable
    object Home : Routes()

    @Serializable
    object Quiz : Routes()

    @Serializable
    object Ranking : Routes()

    @Serializable
    object About : Routes()

    @Serializable
    object Error : Routes()

    @Serializable
    object Settings : Routes()
}