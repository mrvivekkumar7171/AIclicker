package com.thesoftmax.aiclicker.core.common.designsystem.components.lists

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign

import com.thesoftmax.aiclicker.core.common.designsystem.preview.ComponentPreviews
import com.thesoftmax.aiclicker.core.common.designsystem.theme.AiClickerTheme
import com.thesoftmax.aiclicker.core.common.designsystem.theme.LocalShowDescriptions


/**
 * Displayed instead of a list without any item, explaining what the list is for.
 * It is centered vertically within its minimum height constraint, scrolling when it doesn't fit its maximum height.
 */
@Composable
fun EmptyListContent(
    title: String,
    modifier: Modifier = Modifier,
    description: String? = null,
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = AiClickerTheme.spacing.xl, vertical = AiClickerTheme.spacing.xxl),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Text(
            text = title,
            style = AiClickerTheme.typography.emptyTitle,
            color = MaterialTheme.colorScheme.onSurface,
            textAlign = TextAlign.Center,
        )

        if (description != null && LocalShowDescriptions.current) {
            HorizontalDivider(modifier = Modifier.padding(vertical = AiClickerTheme.spacing.l))

            Text(
                text = description,
                style = AiClickerTheme.typography.emptyDescription,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center,
            )
        }
    }
}

@ComponentPreviews
@Composable
private fun EmptyListContentPreview() {
    AiClickerTheme(dynamicColor = false) {
        Surface {
            EmptyListContent(
                title = "No items",
                description = "Click on the add button below to create a new item.",
            )
        }
    }
}
