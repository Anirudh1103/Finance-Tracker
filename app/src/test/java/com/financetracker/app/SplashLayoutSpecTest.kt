package com.financetracker.app

import androidx.compose.ui.unit.dp
import com.financetracker.app.ui.screens.splash.resolveSplashLayoutMetrics
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class SplashLayoutSpecTest {

    @Test
    fun compactViewportUsesCompactLogoAndPadding() {
        val metrics = resolveSplashLayoutMetrics(maxWidth = 320.dp, maxHeight = 568.dp)

        assertTrue(metrics.isCompactViewport)
        assertEquals(80.dp, metrics.logoSize)
        assertEquals(24.dp, metrics.horizontalPadding)
    }

    @Test
    fun standardPhoneUsesDefaultMetrics() {
        val metrics = resolveSplashLayoutMetrics(maxWidth = 411.dp, maxHeight = 891.dp)

        assertFalse(metrics.isCompactViewport)
        assertEquals(100.dp, metrics.logoSize)
        assertEquals(32.dp, metrics.horizontalPadding)
    }

    @Test
    fun expandedTabletScalesUpLogoAndPadding() {
        val metrics = resolveSplashLayoutMetrics(maxWidth = 840.dp, maxHeight = 900.dp)

        assertFalse(metrics.isCompactViewport)
        assertEquals(120.dp, metrics.logoSize)
        assertEquals(48.dp, metrics.horizontalPadding)
    }
}
