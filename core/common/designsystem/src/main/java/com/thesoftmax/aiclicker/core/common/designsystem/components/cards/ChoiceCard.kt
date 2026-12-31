package com.thesoftmax.aiclicker.core.common.designsystem.components.cards

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp

import com.thesoftmax.aiclicker.core.common.designsystem.R
import com.thesoftmax.aiclicker.core.common.designsystem.components.lists.ChoiceListItem
import com.thesoftmax.aiclicker.core.common.designsystem.preview.ComponentPreviews
import com.thesoftmax.aiclicker.core.common.designsystem.theme.AiClickerTheme
import com.thesoftmax.aiclicker.core.common.designsystem.theme.LocalShowDescriptions


/**
 * Card version of a [ChoiceListItem], for the choices displayed in a grid: the icon, with the title and the
 * description below it.
 */
@Composable
fun ChoiceCard(
    title: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    description: String? = null,
    icon: (@Composable () -> Unit)? = null,
) {
    ContentCard(
        modifier = modifier,
        style = CardStyle.Outlined,
        onClick = onClick,
    ) {
        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(AiClickerTheme.spacing.xs),
        ) {
            if (icon != null) {
                Box(
                    modifier = Modifier
                        .padding(bottom = AiClickerTheme.spacing.xs)
                        .size(AiClickerTheme.dimensions.dialogChoiceIconSize),
                    contentAlignment = Alignment.Center,
                ) {
                    icon()
                }
            }

            Text(
                text = title,
                style = AiClickerTheme.typography.listItemTitle,
                textAlign = TextAlign.Center,
            )

            if (description != null && LocalShowDescriptions.current) {
                Text(
                    text = description,
                    style = AiClickerTheme.typography.fieldDescription,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    textAlign = TextAlign.Center,
                )
            }
        }
    }
}

@ComponentPreviews
@Composable
private fun ChoiceCardPreview() {
    AiClickerTheme(dynamicColor = false) {
        Surface {
            Row(
                modifier = Modifier.padding(AiClickerTheme.spacing.l),
                horizontalArrangement = Arrangement.spacedBy(AiClickerTheme.spacing.m),
            ) {
                ChoiceCard(
                    title = "Choice with icon",
                    description = "A description long enough to wrap on several lines.",
                    onClick = {},
                    modifier = Modifier.width(160.dp),
                    icon = { Icon(painterResource(R.drawable.ds_ic_finger), contentDescription = null) },
                )
                ChoiceCard(
                    title = "Choice without icon",
                    description = "Description",
                    onClick = {},
                    modifier = Modifier.width(160.dp),
                )
            }
        }
    }
}
