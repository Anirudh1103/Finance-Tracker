package com.financetracker.app.ui.screens.splash

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import com.financetracker.app.ui.theme.BrandAccentMint
import com.financetracker.app.ui.theme.SplashGradientEnd
import com.financetracker.app.ui.theme.SplashGradientMid
import com.financetracker.app.ui.theme.SplashGradientStart
import kotlin.math.min

internal const val MIN_AMBIENT_GLOW_ALPHA = 0.06f
internal const val MAX_AMBIENT_GLOW_ALPHA = 0.14f

/**
 * Computes a restrained ambient glow opacity from normalized [progress] in [0f, 1f],
 * capped well below foreground text contrast thresholds.
 */
internal fun computeAmbientGlowAlpha(progress: Float): Float {
    val clamped = progress.coerceIn(0f, 1f)
    return MIN_AMBIENT_GLOW_ALPHA + (MAX_AMBIENT_GLOW_ALPHA - MIN_AMBIENT_GLOW_ALPHA) * clamped
}

/**
 * Renders the Finance Tracker splash gradient backdrop with restrained ambient motion
 * proportional to viewport dimensions so foreground logo and typography stay crisp.
 */
@Composable
fun SplashBackground(
    modifier: Modifier = Modifier,
    animateBackground: Boolean = true,
    content: @Composable BoxScope.() -> Unit
) {
    val ambientProgress = if (animateBackground) {
        val infiniteTransition = rememberInfiniteTransition(label = "SplashBackgroundAmbient")
        val animatedValue by infiniteTransition.animateFloat(
            initialValue = 0f,
            targetValue = 1f,
            animationSpec = infiniteRepeatable(
                animation = tween(durationMillis = 4200, easing = FastOutSlowInEasing),
                repeatMode = RepeatMode.Reverse
            ),
            label = "SplashGlowPulse"
        )
        animatedValue
    } else {
        0.5f
    }

    val backdropBrush = Brush.verticalGradient(
        colors = listOf(
            SplashGradientStart,
            SplashGradientMid,
            SplashGradientEnd
        )
    )

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(brush = backdropBrush)
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val minDimension = min(size.width, size.height)
            val glowAlpha = computeAmbientGlowAlpha(ambientProgress)
            val primaryRadius = minDimension * (0.55f + 0.06f * ambientProgress)
            val secondaryRadius = minDimension * (0.45f + 0.05f * (1f - ambientProgress))

            val primaryCenter = Offset(
                x = size.width * (0.22f + 0.04f * ambientProgress),
                y = size.height * (0.24f - 0.02f * ambientProgress)
            )
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(
                        BrandAccentMint.copy(alpha = glowAlpha),
                        Color.Transparent
                    ),
                    center = primaryCenter,
                    radius = primaryRadius
                ),
                center = primaryCenter,
                radius = primaryRadius
            )

            val secondaryCenter = Offset(
                x = size.width * (0.82f - 0.04f * ambientProgress),
                y = size.height * (0.78f + 0.02f * ambientProgress)
            )
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(
                        BrandAccentMint.copy(alpha = glowAlpha * 0.75f),
                        Color.Transparent
                    ),
                    center = secondaryCenter,
                    radius = secondaryRadius
                ),
                center = secondaryCenter,
                radius = secondaryRadius
            )
        }

        content()
    }
}
