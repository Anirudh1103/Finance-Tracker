package com.financetracker.app

import com.financetracker.app.ui.screens.splash.SplashExitSpec
import com.financetracker.app.ui.screens.splash.SplashExitVisualState
import com.financetracker.app.ui.screens.splash.splashDestinationEnterTransition
import com.financetracker.app.ui.screens.splash.splashDestinationExitTransition
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test

class SplashExitTransitionTest {

    @Test
    fun exitTransitionTimingsArePromptAndOverlapping() {
        assertTrue(SplashExitSpec.EXIT_DURATION_MS in 150..350)
        assertTrue(SplashExitSpec.DESTINATION_ENTER_DELAY_MS < SplashExitSpec.EXIT_DURATION_MS)
        assertTrue(SplashExitSpec.EXIT_TARGET_SCALE > 1f)
    }

    @Test
    fun exitTransitionBuildersReturnNonNullTransitions() {
        assertNotNull(splashDestinationExitTransition())
        assertNotNull(splashDestinationEnterTransition())
    }

    @Test
    fun exitVisualStateHoldsExpectedValues() {
        val resting = SplashExitVisualState(contentAlpha = 1f, contentScale = 1f)
        assertEquals(1f, resting.contentAlpha, 0.0001f)
        assertEquals(1f, resting.contentScale, 0.0001f)
    }
}
