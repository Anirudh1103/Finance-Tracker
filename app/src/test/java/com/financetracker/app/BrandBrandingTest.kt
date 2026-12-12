package com.financetracker.app

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.luminance
import com.financetracker.app.ui.theme.BrandAccentMint
import com.financetracker.app.ui.theme.BrandOnSplashPrimary
import com.financetracker.app.ui.theme.BrandOnSplashSecondary
import com.financetracker.app.ui.theme.SplashGradientEnd
import com.financetracker.app.ui.theme.SplashGradientMid
import com.financetracker.app.ui.theme.SplashGradientStart
import org.junit.Assert.assertTrue
import org.junit.Test
import kotlin.math.max
import kotlin.math.min

class BrandBrandingTest {

    @Test
    fun splashForegroundColorsHaveWcagContrastAgainstGradientStops() {
        val backgroundStops = listOf(SplashGradientStart, SplashGradientMid, SplashGradientEnd)
        val foregroundColors = listOf(BrandOnSplashPrimary, BrandOnSplashSecondary, BrandAccentMint)

        for (bg in backgroundStops) {
            for (fg in foregroundColors) {
                val ratio = contrastRatio(fg, bg)
                assertTrue(
                    "Expected contrast >= 4.5 between $fg and $bg, got $ratio",
                    ratio >= 4.5
                )
            }
        }
    }

    private fun contrastRatio(first: Color, second: Color): Double {
        val l1 = first.luminance().toDouble()
        val l2 = second.luminance().toDouble()
        val lighter = max(l1, l2)
        val darker = min(l1, l2)
        return (lighter + 0.05) / (darker + 0.05)
    }
}
