package com.financetracker.app.ui.screens.splash

import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

/**
 * Defines the two canonical layout states of the Finance Tracker splash screen:
 * [Opening] mirrors the initial launcher mark centered on screen, while [Settled]
 * presents the full brand lockup (logo, title, and tagline).
 */
enum class SplashLayoutPhase {
    Opening,
    Settled
}

/**
 * Responsive sizing and spacing tokens derived from available viewport bounds.
 */
data class SplashLayoutMetrics(
    val logoSize: Dp,
    val logoToTitleSpacing: Dp,
    val titleToTaglineSpacing: Dp,
    val horizontalPadding: Dp,
    val isCompactViewport: Boolean
)

/**
 * Computes splash screen layout metrics tailored to compact phones, standard phones,
 * and larger/tablet viewports so brand elements remain balanced and legible.
 */
fun resolveSplashLayoutMetrics(maxWidth: Dp, maxHeight: Dp): SplashLayoutMetrics {
    val isCompact = maxWidth < 360.dp || maxHeight < 640.dp
    val isExpanded = maxWidth >= 600.dp && maxHeight >= 640.dp

    return when {
        isCompact -> SplashLayoutMetrics(
            logoSize = 80.dp,
            logoToTitleSpacing = 16.dp,
            titleToTaglineSpacing = 6.dp,
            horizontalPadding = 24.dp,
            isCompactViewport = true
        )
        isExpanded -> SplashLayoutMetrics(
            logoSize = 120.dp,
            logoToTitleSpacing = 28.dp,
            titleToTaglineSpacing = 10.dp,
            horizontalPadding = 48.dp,
            isCompactViewport = false
        )
        else -> SplashLayoutMetrics(
            logoSize = 100.dp,
            logoToTitleSpacing = 24.dp,
            titleToTaglineSpacing = 8.dp,
            horizontalPadding = 32.dp,
            isCompactViewport = false
        )
    }
}
