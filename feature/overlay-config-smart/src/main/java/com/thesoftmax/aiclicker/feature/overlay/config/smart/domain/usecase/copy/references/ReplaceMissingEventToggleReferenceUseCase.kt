package com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.usecase.copy.references

import android.util.Log
import com.thesoftmax.aiclicker.core.domain.model.action.Action
import com.thesoftmax.aiclicker.core.domain.model.action.ToggleEvent
import com.thesoftmax.aiclicker.core.domain.model.action.toggleevent.EventToggle
import javax.inject.Inject

class ReplaceMissingEventToggleReferenceUseCase @Inject constructor() {

    /**
     * Replace all toggles of the action. The replacement is picked among the groups and events of the scenario, so it
     * fixes the missing references of both target kinds at once.
     *
     * @param replacement the new toggles of the action, targeting groups and events.
     * @return the updated action, or null if the action is not a [ToggleEvent].
     */
    operator fun invoke(
        action: Action,
        replacement: List<EventToggle>,
    ): Action? {
        if (action !is ToggleEvent) {
            Log.e(TAG, "Can't replace, action is not a ToggleEvent action.")
            return null
        }

        return action.copy(eventToggles = replacement)
    }
}

private const val TAG = "ReplaceMissingEventToggleReferenceUseCase"