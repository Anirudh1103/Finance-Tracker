package com.financetracker.app

import com.financetracker.app.ui.screens.splash.MAX_AMBIENT_GLOW_ALPHA
import com.financetracker.app.ui.screens.splash.MIN_AMBIENT_GLOW_ALPHA
import com.financetracker.app.ui.screens.splash.computeAmbientGlowAlpha
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class SplashBackgroundTest {

    @Test
    fun ambientGlowAlphaStaysWithinRestrainedBounds() {
        assertEquals(MIN_AMBIENT_GLOW_ALPHA, computeAmbientGlowAlpha(-0.5f), 0.0001f)
        assertEquals(MIN_AMBIENT_GLOW_ALPHA, computeAmbientGlowAlpha(0f), 0.0001f)
        assertEquals(MAX_AMBIENT_GLOW_ALPHA, computeAmbientGlowAlpha(1f), 0.0001f)
        assertEquals(MAX_AMBIENT_GLOW_ALPHA, computeAmbientGlowAlpha(1.5f), 0.0001f)
        assertTrue(MAX_AMBIENT_GLOW_ALPHA <= 0.15f)
    }
}
