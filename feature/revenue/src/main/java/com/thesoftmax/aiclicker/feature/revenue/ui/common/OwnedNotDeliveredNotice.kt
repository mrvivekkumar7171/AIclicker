package com.thesoftmax.aiclicker.feature.revenue.ui.common

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource

import com.thesoftmax.aiclicker.core.common.designsystem.preview.ComponentPreviews
import com.thesoftmax.aiclicker.core.common.designsystem.theme.AiClickerTheme
import com.thesoftmax.aiclicker.core.ui.R as UiR
import com.thesoftmax.aiclicker.core.ui.composable.pro.proMissingPurchaseCauseText

/**
 * Explains why the pro mode can't be bought: Google Play says it is already owned, but doesn't deliver it to this app.
 *
 * @param isInstalledFromPlay false if the app wasn't installed by Google Play, which explains the issue.
 * @param checkResult the result of the last purchases check, null if there is nothing to tell.
 */
@Composable
internal fun OwnedNotDeliveredNotice(
    isInstalledFromPlay: Boolean,
    checkResult: String?,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(AiClickerTheme.spacing.xs),
    ) {
        Text(
            text = stringResource(UiR.string.field_pro_owned_not_delivered_title),
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.error,
        )
        Text(
            text = stringResource(UiR.string.field_pro_owned_not_delivered_desc),
            style = MaterialTheme.typography.bodyMedium,
        )
        Text(
            text = proMissingPurchaseCauseText(isInstalledFromPlay),
            style = MaterialTheme.typography.bodyMedium,
        )
        if (checkResult != null) {
            Text(
                text = checkResult,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.error,
            )
        }
    }
}

@ComponentPreviews
@Composable
private fun OwnedNotDeliveredNoticePreview() {
    AiClickerTheme(dynamicColor = false) {
        Surface {
            OwnedNotDeliveredNotice(
                isInstalledFromPlay = true,
                checkResult = stringResource(UiR.string.field_pro_check_still_not_found),
            )
        }
    }
}
