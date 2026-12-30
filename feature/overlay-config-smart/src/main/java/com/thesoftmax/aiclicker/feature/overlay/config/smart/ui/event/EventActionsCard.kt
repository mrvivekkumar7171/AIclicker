package com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.event

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.lifecycle.compose.dropUnlessResumed
import com.thesoftmax.aiclicker.core.common.designsystem.preview.ComponentPreviews
import com.thesoftmax.aiclicker.core.common.designsystem.theme.AiClickerTheme
import com.thesoftmax.aiclicker.feature.overlay.config.smart.R
import com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.action.item.EventActionCard

@Composable
internal fun EventActionsCard(
    actions: List<EventChildUiItem>,
    onActionsClicked: () -> Unit,
    onActionClicked: (index: Int) -> Unit,
    modifier: Modifier = Modifier,
) {
    EventSectionCard(
        title = stringResource(R.string.menu_item_title_actions),
        color = AiClickerTheme.colors.eventActions,
        modifier = modifier,
    ) {
        if (actions.isEmpty()) EmptyChildrenField(
            title = stringResource(R.string.message_empty_action_list_title),
            description = stringResource(R.string.message_empty_action_list_desc),
            onClick = onActionsClicked,
        )
        else ChildrenRow(onClick = onActionsClicked) {
            itemsIndexed(actions) { index, item ->
                EventActionCard(item = item, onClick = dropUnlessResumed { onActionClicked(index) })
            }
        }
    }
}

@ComponentPreviews
@Composable
private fun EventActionsCardPreview() {
    AiClickerTheme(dynamicColor = false) {
        Surface {
            Column(
                modifier = Modifier.padding(AiClickerTheme.spacing.l),
                verticalArrangement = Arrangement.spacedBy(AiClickerTheme.spacing.l),
            ) {
                EventActionsCard(
                    actions = listOf(
                        EventChildUiItem(icon = R.drawable.ic_action_click, name = "Click on reward", isInError = false),
                        EventChildUiItem(icon = R.drawable.ic_action_pause, name = "Wait", isInError = true),
                    ),
                    onActionsClicked = {},
                    onActionClicked = {},
                )
                EventActionsCard(
                    actions = emptyList(),
                    onActionsClicked = {},
                    onActionClicked = {},
                )
            }
        }
    }
}