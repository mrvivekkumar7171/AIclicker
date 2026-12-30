package com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.scenario.events

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource

import com.thesoftmax.aiclicker.core.common.designsystem.preview.ComponentPreviews
import com.thesoftmax.aiclicker.core.common.designsystem.theme.AiClickerTheme
import com.thesoftmax.aiclicker.feature.overlay.config.smart.R

/** Header of the event groups list, telling that the groups are executed in a loop, once per screen frame. */
@Composable
internal fun EventGroupsLoopHeader(
    modifier: Modifier = Modifier,
) {
    Column(modifier = modifier.fillMaxWidth()) {
        Text(
            text = stringResource(R.string.list_header_event_groups_loop).uppercase(),
            style = MaterialTheme.typography.labelLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
        Text(
            text = stringResource(R.string.list_header_event_groups_loop_desc),
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
    }
}

@ComponentPreviews
@Composable
private fun EventGroupsLoopHeaderPreview() {
    AiClickerTheme(dynamicColor = false) {
        Surface {
            EventGroupsLoopHeader(modifier = Modifier.padding(AiClickerTheme.spacing.l))
        }
    }
}
