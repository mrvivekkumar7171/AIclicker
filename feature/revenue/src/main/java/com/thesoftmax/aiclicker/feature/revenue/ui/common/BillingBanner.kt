package com.thesoftmax.aiclicker.feature.revenue.ui.common

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp

import com.thesoftmax.aiclicker.core.common.designsystem.preview.ComponentPreviews
import com.thesoftmax.aiclicker.core.common.designsystem.theme.AiClickerTheme
import com.thesoftmax.aiclicker.feature.revenue.R

/** AI Clicker Pro header of the billing sheets, fading from green into the sheet. */
@Composable
internal fun BillingBanner(modifier: Modifier = Modifier) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .background(bannerBrush)
            .padding(horizontal = AiClickerTheme.spacing.l),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(AiClickerTheme.spacing.l),
    ) {
        Image(
            painter = painterResource(R.drawable.banner_logo),
            contentDescription = null,
            modifier = Modifier.size(BANNER_LOGO_SIZE),
        )

        Column(
            modifier = Modifier
                .weight(1f)
                .padding(top = AiClickerTheme.spacing.xl, bottom = BANNER_BOTTOM_PADDING),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(AiClickerTheme.spacing.s),
        ) {
            Text(
                text = stringResource(R.string.header_billing),
                style = MaterialTheme.typography.headlineSmall,
                color = Color.White,
                textAlign = TextAlign.Center,
            )
            Text(
                text = stringResource(R.string.message_billing_banner),
                style = MaterialTheme.typography.bodyLarge,
                color = Color.White,
                textAlign = TextAlign.Center,
            )
        }
    }
}

private val BANNER_GREEN = Color(0xFF4CAF50)
private val bannerBrush = Brush.verticalGradient(
    0f to BANNER_GREEN,
    0.75f to BANNER_GREEN.copy(alpha = 0xAA / 255f),
    1f to Color.Transparent,
)

private val BANNER_LOGO_SIZE = 85.dp
private val BANNER_BOTTOM_PADDING = 48.dp

@ComponentPreviews
@Composable
private fun BillingBannerPreview() {
    AiClickerTheme(dynamicColor = false) {
        Surface {
            BillingBanner()
        }
    }
}
