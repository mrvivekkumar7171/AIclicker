package com.thesoftmax.aiclicker.core.common.designsystem.components.lists

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.style.TextOverflow

import com.thesoftmax.aiclicker.core.common.designsystem.R
import com.thesoftmax.aiclicker.core.common.designsystem.components.fields.Chevron
import com.thesoftmax.aiclicker.core.common.designsystem.preview.ComponentPreviews
import com.thesoftmax.aiclicker.core.common.designsystem.theme.AiClickerTheme
import com.thesoftmax.aiclicker.core.common.designsystem.theme.LocalShowDescriptions


/**
 * Item of a list of choices, opening the selected one: `[icon] title/description >`.
 * The item is taller when it has an icon or a description.
 */
@Composable
fun ChoiceListItem(
    title: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    description: String? = null,
    enabled: Boolean = true,
    icon: (@Composable () -> Unit)? = null,
) {
    val showDescription = description != null && LocalShowDescriptions.current
    val minHeight =
        if (icon != null || showDescription) AiClickerTheme.dimensions.itemHeightBig
        else AiClickerTheme.dimensions.itemHeight

    Row(
        modifier = modifier
            .fillMaxWidth()
            .clickable(enabled = enabled, role = Role.Button, onClick = onClick)
            .heightIn(min = minHeight)
            .padding(horizontal = AiClickerTheme.spacing.l, vertical = AiClickerTheme.spacing.s)
            .alpha(if (enabled) ALPHA_ENABLED else ALPHA_DISABLED),
        horizontalArrangement = Arrangement.spacedBy(AiClickerTheme.spacing.m),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        if (icon != null) {
            Box(
                modifier = Modifier.size(AiClickerTheme.dimensions.dialogChoiceIconSize),
                contentAlignment = Alignment.Center,
            ) {
                icon()
            }
        }

        Column(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(AiClickerTheme.spacing.xxs),
        ) {
            Text(text = title, style = AiClickerTheme.typography.listItemTitle)
            if (showDescription) {
                Text(
                    text = description,
                    style = AiClickerTheme.typography.listItemDescription,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                )
            }
        }

        Chevron()
    }
}

private const val ALPHA_ENABLED = 1f
private const val ALPHA_DISABLED = 0.5f

@ComponentPreviews
@Composable
private fun ChoiceListItemPreview() {
    AiClickerTheme(dynamicColor = false) {
        Surface {
            Column {
                ChoiceListItem(
                    title = "Choice with icon",
                    description = "A description long enough to wrap on a second line, and be ellipsized after it.",
                    onClick = {},
                    icon = { Icon(painterResource(R.drawable.ds_ic_finger), contentDescription = null) },
                )
                ChoiceListItem(title = "Choice with description", description = "Description", onClick = {})
                ChoiceListItem(title = "Small choice", onClick = {})
                ChoiceListItem(title = "Disabled choice", onClick = {}, enabled = false)
            }
        }
    }
}
