package com.financetracker.app.ui.screens.splash

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.financetracker.app.R
import com.financetracker.app.ui.components.BrandLogo
import com.financetracker.app.ui.components.BrandLogoStyle
import com.financetracker.app.ui.theme.BrandOnSplashPrimary
import com.financetracker.app.ui.theme.BrandOnSplashSecondary
import com.financetracker.app.ui.theme.FinanceTrackerTheme

/**
 * Branded splash screen UI following Finance Tracker's Material 3 visual hierarchy.
 *
 * Uses [SplashLayoutPhase] to represent both the initial [SplashLayoutPhase.Opening] lockup
 * and the [SplashLayoutPhase.Settled] layout with brand name and tagline, reserving layout
 * bounds across viewports so text remains legible on compact and larger screens.
 */
@Composable
fun SplashScreen(
    modifier: Modifier = Modifier,
    phase: SplashLayoutPhase = SplashLayoutPhase.Settled,
    animateBackground: Boolean = true,
    animateEntrance: Boolean = phase == SplashLayoutPhase.Settled,
    isExiting: Boolean = false
) {
    val showText = phase == SplashLayoutPhase.Settled
    val sequence = rememberSplashEntranceSequence(
        animate = animateEntrance,
        showText = showText
    )
    val exitState = rememberSplashExitVisualState(isExiting = isExiting)

    SplashBackground(
        modifier = modifier,
        animateBackground = animateBackground
    ) {
        BoxWithConstraints(
            modifier = Modifier
                .fillMaxSize()
                .systemBarsPadding()
                .graphicsLayer {
                    alpha = exitState.contentAlpha
                    scaleX = exitState.contentScale
                    scaleY = exitState.contentScale
                }
        ) {
        val metrics = resolveSplashLayoutMetrics(maxWidth = maxWidth, maxHeight = maxHeight)

        Column(
            modifier = Modifier
                .align(Alignment.Center)
                .widthIn(max = 480.dp)
                .fillMaxWidth()
                .padding(horizontal = metrics.horizontalPadding),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            BrandLogo(
                size = metrics.logoSize,
                style = BrandLogoStyle.Splash,
                modifier = Modifier.graphicsLayer {
                    scaleX = sequence.logo.scale
                    scaleY = sequence.logo.scale
                    alpha = sequence.logo.alpha
                }
            )

            Spacer(modifier = Modifier.height(metrics.logoToTitleSpacing))

            Text(
                text = stringResource(id = R.string.app_name),
                style = if (metrics.isCompactViewport) {
                    MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold)
                } else {
                    MaterialTheme.typography.headlineMedium
                },
                color = BrandOnSplashPrimary,
                textAlign = TextAlign.Center,
                modifier = Modifier.graphicsLayer {
                    alpha = sequence.title.alpha
                    translationY = sequence.title.translationYDp.dp.toPx()
                }
            )

            Spacer(modifier = Modifier.height(metrics.titleToTaglineSpacing))

            Text(
                text = stringResource(id = R.string.brand_tagline),
                style = MaterialTheme.typography.bodyLarge,
                color = BrandOnSplashSecondary.copy(alpha = 0.86f),
                textAlign = TextAlign.Center,
                modifier = Modifier.graphicsLayer {
                    alpha = sequence.tagline.alpha
                    translationY = sequence.tagline.translationYDp.dp.toPx()
                }
            )
        }

        Box(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = if (metrics.isCompactViewport) 20.dp else 32.dp)
        ) {
            Text(
                text = stringResource(id = R.string.app_name).uppercase(),
                style = MaterialTheme.typography.labelMedium,
                color = BrandOnSplashSecondary.copy(alpha = 0.5f),
                modifier = Modifier.graphicsLayer {
                    alpha = sequence.tagline.alpha
                }
            )
        }
        }
    }
}

@Preview(name = "Splash Settled - Phone", showBackground = true, widthDp = 411, heightDp = 891)
@Composable
private fun SplashScreenPhonePreview() {
    FinanceTrackerTheme {
        SplashScreen(phase = SplashLayoutPhase.Settled)
    }
}

@Preview(name = "Splash Opening - Phone", showBackground = true, widthDp = 411, heightDp = 891)
@Composable
private fun SplashScreenOpeningPreview() {
    FinanceTrackerTheme {
        SplashScreen(phase = SplashLayoutPhase.Opening)
    }
}

@Preview(name = "Splash Settled - Compact", showBackground = true, widthDp = 320, heightDp = 568)
@Composable
private fun SplashScreenCompactPreview() {
    FinanceTrackerTheme {
        SplashScreen(phase = SplashLayoutPhase.Settled)
    }
}

@Preview(name = "Splash Settled - Tablet", showBackground = true, widthDp = 840, heightDp = 900)
@Composable
private fun SplashScreenTabletPreview() {
    FinanceTrackerTheme {
        SplashScreen(phase = SplashLayoutPhase.Settled)
    }
}
