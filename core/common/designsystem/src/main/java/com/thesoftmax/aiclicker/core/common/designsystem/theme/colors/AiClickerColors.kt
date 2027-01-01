package com.thesoftmax.aiclicker.core.common.designsystem.theme.colors

import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

/** App specific colors that have no Material 3 role. They follow the light/dark mode, but not dynamic colors. */
@Immutable
data class AiClickerColors(
    val eventConditions: Color,
    val eventActions: Color,
    val eventState: Color,
    val eventTest: Color,
    val debugTimelineBase: Color,
    val debugTimelineEvent: Color,
    val debugTimelineHold: Color,
    val debugTimelineRelease: Color,
    val gesturePress: Color,
    val gestureRelease: Color,
    val gestureMove: Color,
    val gestureWait: Color,
    val gestureAdd: Color,
    val gestureFingerHeld: Color,
    val gestureFingers: List<FingerColors>,
    val fadeBackground: Color,
    val warning: Color,
    val warningContainer: Color,
    val success: Color,
)

@Immutable
data class FingerColors(
    val finger: Color,
    val label: Color,
)

private val GestureFingers = listOf(
    FingerColors(finger = Color(0xFFFFFFFF), label = Color(0xFF000000)),
    FingerColors(finger = Color(0xFF2196F3), label = Color(0xFFFFFFFF)),
    FingerColors(finger = Color(0xFF4CAF50), label = Color(0xFFFFFFFF)),
    FingerColors(finger = Color(0xFFFFEB3B), label = Color(0xFF000000)),
    FingerColors(finger = Color(0xFF673AB7), label = Color(0xFFFFFFFF)),
)

internal val LightAiClickerColors = AiClickerColors(
    eventConditions = Color(0xFF006688),
    eventActions = Color(0xFF006688),
    eventState = Color(0xFF006688),
    eventTest = Color(0xFF000000),
    debugTimelineBase = Color(0xFF000000),
    debugTimelineEvent = Color(0xFF2196F3),
    debugTimelineHold = Color(0xFFFF9800),
    debugTimelineRelease = Color(0xFFF44336),
    gesturePress = Color(0xFF2196F3),
    gestureRelease = Color(0xFFF44336),
    gestureMove = Color(0xFF4CAF50),
    gestureWait = Color(0xFFFF9800),
    gestureAdd = Color(0xFF000000),
    gestureFingerHeld = Color(0xFFF44336),
    gestureFingers = GestureFingers,
    fadeBackground = Color(0xBBFFFFFF),
    warning = Color(0xFF9A6200),
    warningContainer = Color(0xFFFFE6C2),
    success = Color(0xFF007E2B),
)

internal val DarkAiClickerColors = LightAiClickerColors.copy(
    eventConditions = Color(0xFF285F7A),
    eventActions = Color(0xFF285F7A),
    eventState = Color(0xFF285F7A),
    eventTest = Color(0xFFFFFFFF),
    debugTimelineBase = Color(0xFFFFFFFF),
    debugTimelineEvent = Color(0xFF718DF5),
    debugTimelineHold = Color(0xFFFFAB91),
    debugTimelineRelease = Color(0xFFED666A),
    gestureAdd = Color(0xFFFFFFFF),
    fadeBackground = Color(0xBB000000),
    warning = Color(0xFFFFC266),
    warningContainer = Color(0xFF3A2E14),
    success = Color(0xFF05A142),
)

internal val LocalAiClickerColors = staticCompositionLocalOf { LightAiClickerColors }
