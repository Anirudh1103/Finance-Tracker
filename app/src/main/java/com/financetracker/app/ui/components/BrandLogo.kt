package com.financetracker.app.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.financetracker.app.R
import com.financetracker.app.ui.theme.BrandAccentMint
import com.financetracker.app.ui.theme.BrandBadgeSurface
import com.financetracker.app.ui.theme.FinanceTrackerTheme
import com.financetracker.app.ui.theme.SplashGradientStart

/**
 * Visual presentation styles for [BrandLogo].
 */
enum class BrandLogoStyle {
    Splash,
    Standard
}

/**
 * Displays the Finance Tracker brand emblem inside an adaptive rounded badge
 * with theme-aligned contrast for both splash and in-app surfaces.
 */
@Composable
fun BrandLogo(
    modifier: Modifier = Modifier,
    size: Dp = 96.dp,
    style: BrandLogoStyle = BrandLogoStyle.Splash,
    contentDescription: String? = stringResource(id = R.string.brand_logo_content_description)
) {
    val containerColor: Color
    val borderColor: Color
    when (style) {
        BrandLogoStyle.Splash -> {
            containerColor = BrandBadgeSurface
            borderColor = BrandAccentMint.copy(alpha = 0.55f)
        }
        BrandLogoStyle.Standard -> {
            containerColor = MaterialTheme.colorScheme.primary
            borderColor = MaterialTheme.colorScheme.primaryContainer
        }
    }

    Surface(
        modifier = modifier.size(size),
        shape = RoundedCornerShape(size * 0.26f),
        color = containerColor,
        border = BorderStroke(width = 1.5.dp, color = borderColor),
        shadowElevation = if (style == BrandLogoStyle.Splash) 10.dp else 4.dp
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(size * 0.1f),
            contentAlignment = Alignment.Center
        ) {
            Image(
                painter = painterResource(id = R.drawable.ic_brand_logo),
                contentDescription = contentDescription,
                modifier = Modifier.fillMaxSize()
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun BrandLogoSplashPreview() {
    FinanceTrackerTheme {
        Box(
            modifier = Modifier
                .background(SplashGradientStart)
                .padding(24.dp),
            contentAlignment = Alignment.Center
        ) {
            BrandLogo(size = 96.dp, style = BrandLogoStyle.Splash)
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun BrandLogoStandardPreview() {
    FinanceTrackerTheme {
        Box(
            modifier = Modifier.padding(24.dp),
            contentAlignment = Alignment.Center
        ) {
            BrandLogo(size = 64.dp, style = BrandLogoStyle.Standard)
        }
    }
}
