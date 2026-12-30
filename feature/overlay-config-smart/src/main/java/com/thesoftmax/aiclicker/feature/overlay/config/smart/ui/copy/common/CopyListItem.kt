package com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.copy.common

import androidx.annotation.DrawableRes
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Checkbox
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextOverflow

import com.thesoftmax.aiclicker.core.common.designsystem.preview.ComponentPreviews
import com.thesoftmax.aiclicker.core.common.designsystem.theme.AiClickerTheme
import com.thesoftmax.aiclicker.feature.overlay.config.smart.R

/** An item available for copy: its type icon, its name, its description and if it is checked for copy. */
@Composable
internal fun CopyListItem(
    @DrawableRes icon: Int,
    name: String,
    description: String,
    isInError: Boolean,
    checked: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    nameMaxLines: Int = 1,
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .heightIn(min = AiClickerTheme.dimensions.itemHeightBig)
            .clickable(onClick = onClick)
            .padding(horizontal = AiClickerTheme.spacing.l),
        horizontalArrangement = Arrangement.spacedBy(AiClickerTheme.spacing.l),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Icon(
            painter = painterResource(icon),
            contentDescription = null,
            tint = if (isInError) MaterialTheme.colorScheme.error else LocalContentColor.current,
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
                maxLines = nameMaxLines,
                overflow = TextOverflow.Ellipsis,
            )
            Text(
                text = description,
                style = AiClickerTheme.typography.listItemDescription,
                color = if (isInError) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
            )
        }

        // The item handles the click: without onCheckedChange, the checkbox doesn't reserve a minimum touch target size.
        Checkbox(checked = checked, onCheckedChange = null)
    }
}

@ComponentPreviews
@Composable
private fun CopyListItemPreview() {
    AiClickerTheme(dynamicColor = false) {
        Surface {
            Column {
                CopyListItem(
                    icon = R.drawable.ic_condition_timer_reached,
                    name = "Every 10 seconds",
                    description = "10 s after event is enabled",
                    isInError = false,
                    checked = true,
                    onClick = {},
                )
                HorizontalDivider()
                CopyListItem(
                    icon = R.drawable.ic_condition_broadcast_received,
                    name = "Broadcast",
                    description = "Broadcast received: ",
                    isInError = true,
                    checked = false,
                    onClick = {},
                )
            }
        }
    }
}
