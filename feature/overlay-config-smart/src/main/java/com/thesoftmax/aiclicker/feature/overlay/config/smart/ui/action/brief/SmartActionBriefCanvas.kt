package com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.action.brief

import android.graphics.Bitmap
import android.graphics.PointF

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

import com.thesoftmax.aiclicker.core.common.designsystem.preview.ScreenPreviews
import com.thesoftmax.aiclicker.core.common.designsystem.theme.AiClickerTheme
import com.thesoftmax.aiclicker.core.domain.model.condition.ScreenCondition
import com.thesoftmax.aiclicker.core.ui.composable.brief.ClickBriefVisualization
import com.thesoftmax.aiclicker.core.ui.composable.brief.GestureBriefVisualization
import com.thesoftmax.aiclicker.core.ui.composable.brief.IconBriefVisualization
import com.thesoftmax.aiclicker.core.ui.composable.brief.PauseBriefVisualization
import com.thesoftmax.aiclicker.core.ui.model.GestureAnimationSegment
import com.thesoftmax.aiclicker.core.ui.model.GestureDescription
import com.thesoftmax.aiclicker.core.ui.model.GestureFingerPath
import com.thesoftmax.aiclicker.core.ui.model.GestureWaypoint
import com.thesoftmax.aiclicker.core.ui.model.GestureWaypointCondition
import com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.model.action.ActionBriefVisualization
import com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.condition.item.ScreenConditionThumbnail

@Composable
internal fun SmartActionBriefCanvas(
    visualization: ActionBriefVisualization,
    animate: Boolean,
    bitmapProvider: suspend (ScreenCondition.Image) -> Bitmap?,
    modifier: Modifier = Modifier,
) {
    when (visualization) {
        is ActionBriefVisualization.Click -> ClickBriefVisualization(
            position = visualization.position,
            pressDurationMs = visualization.pressDurationMs,
            animate = animate,
            modifier = modifier,
            clickedContent = visualization.condition?.let { condition ->
                {
                    ScreenConditionThumbnail(
                        visualization = condition,
                        bitmapProvider = bitmapProvider,
                        modifier = Modifier
                            .align(Alignment.Center)
                            .size(ClickedConditionSize)
                            .clip(MaterialTheme.shapes.medium)
                            .background(MaterialTheme.colorScheme.surfaceVariant),
                    )
                }
            },
        )

        is ActionBriefVisualization.Gesture ->
            GestureBriefVisualization(visualization.description, animate, modifier)
        is ActionBriefVisualization.Pause ->
            PauseBriefVisualization(visualization.durationMs, animate, modifier)
        is ActionBriefVisualization.Icon ->
            IconBriefVisualization(visualization.icon, modifier)
    }
}

private val ClickedConditionSize = 96.dp

@ScreenPreviews
@Composable
private fun SmartActionBriefCanvasGesturePreview() {
    AiClickerTheme(dynamicColor = false) {
        SmartActionBriefCanvas(
            visualization = ActionBriefVisualization.Gesture(
                GestureDescription(
                    fingers = listOf(
                        GestureFingerPath(
                            waypoints = listOf(
                                GestureWaypoint(PointF(200f, 400f)),
                                GestureWaypoint(
                                    position = PointF(700f, 900f),
                                    condition = GestureWaypointCondition(label = "Victory"),
                                ),
                            ),
                            durationMs = 500,
                            animationSegments = listOf(GestureAnimationSegment.Move(0, 1, 500)),
                        ),
                        GestureFingerPath(
                            waypoints = listOf(GestureWaypoint(PointF(300f, 1400f))),
                            isHeld = true,
                        ),
                    ),
                    totalDurationMs = 500,
                ),
            ),
            animate = false,
            bitmapProvider = { null },
            modifier = Modifier.background(Color.DarkGray),
        )
    }
}
