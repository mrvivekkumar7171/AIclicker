package com.thesoftmax.aiclicker.core.common.qstile.domain.model

/** The state of a Quick Settings tile slot, independent of the Android Tile API. */
sealed interface TileSlotState {

    /** No scenario is bound to this slot. */
    data object Unbound : TileSlotState

    /** The bound scenario can be started. */
    data class Ready(val scenarioName: String) : TileSlotState

    /** The bound scenario is loaded: a tap stops it. */
    data class Running(val scenarioName: String) : TileSlotState

    /** The bound scenario can't be started right now. */
    data class Unavailable(val scenarioName: String, val reason: UnavailableReason) : TileSlotState

    enum class UnavailableReason {
        OTHER_SCENARIO_RUNNING,
        TUTORIAL_RUNNING,
    }
}
