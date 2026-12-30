package com.thesoftmax.aiclicker.core.common.navigation.navigator

import androidx.annotation.MainThread

/** Entry point of the smart scenario overlay UI, for the service: the destinations stay internal to their module. */
interface SmartConfigNavigator {

    /** @param onStopClicked called when the user stops the scenario from the menu. */
    @MainThread
    fun showMainMenu(onStopClicked: () -> Unit)

    /** @return true if the user is editing the scenario: closing the overlays above the main menu loses changes. */
    @MainThread
    fun isEditingScenario(): Boolean

    /**
     * Go back to the main menu, closing everything above it and cancelling the current scenario edition, if any. Nothing
     * is done if the main menu is not displayed.
     */
    @MainThread
    fun closeOverMainMenu()

    /** Go back to the main menu, cancelling the current scenario edition. Nothing is done if it is not displayed. */
    @MainThread
    fun onMediaProjectionLost()
}
