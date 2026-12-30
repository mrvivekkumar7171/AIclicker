package com.thesoftmax.aiclicker.feature.revenue.ui.common

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource

import com.thesoftmax.aiclicker.core.common.designsystem.components.buttons.LoadableButton
import com.thesoftmax.aiclicker.core.common.designsystem.preview.ComponentPreviews
import com.thesoftmax.aiclicker.core.common.designsystem.theme.AiClickerTheme
import com.thesoftmax.aiclicker.core.ui.R as UiR
import com.thesoftmax.aiclicker.feature.revenue.R
import com.thesoftmax.aiclicker.feature.revenue.domain.ProModePurchaseState

/**
 * Starts the purchase of the pro mode, or closes the sheet once it is purchased.
 *
 * @param onBuyClicked called when the pro mode is available and the user wants to buy it.
 * @param onUnderstoodClicked called when the pro mode is purchased and the user acknowledged it.
 * @param onHelpClicked called when the pro mode is owned but not delivered, to explain how to get it.
 */
@Composable
internal fun PurchaseProButton(
    state: ProModePurchaseState,
    onBuyClicked: () -> Unit,
    onUnderstoodClicked: () -> Unit,
    onHelpClicked: () -> Unit,
    modifier: Modifier = Modifier,
) {
    when (state) {
        ProModePurchaseState.Loading -> LoadableButton(
            text = stringResource(R.string.button_text_buy_pro_loading),
            onClick = {},
            modifier = modifier,
            loading = true,
        )

        is ProModePurchaseState.Available -> LoadableButton(
            text = stringResource(R.string.button_text_buy_pro, state.price),
            onClick = onBuyClicked,
            modifier = modifier,
        )

        ProModePurchaseState.Pending -> LoadableButton(
            text = stringResource(R.string.button_text_buy_pro_pending),
            onClick = {},
            modifier = modifier,
            enabled = false,
        )

        is ProModePurchaseState.OwnedNotDelivered -> LoadableButton(
            text = stringResource(UiR.string.button_pro_help),
            onClick = onHelpClicked,
            modifier = modifier,
        )

        ProModePurchaseState.Unavailable -> LoadableButton(
            text = stringResource(R.string.button_text_buy_pro_error),
            onClick = {},
            modifier = modifier,
            enabled = false,
        )

        ProModePurchaseState.Purchased -> LoadableButton(
            text = stringResource(R.string.button_text_understood),
            onClick = onUnderstoodClicked,
            modifier = modifier,
        )
    }
}

@ComponentPreviews
@Composable
private fun PurchaseProButtonPreview() {
    AiClickerTheme(dynamicColor = false) {
        Surface {
            Column(
                modifier = Modifier.padding(AiClickerTheme.spacing.l),
                verticalArrangement = Arrangement.spacedBy(AiClickerTheme.spacing.s),
            ) {
                listOf(
                    ProModePurchaseState.Loading,
                    ProModePurchaseState.Available(price = "4,99 €"),
                    ProModePurchaseState.Pending,
                    ProModePurchaseState.OwnedNotDelivered(isInstalledFromPlay = true),
                    ProModePurchaseState.Unavailable,
                    ProModePurchaseState.Purchased,
                ).forEach { state ->
                    PurchaseProButton(
                        state = state,
                        onBuyClicked = {},
                        onUnderstoodClicked = {},
                        onHelpClicked = {},
                        modifier = Modifier.fillMaxWidth(),
                    )
                }
            }
        }
    }
}
