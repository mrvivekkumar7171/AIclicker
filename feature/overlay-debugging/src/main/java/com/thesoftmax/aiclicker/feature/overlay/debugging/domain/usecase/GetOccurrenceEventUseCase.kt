package com.thesoftmax.aiclicker.feature.overlay.debugging.domain.usecase

import com.thesoftmax.aiclicker.core.domain.SmartRepository
import com.thesoftmax.aiclicker.core.domain.model.event.Event
import com.thesoftmax.aiclicker.core.smart.debugging.domain.model.report.DebugReportEventOccurrence
import com.thesoftmax.aiclicker.feature.overlay.debugging.utils.findWithId

import javax.inject.Inject

/** The event of a debug report occurrence, read in the events of its scenario. */
class GetOccurrenceEventUseCase @Inject constructor(
    private val smartRepository: SmartRepository,
) {

    /** @return the event of the occurrence, or null if it doesn't exist anymore. */
    suspend operator fun invoke(scenarioId: Long, occurrence: DebugReportEventOccurrence): Event? =
        smartRepository.getEvents(scenarioId).findWithId(occurrence.eventId)
}
