package com.techun.dev.quizapp.view.home

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.techun.dev.quizapp.domain.usecases.LoadQuestionUseCase
import kotlinx.coroutines.launch

class HomeViewModel(private val loadData: LoadQuestionUseCase) : ViewModel() {
    var isLoading by mutableStateOf(true)
        private set

    init {
        loadQuestions()
    }

    private fun loadQuestions() = viewModelScope.launch {
        loadData()
        isLoading = false
    }
}