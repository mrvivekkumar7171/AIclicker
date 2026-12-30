package com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.condition.item

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp

import com.thesoftmax.aiclicker.core.base.identifier.Identifier
import com.thesoftmax.aiclicker.core.common.designsystem.components.badges.ErrorBadge
import com.thesoftmax.aiclicker.core.common.designsystem.preview.ComponentPreviews
import com.thesoftmax.aiclicker.core.common.designsystem.theme.AiClickerTheme
import com.thesoftmax.aiclicker.feature.overlay.config.smart.R
import com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.model.condition.TriggerConditionUiItem

/**
 * A trigger condition laid out like a [ScreenConditionWideCard], with the same height: its type icon in place of the
 * thumbnail, its name and its description.
 *
 * @param trailingContent displayed at the end of the card, after the error badge.
 */
@Composable
internal fun TriggerConditionWideCard(
    item: TriggerConditionUiItem,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    trailingContent: (@Composable () -> Unit)? = null,
) {
    WideConditionCard(
        onClick = onClick,
        modifier = modifier,
        thumbnail = {
            Icon(
                painter = painterResource(item.icon),
                contentDescription = null,
                modifier = Modifier.size(IconSize),
            )
        },
        trailingContent = {
            if (item.isInError) ErrorBadge()
            trailingContent?.invoke()
        },
    ) {
        WideConditionCardTitle(title = item.name)
        WideConditionCardDescription(description = item.description, isInError = item.isInError)
    }
}

private val IconSize = 32.dp

@ComponentPreviews
@Composable
private fun TriggerConditionWideCardPreview() {
    AiClickerTheme(dynamicColor = false) {
        Column(
            modifier = Modifier.padding(AiClickerTheme.spacing.l),
            verticalArrangement = Arrangement.spacedBy(AiClickerTheme.spacing.m),
        ) {
            TriggerConditionWideCard(
                item = TriggerConditionUiItem(
                    id = Identifier(id = 1L),
                    name = "Every 10 seconds",
                    description = "10 s after event is enabled",
                    icon = R.drawable.ic_condition_timer_reached,
                    isInError = false,
                ),
                onClick = {},
                trailingContent = { Checkbox(checked = true, onCheckedChange = null) },
            )
            TriggerConditionWideCard(
                item = TriggerConditionUiItem(
                    id = Identifier(id = 2L),
                    name = "Broadcast",
                    description = "Broadcast received: ",
                    icon = R.drawable.ic_condition_broadcast_received,
                    isInError = true,
                ),
                onClick = {},
                trailingContent = { Checkbox(checked = false, onCheckedChange = null) },
            )
        }
    }
}
