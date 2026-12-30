package com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.common.selection

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.selection.selectable
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.Role

import com.thesoftmax.aiclicker.core.common.designsystem.preview.ComponentPreviews
import com.thesoftmax.aiclicker.core.common.designsystem.theme.AiClickerTheme
import com.thesoftmax.aiclicker.feature.overlay.config.smart.R

/** Item of a list with a single selection. The item is taller when it has a description. */
@Composable
internal fun SelectableListItem(
    title: String,
    isSelected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    description: String? = null,
) {
    val contentColor =
        if (isSelected) MaterialTheme.colorScheme.onSecondaryContainer
        else MaterialTheme.colorScheme.onSurface
    val descriptionColor =
        if (isSelected) MaterialTheme.colorScheme.onSecondaryContainer
        else MaterialTheme.colorScheme.onSurfaceVariant
    val minHeight =
        if (description != null) AiClickerTheme.dimensions.itemHeightBig
        else AiClickerTheme.dimensions.itemHeight

    Row(
        modifier = modifier
            .fillMaxWidth()
            .background(if (isSelected) MaterialTheme.colorScheme.secondaryContainer else Color.Transparent)
            .selectable(selected = isSelected, role = Role.RadioButton, onClick = onClick)
            .heightIn(min = minHeight)
            .padding(horizontal = AiClickerTheme.spacing.l, vertical = AiClickerTheme.spacing.s),
        horizontalArrangement = Arrangement.spacedBy(AiClickerTheme.spacing.s),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = title,
                style = AiClickerTheme.typography.listItemTitle,
                color = contentColor,
            )
            if (description != null) {
                Text(
                    text = description,
                    style = MaterialTheme.typography.bodySmall,
                    color = descriptionColor,
                )
            }
        }

        if (isSelected) {
            Icon(
                painter = painterResource(R.drawable.ds_ic_confirm),
                contentDescription = null,
                tint = contentColor,
            )
        }
    }
}

@ComponentPreviews
@Composable
private fun SelectableListItemPreview() {
    AiClickerTheme(dynamicColor = false) {
        Surface {
            Column {
                SelectableListItem(title = "Screen off", isSelected = true, onClick = {}, description = "SCREEN_OFF")
                SelectableListItem(title = "Screen on", isSelected = false, onClick = {}, description = "SCREEN_ON")
                SelectableListItem(title = "Morning routine", isSelected = true, onClick = {})
                SelectableListItem(title = "Night mode", isSelected = false, onClick = {})
            }
        }
    }
}
