package com.financetracker.app.ui.screens.splash

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.Stable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

internal object SplashAnimationSpec {
    const val LOGO_INITIAL_SCALE = 0.82f
    const val LOGO_FINAL_SCALE = 1f
    const val LOGO_FADE_DURATION_MS = 380

    const val TITLE_REVEAL_DELAY_MS = 160
    const val TAGLINE_REVEAL_DELAY_MS = 260
    const val TEXT_REVEAL_DURATION_MS = 320
    const val TITLE_INITIAL_TRANSLATION_DP = 10f
    const val TAGLINE_INITIAL_TRANSLATION_DP = 8f
}

/**
 * Holds animated presentation values for the splash screen logo entrance.
 */
@Stable
class SplashLogoEntranceState(
    val scale: Float,
    val alpha: Float,
    val hasCompleted: Boolean
)

/**
 * Holds animated alpha and vertical offset for splash text elements without altering layout bounds.
 */
@Stable
class SplashTextRevealState(
    val alpha: Float,
    val translationYDp: Float
)

/**
 * Coordinated entrance values across logo, title, and tagline.
 */
@Stable
class SplashEntranceSequenceState(
    val logo: SplashLogoEntranceState,
    val title: SplashTextRevealState,
    val tagline: SplashTextRevealState,
    val hasCompleted: Boolean
)

/**
 * Animates the splash logo, brand title, and tagline in sequence once per splash presentation,
 * independent of startup readiness and preserving reserved layout bounds during reveal.
 */
@Composable
fun rememberSplashEntranceSequence(
    animate: Boolean = true,
    showText: Boolean = true
): SplashEntranceSequenceState {
    var hasCompleted by rememberSaveable { mutableStateOf(!animate) }

    val logoScale = remember {
        Animatable(
            if (hasCompleted) SplashAnimationSpec.LOGO_FINAL_SCALE
            else SplashAnimationSpec.LOGO_INITIAL_SCALE
        )
    }
    val logoAlpha = remember {
        Animatable(if (hasCompleted) 1f else 0f)
    }
    val titleAlpha = remember {
        Animatable(if (hasCompleted && showText) 1f else 0f)
    }
    val titleTranslationY = remember {
        Animatable(
            if (hasCompleted || !showText) 0f
            else SplashAnimationSpec.TITLE_INITIAL_TRANSLATION_DP
        )
    }
    val taglineAlpha = remember {
        Animatable(if (hasCompleted && showText) 1f else 0f)
    }
    val taglineTranslationY = remember {
        Animatable(
            if (hasCompleted || !showText) 0f
            else SplashAnimationSpec.TAGLINE_INITIAL_TRANSLATION_DP
        )
    }

    LaunchedEffect(animate, showText) {
        if (!showText) {
            logoScale.snapTo(SplashAnimationSpec.LOGO_FINAL_SCALE)
            logoAlpha.snapTo(1f)
            titleAlpha.snapTo(0f)
            taglineAlpha.snapTo(0f)
            titleTranslationY.snapTo(0f)
            taglineTranslationY.snapTo(0f)
            return@LaunchedEffect
        }

        if (!animate) {
            logoScale.snapTo(SplashAnimationSpec.LOGO_FINAL_SCALE)
            logoAlpha.snapTo(1f)
            titleAlpha.snapTo(1f)
            titleTranslationY.snapTo(0f)
            taglineAlpha.snapTo(1f)
            taglineTranslationY.snapTo(0f)
            hasCompleted = true
            return@LaunchedEffect
        }

        if (!hasCompleted) {
            val logoScaleJob = launch {
                logoScale.animateTo(
                    targetValue = SplashAnimationSpec.LOGO_FINAL_SCALE,
                    animationSpec = spring(
                        dampingRatio = Spring.DampingRatioLowBouncy,
                        stiffness = Spring.StiffnessMediumLow
                    )
                )
            }
            val logoAlphaJob = launch {
                logoAlpha.animateTo(
                    targetValue = 1f,
                    animationSpec = tween(
                        durationMillis = SplashAnimationSpec.LOGO_FADE_DURATION_MS,
                        easing = FastOutSlowInEasing
                    )
                )
            }
            val titleJob = launch {
                delay(SplashAnimationSpec.TITLE_REVEAL_DELAY_MS.toLong())
                launch {
                    titleAlpha.animateTo(
                        targetValue = 1f,
                        animationSpec = tween(
                            durationMillis = SplashAnimationSpec.TEXT_REVEAL_DURATION_MS,
                            easing = FastOutSlowInEasing
                        )
                    )
                }
                launch {
                    titleTranslationY.animateTo(
                        targetValue = 0f,
                        animationSpec = tween(
                            durationMillis = SplashAnimationSpec.TEXT_REVEAL_DURATION_MS,
                            easing = FastOutSlowInEasing
                        )
                    )
                }
            }
            val taglineJob = launch {
                delay(SplashAnimationSpec.TAGLINE_REVEAL_DELAY_MS.toLong())
                launch {
                    taglineAlpha.animateTo(
                        targetValue = 1f,
                        animationSpec = tween(
                            durationMillis = SplashAnimationSpec.TEXT_REVEAL_DURATION_MS,
                            easing = FastOutSlowInEasing
                        )
                    )
                }
                launch {
                    taglineTranslationY.animateTo(
                        targetValue = 0f,
                        animationSpec = tween(
                            durationMillis = SplashAnimationSpec.TEXT_REVEAL_DURATION_MS,
                            easing = FastOutSlowInEasing
                        )
                    )
                }
            }

            logoScaleJob.join()
            logoAlphaJob.join()
            titleJob.join()
            taglineJob.join()
            hasCompleted = true
        }
    }

    return SplashEntranceSequenceState(
        logo = SplashLogoEntranceState(
            scale = logoScale.value,
            alpha = logoAlpha.value,
            hasCompleted = hasCompleted
        ),
        title = SplashTextRevealState(
            alpha = titleAlpha.value,
            translationYDp = titleTranslationY.value
        ),
        tagline = SplashTextRevealState(
            alpha = taglineAlpha.value,
            translationYDp = taglineTranslationY.value
        ),
        hasCompleted = hasCompleted
    )
}
