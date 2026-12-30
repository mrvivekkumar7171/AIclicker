package com.thesoftmax.aiclicker.core.domain.model.action.toggleevent

/** The kind of item targeted by an [EventToggle]. */
enum class ToggleTarget {
    /** The toggle targets an event. */
    EVENT,
    /** The toggle targets an event group. */
    EVENT_GROUP,
}
