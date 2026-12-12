package com.financetracker.app.ui.screens.splash

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.financetracker.app.data.repository.DefaultStartupSessionRepository
import com.financetracker.app.domain.model.AuthStatus
import com.financetracker.app.domain.repository.StartupSessionRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

/**
 * Explicit startup readiness states exposed to the splash UI and router.
 */
sealed interface SplashUiState {
    data object Loading : SplashUiState

    data class Ready(
        val authStatus: AuthStatus,
        val navigationHandled: Boolean = false
    ) : SplashUiState
}

/**
 * Resolves required startup state immediately upon initialization without imposing
 * a fixed minimum splash timer, and guards against duplicate navigation dispatches.
 */
@HiltViewModel
class SplashViewModel @Inject constructor(
    private val sessionRepository: StartupSessionRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow<SplashUiState>(SplashUiState.Loading)
    val uiState: StateFlow<SplashUiState> = _uiState.asStateFlow()

    init {
        resolveStartupState()
    }

    private fun resolveStartupState() {
        viewModelScope.launch {
            val authStatus = sessionRepository.resolveAuthStatus()
            _uiState.value = SplashUiState.Ready(
                authStatus = authStatus,
                navigationHandled = false
            )
        }
    }

    /**
     * Marks the initial splash handoff as dispatched so subsequent recompositions or
     * lifecycle restarts do not trigger duplicate navigation.
     */
    fun onNavigationDispatched() {
        _uiState.update { current ->
            when (current) {
                is SplashUiState.Ready -> {
                    if (current.navigationHandled) current
                    else current.copy(navigationHandled = true)
                }
                SplashUiState.Loading -> current
            }
        }
    }

    companion object {
        fun provideFactory(
            sessionRepository: StartupSessionRepository = DefaultStartupSessionRepository()
        ): ViewModelProvider.Factory = object : ViewModelProvider.Factory {
            @Suppress("UNCHECKED_CAST")
            override fun <T : ViewModel> create(modelClass: Class<T>): T {
                require(modelClass.isAssignableFrom(SplashViewModel::class.java)) {
                    "Unknown ViewModel class: ${modelClass.name}"
                }
                return SplashViewModel(sessionRepository) as T
            }
        }
    }
}
