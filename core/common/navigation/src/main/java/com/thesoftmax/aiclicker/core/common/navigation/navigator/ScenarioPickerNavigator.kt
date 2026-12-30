package com.thesoftmax.aiclicker.core.common.navigation.navigator

import androidx.annotation.MainThread

import com.thesoftmax.aiclicker.core.base.ScenarioRef

/** Entry point of the overlay scenario picker, for the service: its destination stays internal to its module. */
interface ScenarioPickerNavigator {

    /**
     * Push the pick-only scenario list on the overlay back stack. It is popped before any callback is called, and at
     * most one of them is called: none if it is removed by someone else (back stack cleared...).
     *
     * @param currentScenario the scenario loaded in the overlay, highlighted in the list.
     * @param onPicked called with the scenario picked by the user, never [currentScenario].
     * @param onDismissed called when the list is closed without picking another scenario: back, close button, or
     * [currentScenario] picked.
     */
    @MainThread
    fun show(currentScenario: ScenarioRef, onPicked: (ScenarioRef) -> Unit, onDismissed: () -> Unit)

    /** @return true if the picker is the top destination of the overlay back stack. */
    @MainThread
    fun isShown(): Boolean
}
