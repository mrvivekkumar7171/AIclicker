package com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.copy.fix

import androidx.annotation.DrawableRes
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedCard
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp

import com.thesoftmax.aiclicker.core.base.identifier.Identifier
import com.thesoftmax.aiclicker.core.common.designsystem.preview.ComponentPreviews
import com.thesoftmax.aiclicker.core.common.designsystem.theme.AiClickerTheme
import com.thesoftmax.aiclicker.feature.overlay.config.smart.R
import com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.model.copy.MissingCopyReference

/**
 * An item being copied, with the references it is missing in the edited event. The item can be copied once all of
 * them are replaced.
 *
 * @param itemTypeColor the color of the border, telling the type of the item (action, condition...).
 * @param onMissingReferenceClicked called when the user selects a missing reference to replace it.
 */
@Composable
internal fun FixCopyItemCard(
    @DrawableRes icon: Int,
    name: String,
    missingReferences: List<MissingCopyReference>,
    itemTypeColor: Color,
    onMissingReferenceClicked: (MissingCopyReference) -> Unit,
    modifier: Modifier = Modifier,
) {
    val isValidForCopy = missingReferences.isEmpty()

    OutlinedCard(
        modifier = modifier.fillMaxWidth(),
        colors = CardDefaults.outlinedCardColors(),
        border = BorderStroke(FixCardBorderWidth, itemTypeColor),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = AiClickerTheme.dimensions.itemHeightBig)
                .padding(horizontal = AiClickerTheme.spacing.l),
            horizontalArrangement = Arrangement.spacedBy(AiClickerTheme.spacing.l),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Icon(
                painter = painterResource(icon),
                contentDescription = null,
                tint = if (isValidForCopy) LocalContentColor.current else MaterialTheme.colorScheme.error,
            )

            Column(
                modifier = Modifier
                    .weight(1f)
                    .padding(vertical = AiClickerTheme.spacing.s),
                verticalArrangement = Arrangement.spacedBy(AiClickerTheme.spacing.xxs),
            ) {
                Text(
                    text = name,
                    style = AiClickerTheme.typography.listItemTitle,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
                Text(
                    text = stringResource(
                        if (isValidForCopy) R.string.item_copy_fix_description_ok
                        else R.string.item_copy_fix_description_missing
                    ),
                    style = AiClickerTheme.typography.listItemDescription,
                    color =
                        if (isValidForCopy) MaterialTheme.colorScheme.onSurfaceVariant
                        else MaterialTheme.colorScheme.error,
                )
            }

            Icon(
                painter = painterResource(if (isValidForCopy) R.drawable.ds_ic_confirm else R.drawable.ic_warning),
                contentDescription = null,
                tint = if (isValidForCopy) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.error,
            )
        }

        missingReferences.forEach { reference ->
            HorizontalDivider()
            MissingReferenceItem(reference = reference, onClick = { onMissingReferenceClicked(reference) })
        }
    }
}

@Composable
private fun MissingReferenceItem(
    reference: MissingCopyReference,
    onClick: () -> Unit,
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .heightIn(min = AiClickerTheme.dimensions.itemHeight)
            .clickable(onClick = onClick)
            .padding(horizontal = AiClickerTheme.spacing.l),
        horizontalArrangement = Arrangement.spacedBy(AiClickerTheme.spacing.l),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Icon(
            painter = painterResource(reference.iconRes),
            contentDescription = null,
            tint = MaterialTheme.colorScheme.error,
        )
        Text(
            text = reference.name,
            modifier = Modifier.weight(1f),
            style = AiClickerTheme.typography.listItemDescription,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
        )
    }
}

@get:DrawableRes
private val MissingCopyReference.iconRes: Int
    get() = when (this) {
        is MissingCopyReference.EventToggleReference -> R.drawable.ic_action_toggle_event
        is MissingCopyReference.ScreenConditionReference -> R.drawable.ic_condition_image
        is MissingCopyReference.CounterReference -> R.drawable.ic_action_change_counter
    }

private val FixCardBorderWidth = 2.dp

@ComponentPreviews
@Composable
private fun FixCopyItemCardPreview() {
    AiClickerTheme(dynamicColor = false) {
        FixCopyItemCard(
            icon = R.drawable.ic_action_toggle_event,
            name = "Toggle the events",
            missingReferences = listOf(
                MissingCopyReference.EventToggleReference(name = "Popup event"),
                MissingCopyReference.ScreenConditionReference(name = "Button image", conditionId = Identifier(id = 10L)),
            ),
            itemTypeColor = AiClickerTheme.colors.eventActions,
            onMissingReferenceClicked = {},
        )
    }
}
