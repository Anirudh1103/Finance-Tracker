package com.financetracker.app.ui.navigation

import com.financetracker.app.domain.model.AuthStatus

/**
 * Navigation route constants for the Finance Tracker application graph.
 */
object AppRoutes {
    const val SPLASH = "splash"
    const val LOGIN = "login"
    const val DASHBOARD = "dashboard"
}

/**
 * Maps the startup [AuthStatus] to the destination that follows the splash screen.
 */
fun resolvePostSplashRoute(authStatus: AuthStatus): String {
    return when (authStatus) {
        AuthStatus.Authenticated -> AppRoutes.DASHBOARD
        AuthStatus.Unauthenticated -> AppRoutes.LOGIN
    }
}
