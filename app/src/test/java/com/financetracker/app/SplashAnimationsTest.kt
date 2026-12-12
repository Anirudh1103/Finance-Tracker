package com.financetracker.app

import com.financetracker.app.ui.screens.splash.SplashAnimationSpec
import com.financetracker.app.ui.screens.splash.SplashLogoEntranceState
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class SplashAnimationsTest {

    @Test
    fun logoAnimationSpecStartsScaledDownAndEndsAtUnity() {
        assertTrue(SplashAnimationSpec.LOGO_INITIAL_SCALE in 0.5f..0.95f)
        assertEquals(1f, SplashAnimationSpec.LOGO_FINAL_SCALE, 0.0001f)
        assertTrue(SplashAnimationSpec.LOGO_FADE_DURATION_MS in 150..600)
    }

    @Test
    fun logoEntranceStateExposesExpectedFields() {
        val state = SplashLogoEntranceState(
            scale = 1f,
            alpha = 1f,
            hasCompleted = true
        )
        assertEquals(1f, state.scale, 0.0001f)
        assertEquals(1f, state.alpha, 0.0001f)
        assertTrue(state.hasCompleted)
    }
}
