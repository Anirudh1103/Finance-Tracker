package com.financetracker.app

import com.financetracker.app.domain.model.AuthStatus
import com.financetracker.app.domain.repository.StartupSessionRepository
import com.financetracker.app.ui.screens.splash.SplashUiState
import com.financetracker.app.ui.screens.splash.SplashViewModel
import kotlinx.coroutines.CompletableDeferred
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class SplashViewModelTest {

    private val testDispatcher = StandardTestDispatcher()

    @Before
    fun setUp() {
        Dispatchers.setMain(testDispatcher)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun waitsWhileStartupStateUnresolvedAndTransitionsImmediatelyWhenResolved() = runTest(testDispatcher) {
        val deferred = CompletableDeferred<AuthStatus>()
        val repository = object : StartupSessionRepository {
            override suspend fun resolveAuthStatus(): AuthStatus = deferred.await()
        }

        val viewModel = SplashViewModel(repository)
        advanceUntilIdle()

        assertEquals(SplashUiState.Loading, viewModel.uiState.value)

        deferred.complete(AuthStatus.Authenticated)
        advanceUntilIdle()

        val ready = viewModel.uiState.value as SplashUiState.Ready
        assertEquals(AuthStatus.Authenticated, ready.authStatus)
        assertFalse(ready.navigationHandled)
    }

    @Test
    fun onNavigationDispatchedIsIdempotentAndPreventsDuplicateNavigation() = runTest(testDispatcher) {
        val repository = object : StartupSessionRepository {
            override suspend fun resolveAuthStatus(): AuthStatus = AuthStatus.Unauthenticated
        }

        val viewModel = SplashViewModel(repository)
        advanceUntilIdle()

        val initialReady = viewModel.uiState.value as SplashUiState.Ready
        assertFalse(initialReady.navigationHandled)

        viewModel.onNavigationDispatched()
        val afterFirst = viewModel.uiState.value as SplashUiState.Ready
        assertTrue(afterFirst.navigationHandled)

        viewModel.onNavigationDispatched()
        val afterSecond = viewModel.uiState.value as SplashUiState.Ready
        assertEquals(afterFirst, afterSecond)
    }
}
