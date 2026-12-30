package com.thesoftmax.aiclicker.core.common.designsystem.components.lists

import androidx.annotation.DrawableRes
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp

import com.thesoftmax.aiclicker.core.common.designsystem.R
import com.thesoftmax.aiclicker.core.common.designsystem.components.cards.CardStyle
import com.thesoftmax.aiclicker.core.common.designsystem.components.cards.ContentCard
import com.thesoftmax.aiclicker.core.common.designsystem.preview.ComponentPreviews
import com.thesoftmax.aiclicker.core.common.designsystem.theme.AiClickerTheme

/**
 * Title of a group of fields, such as a section of the settings, preceded by an icon in a tinted circle,
 * all in a filled card. The card content start padding matches the fields one, so the icon aligns with their titles.
 */
@Composable
fun SectionHeader(
    title: String,
    @DrawableRes icon: Int,
    modifier: Modifier = Modifier,
) {
    ContentCard(
        modifier = modifier
            .fillMaxWidth()
            .padding(top = AiClickerTheme.spacing.l, bottom = AiClickerTheme.spacing.m)
            .semantics(mergeDescendants = true) { heading() },
        style = CardStyle.Filled,
        contentPadding = PaddingValues(horizontal = AiClickerTheme.spacing.l, vertical = AiClickerTheme.spacing.s),
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
                modifier = Modifier
                    .size(IconContainerSize)
                    .background(color = MaterialTheme.colorScheme.primaryContainer, shape = CircleShape),
                contentAlignment = Alignment.Center,
            ) {
                Icon(
                    painter = painterResource(icon),
                    contentDescription = null,
                    modifier = Modifier.size(IconSize),
                    tint = MaterialTheme.colorScheme.onPrimaryContainer,
                )
            }

            Text(
                text = title,
                modifier = Modifier.padding(start = AiClickerTheme.spacing.m),
                color = MaterialTheme.colorScheme.onSurface,
                style = AiClickerTheme.typography.sectionHeader,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
        }
    }
}

private val IconContainerSize = 32.dp
private val IconSize = 18.dp

@ComponentPreviews
@Composable
private fun SectionHeaderPreview() {
    AiClickerTheme(dynamicColor = false) {
        Surface {
            Column {
                SectionHeader(title = "Section title", icon = R.drawable.ds_ic_settings)
                SectionHeader(
                    title = "Section with a very long title that doesn't fit on a single line",
                    icon = R.drawable.ds_ic_help,
                )
            }
        }
    }
}
