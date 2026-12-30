package com.thesoftmax.aiclicker.feature.overlay.debugging.ui.dialog.report.timeline.filter

import com.thesoftmax.aiclicker.core.smart.debugging.domain.model.report.DebugReportEventOccurrence

/** Types of filters that can be applied to the debug timeline. */
sealed interface DebugReportTimelineFilter {

    /** @return true if the event should be filtered by this filter, false if not. */
    fun shouldFilter(occurrence: DebugReportEventOccurrence): Boolean

    /**
     * Filter on a range of time.
     * @param lowerBoundMs The lower bound of the filter in milliseconds.
     * @param upperBoundMs The upper bound of the filter in milliseconds.
     */
    data class Time(val lowerBoundMs: Long, val upperBoundMs: Long) : DebugReportTimelineFilter {
        override fun shouldFilter(occurrence: DebugReportEventOccurrence): Boolean =
            occurrence.relativeTimestampMs !in lowerBoundMs..upperBoundMs
    }

    /**
     * Filter on the Events occurrences.
     * @param filterAll if true, filter all Events occurrences.
     * @param filteredIds only used if [filterAll] is false. Specify the ids of the Events to filters.
     */
    data class Events(val filterAll: Boolean = false, val filteredIds: Set<Long> = emptySet()) : DebugReportTimelineFilter {
        override fun shouldFilter(occurrence: DebugReportEventOccurrence): Boolean =
            occurrence is DebugReportEventOccurrence.Event && (filterAll || filteredIds.contains(occurrence.eventId))
    }

    /**
     * Filter on the verifications of the events holding a gesture on the screen.
     * @param showHoldChecks true to show the checks keeping the gesture held.
     * @param showReleases true to show the releases of the held gesture.
     */
    data class Hold(val showHoldChecks: Boolean = true, val showReleases: Boolean = true) : DebugReportTimelineFilter {
        override fun shouldFilter(occurrence: DebugReportEventOccurrence): Boolean =
            occurrence is DebugReportEventOccurrence.HeldEventCheck &&
                    (occurrence.isHeld && !showHoldChecks || !occurrence.isHeld && !showReleases)
    }
}

/** Convenience method to filter an event occurrence on the timeline against a list of filters. */
internal fun List<DebugReportTimelineFilter>.shouldFilter(occurrence: DebugReportEventOccurrence): Boolean {
    forEach { filter -> if (filter.shouldFilter(occurrence)) return true }
    return false
}