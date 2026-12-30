package com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.condition.item

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedCard
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp

import com.thesoftmax.aiclicker.core.base.identifier.Identifier
import com.thesoftmax.aiclicker.core.common.designsystem.preview.ComponentPreviews
import com.thesoftmax.aiclicker.core.common.designsystem.theme.AiClickerTheme
import com.thesoftmax.aiclicker.feature.overlay.config.smart.R
import com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.model.condition.TriggerConditionUiItem

/**
 * A trigger condition, with its type icon as thumbnail. It has the same layout than the [ScreenConditionCard], allowing
 * to display both in the same list. Its size is set by the [modifier], usually to [ScreenConditionCardSize].
 */
@Composable
internal fun TriggerConditionCard(
    item: TriggerConditionUiItem,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    alias: String? = null,
) {
    OutlinedCard(
        onClick = onClick,
        modifier = modifier,
        border =
            if (item.isInError) BorderStroke(ErrorBorderWidth, MaterialTheme.colorScheme.error)
            else CardDefaults.outlinedCardBorder(),
    ) {
        Box(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .background(MaterialTheme.colorScheme.surfaceVariant),
            contentAlignment = Alignment.Center,
        ) {
            Icon(
                painter = painterResource(item.icon),
                contentDescription = null,
                modifier = Modifier.size(TriggerIconSize),
                tint = MaterialTheme.colorScheme.onSurfaceVariant,
            )

            alias?.let {
                ConditionAliasBadge(
                    alias = it,
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(AiClickerTheme.spacing.xs),
                )
            }
        }

        HorizontalDivider()

        Column(modifier = Modifier.padding(vertical = AiClickerTheme.spacing.xxs)) {
            Text(
                text = item.name,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = AiClickerTheme.spacing.s),
                style = MaterialTheme.typography.bodySmall,
                textAlign = TextAlign.Center,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )

            Text(
                text = item.description,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = AiClickerTheme.spacing.s)
                    .padding(top = AiClickerTheme.spacing.xxs),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
        }
    }
}

private val TriggerIconSize = 40.dp
private val ErrorBorderWidth = 2.dp

@ComponentPreviews
@Composable
private fun TriggerConditionCardPreview() {
    AiClickerTheme(dynamicColor = false) {
        Surface {
            Row(
                modifier = Modifier.padding(AiClickerTheme.spacing.l),
                horizontalArrangement = Arrangement.spacedBy(AiClickerTheme.spacing.s),
            ) {
                TriggerConditionCard(
                    item = TriggerConditionUiItem(
                        id = Identifier(id = 1L),
                        name = "Every 10s",
                        description = "10 s",
                        icon = R.drawable.ic_condition_timer_reached,
                        isInError = false,
                    ),
                    onClick = {},
                    modifier = Modifier.size(ScreenConditionCardSize),
                    alias = "B",
                )
                TriggerConditionCard(
                    item = TriggerConditionUiItem(
                        id = Identifier(id = 2L),
                        name = "Counter",
                        description = "Score > 10",
                        icon = R.drawable.ic_condition_counter_reached,
                        isInError = true,
                    ),
                    onClick = {},
                    modifier = Modifier.size(ScreenConditionCardSize),
                )
            }
        }
    }
}
