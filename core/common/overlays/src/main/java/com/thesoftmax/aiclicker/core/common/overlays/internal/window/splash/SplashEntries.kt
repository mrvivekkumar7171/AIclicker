package com.thesoftmax.aiclicker.core.common.overlays.internal.window.splash

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibilityScope
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Modifier

import com.thesoftmax.aiclicker.core.common.overlays.internal.backstack.OverlayEntry
import com.thesoftmax.aiclicker.core.common.overlays.internal.window.WINDOW_HIDE_DURATION_MS
import com.thesoftmax.aiclicker.core.common.overlays.internal.window.WINDOW_SHOW_DURATION_MS

/** Only one fullscreen entry at a time: cross fade when it is replaced. */
@Composable
internal fun SplashEntries(
    entries: List<OverlayEntry>,
    touchForwarder: TouchForwarder,
    entryContent: @Composable AnimatedVisibilityScope.(OverlayEntry) -> Unit,
) {
    CompositionLocalProvider(LocalTouchForwardingWindow provides touchForwarder) {
        EntriesCrossFade(entries, entryContent)
    }
}

@Composable
private fun EntriesCrossFade(
    entries: List<OverlayEntry>,
    entryContent: @Composable AnimatedVisibilityScope.(OverlayEntry) -> Unit,
) {
    AnimatedContent(
        targetState = entries.last(),
        transitionSpec = {
            fadeIn(tween(WINDOW_SHOW_DURATION_MS)) togetherWith fadeOut(tween(WINDOW_HIDE_DURATION_MS))
        },
        contentKey = OverlayEntry::id,
        modifier = Modifier.fillMaxSize(),
        label = "FullscreenEntryTransition",
    ) { entry ->
        entryContent(this, entry)
    }
}
