package com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.condition.broadcast

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight

import com.thesoftmax.aiclicker.core.common.designsystem.components.cards.ContentCard
import com.thesoftmax.aiclicker.core.common.designsystem.components.fields.SwitchField
import com.thesoftmax.aiclicker.core.common.designsystem.preview.ComponentPreviews
import com.thesoftmax.aiclicker.core.common.designsystem.theme.AiClickerTheme
import com.thesoftmax.aiclicker.core.common.designsystem.theme.LocalShowDescriptions
import com.thesoftmax.aiclicker.feature.overlay.config.smart.R

/** Tells if a broadcast received is consumed once the condition is verified, with the meaning of both states. */
@Composable
internal fun ClearWhenVerifiedCard(
    clearWhenVerified: Boolean,
    onClearWhenVerifiedChanged: (Boolean) -> Unit,
    modifier: Modifier = Modifier,
) {
    ContentCard(modifier = modifier.fillMaxWidth()) {
        SwitchField(
            title = stringResource(R.string.field_clear_when_verified_title),
            checked = clearWhenVerified,
            onCheckedChange = onClearWhenVerifiedChanged,
        )

        if (LocalShowDescriptions.current) {
            Column(
                modifier = Modifier.padding(vertical = AiClickerTheme.spacing.s),
                verticalArrangement = Arrangement.spacedBy(AiClickerTheme.spacing.s),
            ) {
                StateDescription(
                    state = stringResource(R.string.field_clear_when_verified_on),
                    description = stringResource(R.string.field_clear_when_verified_on_desc),
                )
                StateDescription(
                    state = stringResource(R.string.field_clear_when_verified_off),
                    description = stringResource(R.string.field_clear_when_verified_off_desc),
                )
            }
        }
    }
}

@Composable
private fun StateDescription(state: String, description: String) {
    Column {
        Text(
            text = state,
            style = AiClickerTheme.typography.fieldDescription,
            fontWeight = FontWeight.Bold,
        )
        Text(
            text = description,
            style = AiClickerTheme.typography.fieldDescription,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
    }
}

@ComponentPreviews
@Composable
private fun ClearWhenVerifiedCardPreview() {
    AiClickerTheme(dynamicColor = false) {
        Surface {
            ClearWhenVerifiedCard(
                clearWhenVerified = true,
                onClearWhenVerifiedChanged = {},
                modifier = Modifier.padding(AiClickerTheme.spacing.l),
            )
        }
    }
}
