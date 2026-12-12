package com.financetracker.app.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.financetracker.app.data.repository.DefaultStartupSessionRepository
import com.financetracker.app.domain.repository.StartupSessionRepository
import com.financetracker.app.ui.screens.DashboardScreen
import com.financetracker.app.ui.screens.auth.LoginScreen
import com.financetracker.app.ui.screens.splash.SplashScreen
import com.financetracker.app.ui.screens.splash.SplashUiState
import com.financetracker.app.ui.screens.splash.SplashViewModel
import com.financetracker.app.ui.screens.splash.splashDestinationEnterTransition
import com.financetracker.app.ui.screens.splash.splashDestinationExitTransition

/**
 * Root Navigation Compose host starting at the branded splash destination and routing
 * to Login or Dashboard once startup auth state resolves, popping splash from the back stack.
 */
@Composable
fun FinanceTrackerNavHost(
    modifier: Modifier = Modifier,
    navController: NavHostController = rememberNavController(),
    sessionRepository: StartupSessionRepository = DefaultStartupSessionRepository()
) {
    NavHost(
        navController = navController,
        startDestination = AppRoutes.SPLASH,
        modifier = modifier
    ) {
        composable(
            route = AppRoutes.SPLASH,
            exitTransition = { splashDestinationExitTransition() }
        ) {
            val splashViewModel: SplashViewModel = viewModel(
                factory = SplashViewModel.provideFactory(sessionRepository)
            )
            val uiState by splashViewModel.uiState.collectAsStateWithLifecycle()

            LaunchedEffect(uiState) {
                val readyState = uiState as? SplashUiState.Ready ?: return@LaunchedEffect
                if (readyState.navigationHandled) return@LaunchedEffect

                val targetRoute = resolvePostSplashRoute(readyState.authStatus)
                splashViewModel.onNavigationDispatched()
                navController.navigate(targetRoute) {
                    popUpTo(AppRoutes.SPLASH) {
                        inclusive = true
                    }
                    launchSingleTop = true
                }
            }

            SplashScreen(
                isExiting = uiState is SplashUiState.Ready
            )
        }

        composable(
            route = AppRoutes.LOGIN,
            enterTransition = { splashDestinationEnterTransition() }
        ) {
            LoginScreen(
                onContinueToDashboard = {
                    navController.navigate(AppRoutes.DASHBOARD) {
                        popUpTo(AppRoutes.LOGIN) {
                            inclusive = true
                        }
                        launchSingleTop = true
                    }
                }
            )
        }

        composable(
            route = AppRoutes.DASHBOARD,
            enterTransition = { splashDestinationEnterTransition() }
        ) {
            DashboardScreen()
        }
    }
}
