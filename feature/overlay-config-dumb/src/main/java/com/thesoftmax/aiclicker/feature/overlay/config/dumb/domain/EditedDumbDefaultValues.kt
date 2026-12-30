package com.thesoftmax.aiclicker.feature.overlay.config.dumb.domain

import android.content.Context
import com.thesoftmax.aiclicker.feature.overlay.config.dumb.R
import com.thesoftmax.aiclicker.feature.overlay.config.dumb.data.getClickPressDurationConfig
import com.thesoftmax.aiclicker.feature.overlay.config.dumb.data.getClickRepeatCountConfig
import com.thesoftmax.aiclicker.feature.overlay.config.dumb.data.getClickRepeatDelayConfig
import com.thesoftmax.aiclicker.feature.overlay.config.dumb.data.getDumbConfigPreferences
import com.thesoftmax.aiclicker.feature.overlay.config.dumb.data.getPauseDurationConfig

internal fun Context.getDefaultDumbClickName(): String =
    getString(R.string.default_dumb_click_name)

internal fun Context.getDefaultDumbClickDurationMs(): Long = getDumbConfigPreferences()
    .getClickPressDurationConfig(resources.getInteger(R.integer.default_dumb_click_press_duration).toLong())

internal fun Context.getDefaultDumbClickRepeatCount(): Int = getDumbConfigPreferences()
    .getClickRepeatCountConfig(1)

internal fun Context.getDefaultDumbClickRepeatDelay(): Long = getDumbConfigPreferences()
    .getClickRepeatDelayConfig(0)

internal fun Context.getDefaultDumbGestureName(): String =
    getString(R.string.default_dumb_gesture_name)

internal fun Context.getDefaultDumbPauseName(): String =
    getString(R.string.default_dumb_pause_name)

internal fun Context.getDefaultDumbPauseDurationMs(): Long = getDumbConfigPreferences()
    .getPauseDurationConfig(resources.getInteger(R.integer.default_dumb_pause_duration).toLong())
