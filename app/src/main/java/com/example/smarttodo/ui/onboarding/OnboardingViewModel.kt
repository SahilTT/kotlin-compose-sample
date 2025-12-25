package com.example.smarttodo.ui.onboarding

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.smarttodo.SmartToDoApplication
import com.example.smarttodo.data.preference.UserPreferences
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class OnboardingViewModel(private val userPreferences: UserPreferences) : ViewModel() {

    val startDestination: StateFlow<String> = userPreferences.isOnboardingCompleted
        .map { completed ->
            if (completed) "task_list" else "onboarding"
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = "loading"
        )

    fun completeOnboarding() {
        viewModelScope.launch {
            userPreferences.saveOnboardingCompleted(true)
        }
    }

    companion object {
        val Factory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val application = (this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY] as SmartToDoApplication)
                OnboardingViewModel(application.container.userPreferences)
            }
        }
    }
}
