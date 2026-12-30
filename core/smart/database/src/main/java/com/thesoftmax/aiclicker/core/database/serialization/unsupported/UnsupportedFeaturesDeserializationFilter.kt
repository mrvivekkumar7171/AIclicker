package com.thesoftmax.aiclicker.core.database.serialization.unsupported

import android.os.Build
import android.util.Log
import com.thesoftmax.aiclicker.core.database.entity.ActionType
import com.thesoftmax.aiclicker.core.database.entity.CompleteScenario
import com.thesoftmax.aiclicker.core.database.entity.GestureFingerMotionType


internal fun CompleteScenario.filterUnsupportedFeatures(): CompleteScenario {
    // Holding a finger still requires stroke continuation, only available from Android O.
    if (Build.VERSION.SDK_INT < Build.VERSION_CODES.O) {
        Log.w(TAG, "Removing all gesture finger wait motions, not supported on this Android version.")
        return withoutGestureWaitMotions()
    }

    return this
}

private fun CompleteScenario.withoutGestureWaitMotions(): CompleteScenario =
    copy(
        eventGroups = eventGroups.map { completeGroup ->
            completeGroup.copy(
                events = completeGroup.events.map { completeEvent ->
                    completeEvent.copy(
                        actions = completeEvent.actions.map { completeAction ->
                            // A click wait motion is only there to hold its press duration, it is never continuing
                            // a stroke
                            if (completeAction.action.type == ActionType.CLICK) return@map completeAction

                            completeAction.copy(
                                gestureFingers = completeAction.gestureFingers.map { fingerWithMotions ->
                                    fingerWithMotions.copy(
                                        motions = fingerWithMotions.motions.filter { motion ->
                                            motion.motionType != GestureFingerMotionType.WAIT
                                        },
                                    )
                                },
                            )
                        },
                    )
                },
            )
        },
    )

private const val TAG = "UnsupportedFeaturesFilter"