package com.financetracker.app

import android.graphics.Color
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import com.financetracker.app.ui.navigation.FinanceTrackerNavHost
import com.financetracker.app.ui.theme.FinanceTrackerTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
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
            FinanceTrackerTheme {
                FinanceTrackerNavHost()
            }
        }
    }
}
