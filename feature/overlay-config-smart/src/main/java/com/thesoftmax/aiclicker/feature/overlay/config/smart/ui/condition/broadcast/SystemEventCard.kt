package com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.condition.broadcast

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource

import com.thesoftmax.aiclicker.core.common.designsystem.components.cards.ContentCard
import com.thesoftmax.aiclicker.core.common.designsystem.components.fields.SelectorField
import com.thesoftmax.aiclicker.core.common.designsystem.components.text.FieldDescription
import com.thesoftmax.aiclicker.core.common.designsystem.preview.ComponentPreviews
import com.thesoftmax.aiclicker.core.common.designsystem.theme.AiClickerTheme
import com.thesoftmax.aiclicker.core.common.intents.broadcasts.SystemBroadcast
import com.thesoftmax.aiclicker.feature.overlay.config.smart.R
import com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.formatters.toShortActionName

/** @param event the selected event, null if there is none. */
@Composable
internal fun SystemEventCard(
    event: SystemBroadcast?,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    ContentCard(modifier = modifier.fillMaxWidth()) {
        if (event == null) {
            SelectorField(
                title = stringResource(R.string.field_system_event_title),
                onClick = onClick,
                description = FieldDescription.Single(stringResource(R.string.field_system_event_desc)),
                isError = true,
            )
        } else {
            SelectorField(
                title = stringResource(event.nameRes),
                onClick = onClick,
                description = FieldDescription.Single(
                    stringResource(
                        R.string.field_system_event_selected_desc,
                        stringResource(event.category.nameRes),
                        event.action.toShortActionName(),
                    )
                ),
            )
        }
    }
}

@ComponentPreviews
@Composable
private fun SystemEventCardPreview() {
    AiClickerTheme(dynamicColor = false) {
        Surface {
            SystemEventCard(
                event = SystemBroadcast.SCREEN_ON,
                onClick = {},
                modifier = Modifier.padding(AiClickerTheme.spacing.l),
            )
        }
    }
}
