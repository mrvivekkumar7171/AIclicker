package com.thesoftmax.aiclicker.feature.overlay.debugging.ui.dialog.live.conditiontry

import android.graphics.Rect
import android.view.KeyEvent

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.text.BasicText
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.compose.dropUnlessResumed
import androidx.lifecycle.viewmodel.compose.viewModel

import com.thesoftmax.aiclicker.core.base.isStopScenarioKey
import com.thesoftmax.aiclicker.core.common.designsystem.components.overlay.OverlayMenuButton
import com.thesoftmax.aiclicker.core.common.designsystem.components.overlay.OverlayMenuButtonColumn
import com.thesoftmax.aiclicker.core.common.designsystem.components.overlay.OverlayMenuSurface
import com.thesoftmax.aiclicker.core.common.designsystem.preview.ComponentPreviews
import com.thesoftmax.aiclicker.core.common.designsystem.theme.AiClickerTheme
import com.thesoftmax.aiclicker.core.common.overlays.LocalOverlayMenuWindow
import com.thesoftmax.aiclicker.core.common.overlays.OverlayMenuWindow
import com.thesoftmax.aiclicker.core.common.overlays.composable.OverlayKeyEventHandler
import com.thesoftmax.aiclicker.core.common.overlays.composable.OverlayMenuMoveButton
import com.thesoftmax.aiclicker.core.common.overlays.navigation.MenuDestination
import com.thesoftmax.aiclicker.core.common.overlays.navigation.OverlayBackStack
import com.thesoftmax.aiclicker.core.domain.model.condition.ScreenCondition
import com.thesoftmax.aiclicker.core.domain.model.scenario.Scenario
import com.thesoftmax.aiclicker.feature.overlay.debugging.R
import com.thesoftmax.aiclicker.feature.overlay.debugging.ui.dialog.live.DetectionResultsScreenOverlay
import com.thesoftmax.aiclicker.feature.overlay.debugging.ui.dialog.live.uistate.ScreenConditionResultUiState

import kotlin.math.roundToInt

/**
 * Tries [condition] on the current screen, displaying its detection results until the menu is closed, and lets the
 * user find the threshold to use for it.
 *
 * The overlay windows are not restored after a process death, holding [onNewThresholdSelected] in the destination is
 * safe.
 *
 * @param scenario the scenario of the [condition], providing its counters.
 * @param onNewThresholdSelected called with the threshold selected by the user once the menu is closed.
 */
internal class TryImageConditionDestination(
    val scenario: Scenario,
    val condition: ScreenCondition,
    val onNewThresholdSelected: (Int) -> Unit,
) : MenuDestination {
    override val menuPositionKey: String = "DebugTryImageCondition"
}

@Composable
internal fun TryImageConditionScreen(
    backStack: OverlayBackStack,
    destination: TryImageConditionDestination,
    viewModel: TryImageConditionViewModel = viewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val close: () -> Unit = {
        viewModel.stopTry()
        backStack.popUpTo(inclusive = true) { it === destination }
        destination.onNewThresholdSelected(viewModel.getSelectedThreshold())
    }

    OverlayKeyEventHandler { event ->
        if (event.action == KeyEvent.ACTION_DOWN && event.isStopScenarioKey()) {
            close()
            true
        } else false
    }

    TryImageConditionMenu(
        uiState = uiState,
        onBackClicked = dropUnlessResumed(block = close),
        onToggleOverlayVisibilityClicked = viewModel::toggleOverlayVisibility,
        onThresholdChanged = viewModel::setThreshold,
    )

    DetectionResultsScreenOverlay(
        results = listOfNotNull(uiState.result),
        visible = uiState.isOverlayVisible,
    )
}

@Composable
internal fun TryImageConditionMenu(
    uiState: TryImageConditionUiState,
    onBackClicked: () -> Unit,
    onToggleOverlayVisibilityClicked: () -> Unit,
    onThresholdChanged: (Int) -> Unit,
    modifier: Modifier = Modifier,
) {
    OverlayMenuSurface(modifier = modifier) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            OverlayMenuButtonColumn {
                OverlayMenuButton(
                    icon = R.drawable.ds_ic_back,
                    contentDescription = stringResource(R.string.content_desc_go_back),
                    onClick = onBackClicked,
                )
                OverlayMenuButton(
                    icon = if (uiState.isOverlayVisible) R.drawable.ds_ic_visible_on else R.drawable.ds_ic_visible_off,
                    contentDescription = stringResource(R.string.content_desc_toggle_overlay_visibility),
                    onClick = onToggleOverlayVisibilityClicked,
                )
                OverlayMenuMoveButton(
                    icon = R.drawable.ds_ic_move,
                    contentDescription = stringResource(R.string.content_desc_move_menu),
                )
            }

            TryImageConditionResultPanel(uiState = uiState, onThresholdChanged = onThresholdChanged)
        }
    }
}

@Composable
private fun TryImageConditionResultPanel(
    uiState: TryImageConditionUiState,
    onThresholdChanged: (Int) -> Unit,
) {
    val overlayColor = AiClickerTheme.overlay.menuContent

    Column(
        modifier = Modifier
            .width(PANEL_WIDTH)
            .padding(start = AiClickerTheme.spacing.s, end = AiClickerTheme.spacing.xs, top = AiClickerTheme.spacing.m),
    ) {
        Row(modifier = Modifier.fillMaxWidth().height(IntrinsicSize.Min)) {
            ValueColumn(
                title = stringResource(R.string.overlay_title_results),
                value = uiState.result?.resultText.orEmpty(),
                modifier = Modifier.weight(1f).padding(bottom = AiClickerTheme.spacing.l),
            )
            VerticalDivider(
                modifier = Modifier.fillMaxHeight().padding(bottom = AiClickerTheme.spacing.l),
                color = overlayColor,
            )
            ValueColumn(
                title = stringResource(R.string.overlay_title_threshold),
                value = uiState.thresholdText,
                modifier = Modifier.weight(1f),
            )
        }

        Slider(
            value = uiState.threshold.toFloat(),
            onValueChange = { value -> onThresholdChanged(value.roundToInt()) },
            modifier = Modifier.fillMaxWidth(),
            valueRange = MIN_THRESHOLD.toFloat()..MAX_THRESHOLD.toFloat(),
            steps = MAX_THRESHOLD - MIN_THRESHOLD - 1,
            colors = SliderDefaults.colors(
                thumbColor = overlayColor,
                activeTrackColor = overlayColor,
                inactiveTrackColor = overlayColor.copy(alpha = INACTIVE_TRACK_ALPHA),
                activeTickColor = AiClickerTheme.overlay.menuBackground,
                inactiveTickColor = overlayColor,
            ),
        )
    }
}

@Composable
private fun ValueColumn(title: String, value: String, modifier: Modifier = Modifier) {
    val color = AiClickerTheme.overlay.menuContent

    Column(modifier = modifier.padding(horizontal = AiClickerTheme.spacing.xs)) {
        BasicText(
            text = title,
            modifier = Modifier.fillMaxWidth().padding(bottom = AiClickerTheme.spacing.s),
            style = AiClickerTheme.overlay.text.copy(color = color, textAlign = TextAlign.Center),
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
        )
        BasicText(
            text = value,
            modifier = Modifier.fillMaxWidth(),
            style = AiClickerTheme.overlay.textBig.copy(color = color, textAlign = TextAlign.Center),
            maxLines = 1,
        )
    }
}

private val PANEL_WIDTH = 275.dp
private const val INACTIVE_TRACK_ALPHA = 0.3f

@ComponentPreviews
@Composable
private fun TryImageConditionMenuPreview() {
    val previewWindow = object : OverlayMenuWindow {
        override fun moveBy(dx: Int, dy: Int) = Unit
        override val isPositionLocked: Boolean = false
    }

    AiClickerTheme(dynamicColor = false) {
        CompositionLocalProvider(LocalOverlayMenuWindow provides previewWindow) {
            TryImageConditionMenu(
                uiState = TryImageConditionUiState(
                    threshold = 10,
                    thresholdText = "90.00%",
                    result = ScreenConditionResultUiState(
                        positive = false,
                        coordinates = Rect(),
                        confidenceRate = 0.8099,
                        resultText = "80.99%",
                    ),
                ),
                onBackClicked = {},
                onToggleOverlayVisibilityClicked = {},
                onThresholdChanged = {},
            )
        }
    }
}
