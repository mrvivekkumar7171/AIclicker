package com.thesoftmax.aiclicker.core.common.overlays.internal.window.menu

import androidx.compose.animation.EnterExitState
import androidx.compose.animation.core.FiniteAnimationSpec
import androidx.compose.animation.core.Transition
import androidx.compose.animation.core.animateFloat
import androidx.compose.runtime.Composable
import androidx.compose.runtime.State
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.staticCompositionLocalOf

/** A show/hide animation of the menu content, for the screen overlay to follow it. */
internal class MenuVisibilityAnimation(
    val transition: Transition<EnterExitState>,
    val enterSpec: FiniteAnimationSpec<Float>,
    val exitSpec: FiniteAnimationSpec<Float>,
)

/** The animations the menu content is displayed in, from the outer-most to the inner-most one. */
internal val LocalMenuVisibilityAnimations = staticCompositionLocalOf<List<MenuVisibilityAnimation>> { emptyList() }

internal val LocalScreenOverlayWindow = staticCompositionLocalOf<ScreenOverlayWindow> {
    error("No ScreenOverlayWindow provided: ScreenOverlay is only usable in a menu")
}

/**
 * The layers are not composed in the menu window, its animations can't be applied with modifiers: mirror them with an
 * alpha. Animated in the menu composition, so the menu transitions also wait for them.
 */
@Composable
internal fun rememberMenuVisibilityAlpha(): State<Float> {
    val alphas = LocalMenuVisibilityAnimations.current.map { animation ->
        animation.transition.animateFloat(
            transitionSpec = {
                if (targetState == EnterExitState.Visible) animation.enterSpec else animation.exitSpec
            },
            label = "ScreenOverlayAlpha",
        ) { state -> if (state == EnterExitState.Visible) 1f else 0f }
    }

    return remember(alphas) {
        derivedStateOf { alphas.fold(1f) { alpha, animatedAlpha -> alpha * animatedAlpha.value } }
    }
}
