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
import kotlinx.coroutines.launch

internal object SplashAnimationSpec {
    const val LOGO_INITIAL_SCALE = 0.82f
    const val LOGO_FINAL_SCALE = 1f
    const val LOGO_FADE_DURATION_MS = 380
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
 * Animates the splash logo entrance once per splash presentation, independently of
 * startup readiness and resilient to recomposition or configuration changes.
 */
@Composable
fun rememberSplashLogoEntranceState(
    animate: Boolean = true
): SplashLogoEntranceState {
    var hasCompleted by rememberSaveable { mutableStateOf(!animate) }

    val scaleAnimatable = remember {
        Animatable(
            if (hasCompleted) SplashAnimationSpec.LOGO_FINAL_SCALE
            else SplashAnimationSpec.LOGO_INITIAL_SCALE
        )
    }
    val alphaAnimatable = remember {
        Animatable(if (hasCompleted) 1f else 0f)
    }

    LaunchedEffect(animate) {
        if (!animate) {
            scaleAnimatable.snapTo(SplashAnimationSpec.LOGO_FINAL_SCALE)
            alphaAnimatable.snapTo(1f)
            hasCompleted = true
            return@LaunchedEffect
        }
        if (!hasCompleted) {
            val scaleJob = launch {
                scaleAnimatable.animateTo(
                    targetValue = SplashAnimationSpec.LOGO_FINAL_SCALE,
                    animationSpec = spring(
                        dampingRatio = Spring.DampingRatioLowBouncy,
                        stiffness = Spring.StiffnessMediumLow
                    )
                )
            }
            val alphaJob = launch {
                alphaAnimatable.animateTo(
                    targetValue = 1f,
                    animationSpec = tween(
                        durationMillis = SplashAnimationSpec.LOGO_FADE_DURATION_MS,
                        easing = FastOutSlowInEasing
                    )
                )
            }
            scaleJob.join()
            alphaJob.join()
            hasCompleted = true
        }
    }

    return SplashLogoEntranceState(
        scale = scaleAnimatable.value,
        alpha = alphaAnimatable.value,
        hasCompleted = hasCompleted
    )
}
