package com.thesoftmax.aiclicker.feature.overlay.debugging.ui

import com.thesoftmax.aiclicker.core.common.overlays.navigation.OverlayBackStack
import com.thesoftmax.aiclicker.core.common.overlays.navigation.OverlayEntries
import com.thesoftmax.aiclicker.core.common.overlays.navigation.OverlayEntriesBuilder
import com.thesoftmax.aiclicker.core.common.overlays.navigation.entry
import com.thesoftmax.aiclicker.feature.overlay.debugging.ui.dialog.live.conditiontry.TryImageConditionDestination
import com.thesoftmax.aiclicker.feature.overlay.debugging.ui.dialog.live.conditiontry.TryImageConditionScreen
import com.thesoftmax.aiclicker.feature.overlay.debugging.ui.dialog.live.eventtry.TryEventDestination
import com.thesoftmax.aiclicker.feature.overlay.debugging.ui.dialog.live.eventtry.TryEventScreen
import com.thesoftmax.aiclicker.feature.overlay.debugging.ui.dialog.report.DebugReportDestination
import com.thesoftmax.aiclicker.feature.overlay.debugging.ui.dialog.report.DebugReportScreen
import com.thesoftmax.aiclicker.feature.overlay.debugging.ui.dialog.report.details.DebugReportEventOccurrenceDetailsDestination
import com.thesoftmax.aiclicker.feature.overlay.debugging.ui.dialog.report.details.DebugReportEventOccurrenceDetailsScreen
import com.thesoftmax.aiclicker.feature.overlay.debugging.ui.dialog.report.timeline.filter.DebugReportTimelineFiltersDestination
import com.thesoftmax.aiclicker.feature.overlay.debugging.ui.dialog.report.timeline.filter.DebugReportTimelineFiltersScreen
import com.thesoftmax.aiclicker.feature.overlay.debugging.ui.dialog.report.timeline.filter.events.FilteredEventsSelectorDestination
import com.thesoftmax.aiclicker.feature.overlay.debugging.ui.dialog.report.timeline.filter.events.FilteredEventsSelectorScreen

import javax.inject.Inject

/** The UI of the overlay destinations of the smart scenario debugging. */
internal class SmartDebuggingOverlayEntries @Inject constructor(
    private val backStack: OverlayBackStack,
) : OverlayEntries {

    override fun OverlayEntriesBuilder.register() {
        entry<TryEventDestination> { destination ->
            TryEventScreen(backStack = backStack, destination = destination)
        }
        entry<TryImageConditionDestination> { destination ->
            TryImageConditionScreen(backStack = backStack, destination = destination)
        }
        entry<DebugReportDestination> {
            DebugReportScreen(backStack = backStack)
        }
        entry<DebugReportTimelineFiltersDestination> { destination ->
            DebugReportTimelineFiltersScreen(backStack = backStack, destination = destination)
        }
        entry<FilteredEventsSelectorDestination> { destination ->
            FilteredEventsSelectorScreen(backStack = backStack, destination = destination)
        }
        entry<DebugReportEventOccurrenceDetailsDestination> { destination ->
            DebugReportEventOccurrenceDetailsScreen(backStack = backStack, destination = destination)
        }
    }
}
