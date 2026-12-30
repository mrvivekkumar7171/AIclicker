package com.thesoftmax.aiclicker.core.common.designsystem.components.scenario

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp

import com.thesoftmax.aiclicker.core.common.designsystem.R
import com.thesoftmax.aiclicker.core.common.designsystem.preview.ComponentPreviews
import com.thesoftmax.aiclicker.core.common.designsystem.theme.AiClickerTheme

/**
 * Round icon for the type of a scenario, dashed when the scenario is empty.
 *
 * @param badge drawn over the bottom end corner of the avatar, if any.
 */
@Composable
fun ScenarioTypeAvatar(
    isSmart: Boolean,
    isEmpty: Boolean,
    modifier: Modifier = Modifier,
    badge: (@Composable () -> Unit)? = null,
) {
    val colors = MaterialTheme.colorScheme

    Box(
        modifier = modifier
            .size(AvatarSize)
            .then(
                when {
                    isEmpty -> Modifier.dashedCircle(colors.outline)
                    isSmart -> Modifier.background(colors.primaryContainer, CircleShape)
                    else -> Modifier.background(colors.tertiaryContainer, CircleShape)
                }
            ),
        contentAlignment = Alignment.Center,
    ) {
        Icon(
            painter = painterResource(if (isSmart) R.drawable.ds_ic_scenario_smart else R.drawable.ds_ic_scenario_dumb),
            contentDescription = null,
            modifier = Modifier.size(IconSize),
            tint = when {
                isEmpty -> colors.onSurfaceVariant
                isSmart -> colors.onPrimaryContainer
                else -> colors.onTertiaryContainer
            },
        )

        if (badge != null) {
            Box(
                modifier = Modifier
                    .align(Alignment.BottomEnd)
                    .offset(x = BadgeOffset, y = BadgeOffset),
            ) {
                badge()
            }
        }
    }
}

private fun Modifier.dashedCircle(color: Color): Modifier = drawBehind {
    val strokeWidth = DashedStrokeWidth.toPx()
    val dashLength = DashLength.toPx()

    drawCircle(
        color = color,
        radius = (size.minDimension - strokeWidth) / 2,
        style = Stroke(
            width = strokeWidth,
            pathEffect = PathEffect.dashPathEffect(floatArrayOf(dashLength, dashLength)),
        ),
    )
}

private val AvatarSize = 40.dp
private val IconSize = 22.dp
private val BadgeOffset = 5.dp
private val DashedStrokeWidth = 1.5.dp
private val DashLength = 3.dp

@ComponentPreviews
@Composable
private fun ScenarioTypeAvatarPreview() {
    AiClickerTheme(dynamicColor = false) {
        Surface {
            Row(
                modifier = Modifier.padding(AiClickerTheme.spacing.l),
                horizontalArrangement = Arrangement.spacedBy(AiClickerTheme.spacing.l),
            ) {
                ScenarioTypeAvatar(isSmart = true, isEmpty = false)
                ScenarioTypeAvatar(isSmart = false, isEmpty = false)
                ScenarioTypeAvatar(isSmart = true, isEmpty = true)
                ScenarioTypeAvatar(isSmart = false, isEmpty = true)
                ScenarioTypeAvatar(
                    isSmart = true,
                    isEmpty = false,
                    badge = { Box(Modifier.size(20.dp).background(MaterialTheme.colorScheme.primary, CircleShape)) },
                )
            }
        }
    }
}
