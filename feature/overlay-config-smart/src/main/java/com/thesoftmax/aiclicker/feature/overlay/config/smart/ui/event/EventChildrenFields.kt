package com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.event

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.Role
import com.thesoftmax.aiclicker.core.common.designsystem.components.fields.Chevron
import com.thesoftmax.aiclicker.core.common.designsystem.components.fields.SelectorField
import com.thesoftmax.aiclicker.core.common.designsystem.components.text.FieldDescription
import com.thesoftmax.aiclicker.core.common.designsystem.preview.ComponentPreviews
import com.thesoftmax.aiclicker.core.common.designsystem.theme.AiClickerTheme
import com.thesoftmax.aiclicker.core.common.designsystem.theme.LocalShowDescriptions
import com.thesoftmax.aiclicker.feature.overlay.config.smart.R
import com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.action.item.EventActionCard

/** A field displayed instead of the children of the event when there is none, always in error. */
@Composable
internal fun EmptyChildrenField(title: String, description: String, onClick: () -> Unit, modifier: Modifier = Modifier) {
    SelectorField(
        title = title,
        onClick = onClick,
        modifier = modifier,
        description = if (LocalShowDescriptions.current) FieldDescription.Single(description) else null,
        isError = true,
    )
}

/** The children of the event, scrolling horizontally. A click outside of a child opens the list. */
@Composable
internal fun ChildrenRow(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    content: LazyListScope.() -> Unit,
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .clickable(role = Role.Button, onClick = onClick),
        horizontalArrangement = Arrangement.spacedBy(AiClickerTheme.spacing.m),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        LazyRow(
            modifier = Modifier.weight(1f),
            contentPadding = PaddingValues(vertical = AiClickerTheme.spacing.s),
            horizontalArrangement = Arrangement.spacedBy(AiClickerTheme.spacing.s),
            content = content,
        )

        Chevron()
    }
}

@ComponentPreviews
@Composable
private fun EventChildrenFieldsPreview() {
    AiClickerTheme(dynamicColor = false) {
        Surface {
            Column(
                modifier = Modifier.padding(AiClickerTheme.spacing.l),
                verticalArrangement = Arrangement.spacedBy(AiClickerTheme.spacing.l),
            ) {
                EmptyChildrenField(
                    title = "No actions",
                    description = "Add at least one action to the event",
                    onClick = {},
                    modifier = Modifier,
                )
                ChildrenRow(onClick = {}, modifier = Modifier) {
                    items(
                        listOf(
                            EventChildUiItem(icon = R.drawable.ic_action_click, name = "Click on reward", isInError = false),
                            EventChildUiItem(icon = R.drawable.ic_action_pause, name = "Wait", isInError = true),
                        )
                    ) { item -> EventActionCard(item = item, onClick = {}) }
                }
            }
        }
    }
}