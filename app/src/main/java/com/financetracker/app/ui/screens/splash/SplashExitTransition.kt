package com.financetracker.app.ui.screens.splash

import androidx.compose.animation.EnterTransition
import androidx.compose.animation.ExitTransition
import androidx.compose.animation.core.FastOutLinearInEasing
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleOut
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Stable
import androidx.compose.runtime.getValue

internal object SplashExitSpec {
    const val EXIT_DURATION_MS = 240
    const val EXIT_TARGET_SCALE = 1.04f
    const val DESTINATION_ENTER_DELAY_MS = 40
}

/**
 * Animated foreground scale and alpha used when the splash screen begins handing off
 * to the next destination, keeping the gradient surface opaque to prevent blank frames.
 */
@Stable
class SplashExitVisualState(
    val contentAlpha: Float,
    val contentScale: Float
)

/**
 * Tracks a non-blocking exit animation triggered when [isExiting] becomes true.
 */
@Composable
fun rememberSplashExitVisualState(isExiting: Boolean): SplashExitVisualState {
    val contentAlpha by animateFloatAsState(
        targetValue = if (isExiting) 0f else 1f,
        animationSpec = tween(
            durationMillis = SplashExitSpec.EXIT_DURATION_MS,
            easing = FastOutLinearInEasing
        ),
        label = "SplashExitAlpha"
    )
    val contentScale by animateFloatAsState(
        targetValue = if (isExiting) SplashExitSpec.EXIT_TARGET_SCALE else 1f,
        animationSpec = tween(
            durationMillis = SplashExitSpec.EXIT_DURATION_MS,
            easing = FastOutSlowInEasing
        ),
        label = "SplashExitScale"
    )
    return SplashExitVisualState(
        contentAlpha = contentAlpha,
        contentScale = contentScale
    )
}

/**
 * Coordinated Compose [ExitTransition] for the splash destination so it crossfades
 * concurrently with navigation without delaying the handoff once startup state is ready.
 */
fun splashDestinationExitTransition(): ExitTransition {
    return fadeOut(
        animationSpec = tween(
            durationMillis = SplashExitSpec.EXIT_DURATION_MS,
            easing = FastOutLinearInEasing
        )
    ) + scaleOut(
        targetScale = SplashExitSpec.EXIT_TARGET_SCALE,
        animationSpec = tween(
            durationMillis = SplashExitSpec.EXIT_DURATION_MS,
            easing = FastOutSlowInEasing
        )
    )
}

/**
 * Overlapping [EnterTransition] for the destination following the splash screen so
 * no blank frame or flash appears during handoff.
 */
fun splashDestinationEnterTransition(): EnterTransition {
    return fadeIn(
        animationSpec = tween(
            durationMillis = SplashExitSpec.EXIT_DURATION_MS,
            delayMillis = SplashExitSpec.DESTINATION_ENTER_DELAY_MS,
            easing = FastOutSlowInEasing
        )
    )
}
