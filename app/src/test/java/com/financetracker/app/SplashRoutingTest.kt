package com.financetracker.app

import com.financetracker.app.domain.model.AuthStatus
import com.financetracker.app.ui.navigation.AppRoutes
import com.financetracker.app.ui.navigation.resolvePostSplashRoute
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotEquals
import org.junit.Test

class SplashRoutingTest {

    @Test
    fun signedOutUsersRouteToLogin() {
        assertEquals(AppRoutes.LOGIN, resolvePostSplashRoute(AuthStatus.Unauthenticated))
    }

    @Test
    fun signedInUsersRouteToDashboard() {
        assertEquals(AppRoutes.DASHBOARD, resolvePostSplashRoute(AuthStatus.Authenticated))
    }

    @Test
    fun splashRouteIsDistinctFromPostSplashDestinations() {
        assertNotEquals(AppRoutes.SPLASH, AppRoutes.LOGIN)
        assertNotEquals(AppRoutes.SPLASH, AppRoutes.DASHBOARD)
    }
}
