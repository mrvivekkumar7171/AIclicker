package com.thesoftmax.aiclicker.feature.overlay.config.dumb.ui.brief

import android.content.res.Configuration
import android.graphics.Point

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.DpSize
import androidx.compose.ui.unit.dp

import com.thesoftmax.aiclicker.core.base.identifier.Identifier
import com.thesoftmax.aiclicker.core.common.designsystem.preview.ComponentPreviews
import com.thesoftmax.aiclicker.core.common.designsystem.theme.AiClickerTheme
import com.thesoftmax.aiclicker.core.dumb.domain.model.DumbAction
import com.thesoftmax.aiclicker.feature.overlay.config.dumb.R
import com.thesoftmax.aiclicker.feature.overlay.config.dumb.ui.actions.copy.DumbActionDetails

/** A dumb action in the panel of the [DumbScenarioBriefMenu], centered in the space given to it. */
@Composable
internal fun DumbActionBriefCard(
    details: DumbActionDetails,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val isLandscape = LocalConfiguration.current.orientation == Configuration.ORIENTATION_LANDSCAPE
    val cardWidth = if (isLandscape) BriefCardWidthLandscape else BriefCardWidthPortrait

    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Card(onClick = onClick, modifier = modifier.width(cardWidth).fillMaxHeight()) {
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = AiClickerTheme.spacing.l),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Icon(
                    painter = painterResource(details.icon),
                    contentDescription = null,
                    modifier = Modifier
                        .padding(end = AiClickerTheme.spacing.m)
                        .size(AiClickerTheme.dimensions.dialogChoiceIconSize),
                )
                Column(
                    modifier = Modifier.weight(1f).padding(start = AiClickerTheme.spacing.xs),
                    verticalArrangement = Arrangement.spacedBy(AiClickerTheme.spacing.xxs),
                ) {
                    Text(
                        text = details.name,
                        modifier = Modifier.fillMaxWidth(),
                        style = AiClickerTheme.typography.cardTitle,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                    DetailsText(
                        text = details.detailsText,
                        isError = details.haveError,
                    )
                    details.repeatCountText?.let { repeatCountText ->
                        DetailsText(text = repeatCountText, isError = false)
                    }
                }
            }
        }
    }
}

@Composable
private fun DetailsText(text: String, isError: Boolean) {
    Text(
        text = text,
        modifier = Modifier.fillMaxWidth(),
        style = MaterialTheme.typography.bodyMedium,
        color = if (isError) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.onSurfaceVariant,
        fontStyle = FontStyle.Italic,
        maxLines = 1,
        overflow = TextOverflow.Ellipsis,
    )
}

/** The width of the items of the brief panel in portrait. */
internal val BriefCardWidthPortrait: Dp = 300.dp
private val BriefCardWidthLandscape: Dp = 225.dp

/** The size of the items of the brief panel in landscape. */
internal val DumbBriefCardLandscapeSize: DpSize = DpSize(BriefCardWidthLandscape, 80.dp)

@ComponentPreviews
@Composable
private fun DumbActionBriefCardPreview() {
    val click = DumbAction.DumbClick(
        id = Identifier(id = 1L),
        scenarioId = Identifier(id = 1L),
        name = "Click on the button",
        priority = 0,
        position = Point(120, 450),
        pressDurationMs = 50,
        repeatCount = 10,
        isRepeatInfinite = false,
        repeatDelayMs = 0,
    )

    AiClickerTheme(dynamicColor = false) {
        Column(
            modifier = Modifier.width(400.dp).padding(AiClickerTheme.spacing.l),
            verticalArrangement = Arrangement.spacedBy(AiClickerTheme.spacing.s),
        ) {
            Box(modifier = Modifier.fillMaxWidth().height(80.dp)) {
                DumbActionBriefCard(
                    details = DumbActionDetails(
                        icon = R.drawable.ic_action_click,
                        name = click.name,
                        detailsText = "During 50 ms",
                        repeatCountText = "Repeat 10 times",
                        haveError = false,
                        action = click,
                    ),
                    onClick = {},
                )
            }
            Box(modifier = Modifier.fillMaxWidth().height(80.dp)) {
                DumbActionBriefCard(
                    details = DumbActionDetails(
                        icon = R.drawable.ic_action_pause,
                        name = "",
                        detailsText = "Invalid action",
                        repeatCountText = null,
                        haveError = true,
                        action = DumbAction.DumbPause(
                            id = Identifier(id = 2L),
                            scenarioId = Identifier(id = 1L),
                            name = "",
                            pauseDurationMs = 1000,
                        ),
                    ),
                    onClick = {},
                )
            }
        }
    }
}
