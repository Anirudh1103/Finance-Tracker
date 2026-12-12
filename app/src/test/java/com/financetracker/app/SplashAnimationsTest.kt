package com.financetracker.app

import com.financetracker.app.ui.screens.splash.SplashAnimationSpec
import com.financetracker.app.ui.screens.splash.SplashEntranceSequenceState
import com.financetracker.app.ui.screens.splash.SplashLogoEntranceState
import com.financetracker.app.ui.screens.splash.SplashTextRevealState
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
    fun textRevealFollowsLogoInStaggeredOrder() {
        assertTrue(SplashAnimationSpec.TITLE_REVEAL_DELAY_MS > 0)
        assertTrue(SplashAnimationSpec.TAGLINE_REVEAL_DELAY_MS > SplashAnimationSpec.TITLE_REVEAL_DELAY_MS)
        assertTrue(SplashAnimationSpec.TITLE_INITIAL_TRANSLATION_DP > 0f)
        assertTrue(SplashAnimationSpec.TAGLINE_INITIAL_TRANSLATION_DP > 0f)
    }

    @Test
    fun entranceSequenceStateHoldsSettledValues() {
        val sequence = SplashEntranceSequenceState(
            logo = SplashLogoEntranceState(scale = 1f, alpha = 1f, hasCompleted = true),
            title = SplashTextRevealState(alpha = 1f, translationYDp = 0f),
            tagline = SplashTextRevealState(alpha = 1f, translationYDp = 0f),
            hasCompleted = true
        )
        assertEquals(1f, sequence.logo.scale, 0.0001f)
        assertEquals(1f, sequence.title.alpha, 0.0001f)
        assertEquals(0f, sequence.tagline.translationYDp, 0.0001f)
        assertTrue(sequence.hasCompleted)
    }
}
