package com.thesoftmax.aiclicker.feature.tutorial.ui.game

import android.graphics.Point

import androidx.compose.foundation.layout.size
import androidx.compose.material3.OutlinedCard
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.layout.positionInWindow
import androidx.compose.ui.unit.dp

import com.thesoftmax.aiclicker.core.common.designsystem.preview.ComponentPreviews
import com.thesoftmax.aiclicker.core.common.designsystem.theme.KlickrTheme

import kotlin.math.roundToInt

/**
 * Space for the floating menu, locked on top of it during a tutorial game.
 *
 * @param onPositioned called with the position of the floating menu, in window coordinates.
 */
@Composable
internal fun TutorialGameMenuPlaceholder(
    isVisible: Boolean,
    onPositioned: (Point) -> Unit,
    modifier: Modifier = Modifier,
) {
    OutlinedCard(
        modifier = modifier
            .size(width = MENU_PLACEHOLDER_WIDTH, height = MENU_PLACEHOLDER_HEIGHT)
            .alpha(if (isVisible) 1f else 0f)
            .onGloballyPositioned { coordinates ->
                val position = coordinates.positionInWindow()
                onPositioned(Point(position.x.roundToInt(), position.y.roundToInt()))
            },
    ) {}
}

private val MENU_PLACEHOLDER_WIDTH = 56.dp
private val MENU_PLACEHOLDER_HEIGHT = 152.dp

@ComponentPreviews
@Composable
private fun TutorialGameMenuPlaceholderPreview() {
    KlickrTheme(dynamicColor = false) {
        Surface {
            TutorialGameMenuPlaceholder(isVisible = true, onPositioned = {})
        }
    }
}
