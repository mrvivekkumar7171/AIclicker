package com.thesoftmax.aiclicker.core.domain.model.event

/** What the processor does once an [Event] is fulfilled and its actions are executed. */
enum class EventExecutionFlow {
    /** Stop processing this frame. The next frame restarts from the first event of the list. */
    BREAK_FRAME,
    /** Skip the remaining events of this event's group, and continue with the next group on the same frame. */
    BREAK_GROUP,
    /** Continue with the next event of the list, on the same frame. */
    CONTINUE,
}
