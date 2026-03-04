package com.techun.dev.quizapp.view.home

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.techun.dev.quizapp.domain.models.GreetingsType
import com.techun.dev.quizapp.domain.usecases.GetGreetingsMessageUseCase
import com.techun.dev.quizapp.domain.usecases.LoadQuestionUseCase
import kotlinx.coroutines.launch

class HomeViewModel(
    private val loadData: LoadQuestionUseCase,
    private val getGreetingsMessageUseCase: GetGreetingsMessageUseCase
) : ViewModel() {
    var isLoading by mutableStateOf(true)
        private set

    var greetingsType by mutableStateOf(GreetingsType.WELCOME)
        private set

    init {
        loadQuestions()
    }

    private fun loadQuestions() = viewModelScope.launch {
        greetingsType = getGreetingsMessageUseCase()
        loadData()
        isLoading = false
    }
}