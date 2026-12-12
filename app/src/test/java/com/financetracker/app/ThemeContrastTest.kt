package com.financetracker.app

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.luminance
import com.financetracker.app.ui.theme.FinanceDarkColorScheme
import com.financetracker.app.ui.theme.FinanceLightColorScheme
import org.junit.Assert.assertTrue
import org.junit.Test
import kotlin.math.max
import kotlin.math.min

class ThemeContrastTest {

    @Test
    fun lightAndDarkColorSchemesMaintainLegibleContrast() {
        val schemes = listOf(FinanceLightColorScheme, FinanceDarkColorScheme)
        for (scheme in schemes) {
            assertContrastAtLeast(scheme.onBackground, scheme.background, 4.5)
            assertContrastAtLeast(scheme.onSurface, scheme.surface, 4.5)
            assertContrastAtLeast(scheme.onSurfaceVariant, scheme.surface, 4.5)
            assertContrastAtLeast(scheme.onErrorContainer, scheme.errorContainer, 4.5)
        }
    }

    private fun assertContrastAtLeast(fg: Color, bg: Color, minimum: Double) {
        val l1 = fg.luminance().toDouble()
        val l2 = bg.luminance().toDouble()
        val ratio = (max(l1, l2) + 0.05) / (min(l1, l2) + 0.05)
        assertTrue("Expected contrast >= $minimum between $fg and $bg, got $ratio", ratio >= minimum)
    }
}
