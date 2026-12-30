package com.thesoftmax.aiclicker.core.common.tutorial.internal.monitoring

import android.graphics.Rect

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

/** The state of a composable monitored by the tutorials, reported by Modifier.tutorialMonitored. */
internal class MonitoredElement {

    private val _position: MutableStateFlow<Rect> = MutableStateFlow(Rect())
    val position: StateFlow<Rect> = _position

    private val _text: MutableStateFlow<String?> = MutableStateFlow(null)
    val text: StateFlow<String?> = _text


    fun setPosition(position: Rect) {
        _position.value = position
    }

    fun setText(text: String?) {
        _text.value = text
    }

    fun reset() {
        _position.value = Rect()
        _text.value = null
    }
}
