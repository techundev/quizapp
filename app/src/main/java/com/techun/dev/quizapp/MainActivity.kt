package com.techun.dev.quizapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.lifecycle.lifecycleScope
import com.techun.dev.quizapp.ui.theme.QuizAppTheme
import com.techun.dev.quizapp.view.core.navigation.NavigationWrapper
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    private var isReady = false
    override fun onCreate(savedInstanceState: Bundle?) {
        val splashScreen = installSplashScreen()
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        splashScreen.setKeepOnScreenCondition {
            !isReady
        }

        lifecycleScope.launch {
            delay(2000)
            isReady = true
        }

        setContent {
            QuizAppTheme {
                NavigationWrapper()
            }
        }
    }
}