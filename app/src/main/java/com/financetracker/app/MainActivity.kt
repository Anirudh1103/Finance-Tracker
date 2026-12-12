package com.financetracker.app

import android.graphics.Color
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.getValue
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.financetracker.app.ui.screens.splash.SplashScreen
import com.financetracker.app.ui.screens.splash.SplashUiState
import com.financetracker.app.ui.screens.splash.SplashViewModel
import com.financetracker.app.ui.theme.FinanceTrackerTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        val androidSplash = installSplashScreen()
        super.onCreate(savedInstanceState)

        androidSplash.setOnExitAnimationListener { splashProvider ->
            splashProvider.view
                .animate()
                .alpha(0f)
                .setDuration(150L)
                .withEndAction { splashProvider.remove() }
                .start()
        }

        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.dark(Color.TRANSPARENT),
            navigationBarStyle = SystemBarStyle.dark(Color.TRANSPARENT)
        )

        setContent {
            val splashViewModel: SplashViewModel = viewModel(
                factory = SplashViewModel.provideFactory()
            )
            val uiState by splashViewModel.uiState.collectAsStateWithLifecycle()

            FinanceTrackerTheme {
                SplashScreen(
                    isExiting = uiState is SplashUiState.Ready
                )
            }
        }
    }
}
