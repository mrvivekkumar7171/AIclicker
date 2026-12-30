package com.thesoftmax.aiclicker.feature.qstile.ui

/** Steps of the scenario start from the Quick Settings tile. */
internal sealed interface QSTileLauncherUiState {

    /** The service permissions must be requested before starting the scenario. */
    data object RequestPermissions : QSTileLauncherUiState

    /** The smart scenario needs the screen capture permission. */
    data class RequestMediaProjection(val forceEntireScreen: Boolean) : QSTileLauncherUiState

    /** The screen capture permission screen is displayed, waiting for its result. */
    data object WaitingMediaProjection : QSTileLauncherUiState

    /** The user refused to share the screen. */
    data object MediaProjectionDenied : QSTileLauncherUiState

    /** The device can't display the screen capture permission screen. */
    data object UnsupportedDevice : QSTileLauncherUiState

    /** The scenario is started: the other activities of the application must be closed with the launcher. */
    data object ScenarioStarted : QSTileLauncherUiState

    /** Nothing left to do, the launcher can be closed. */
    data object Finished : QSTileLauncherUiState
}
