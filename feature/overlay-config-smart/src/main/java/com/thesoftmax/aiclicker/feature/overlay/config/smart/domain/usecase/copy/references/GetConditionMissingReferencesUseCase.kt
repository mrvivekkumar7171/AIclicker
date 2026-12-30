package com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.usecase.copy.references

import com.thesoftmax.aiclicker.core.domain.model.condition.Condition
import com.thesoftmax.aiclicker.core.domain.model.condition.ScreenCondition
import com.thesoftmax.aiclicker.core.domain.model.condition.TriggerCondition
import com.thesoftmax.aiclicker.core.domain.model.counter.CounterOperationValue
import com.thesoftmax.aiclicker.core.domain.model.event.Event
import com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.EditionRepository
import com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.model.copy.ItemWithMissingReferences
import com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.model.copy.MissingCopyReference

import javax.inject.Inject


/** For a given Condition, get all possible missing references to another item in the current scenario. */
class GetConditionMissingReferencesUseCase @Inject constructor(
    private val editionRepository: EditionRepository,
) {

    operator fun invoke(
        condition: Condition,
        eventsToCopy: List<Event> = emptyList(),
    ): ItemWithMissingReferences.ConditionItem {
        val missingReferences = when (condition) {
            is ScreenCondition.Number -> condition.getMissingReferences()
            is TriggerCondition.OnCounterCountReached -> condition.getMissingReferences()

            // Nothing is referenced in those conditions
            is ScreenCondition.Color,
            is ScreenCondition.Image,
            is ScreenCondition.Text,
            is TriggerCondition.OnBroadcastReceived,
            is TriggerCondition.OnTimerReached -> emptyList()
        }

        return ItemWithMissingReferences.ConditionItem(
            item = condition,
            missingReferences = missingReferences,
        )
    }

    private fun ScreenCondition.Number.getMissingReferences(): List<MissingCopyReference> =
        buildList {
            if (counterValue is CounterOperationValue.Counter) {
                val counterName = (counterValue as CounterOperationValue.Counter).counterName
                if (editionRepository.editionState.getCounter(counterName) == null) {
                    add(MissingCopyReference.CounterReference(counterName))
                }
            }
        }

    private fun TriggerCondition.OnCounterCountReached.getMissingReferences(): List<MissingCopyReference> =
        buildList {
            if (editionRepository.editionState.getCounter(counterName) == null) {
                add(MissingCopyReference.CounterReference(counterName))
            }

            if (counterValue is CounterOperationValue.Counter) {
                val valueCounterName = (counterValue as CounterOperationValue.Counter).counterName
                if (editionRepository.editionState.getCounter(valueCounterName) == null) {
                    add(MissingCopyReference.CounterReference(valueCounterName))
                }
            }
        }
}
