package com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.usecase.copy.unreachable

import com.thesoftmax.aiclicker.core.domain.model.condition.Condition
import com.thesoftmax.aiclicker.core.domain.model.condition.ScreenCondition
import com.thesoftmax.aiclicker.core.domain.model.condition.TriggerCondition
import com.thesoftmax.aiclicker.core.domain.model.counter.CounterOperationValue
import com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.EditionRepository

import javax.inject.Inject

class IsConditionRelatedToUnreachableItemUseCase @Inject constructor(
    private val editionRepository: EditionRepository,
) {

    operator fun invoke(condition: Condition): Boolean =
        when (condition) {
            is ScreenCondition.Number -> condition.isRelatedToUnreachableItem()
            is TriggerCondition.OnCounterCountReached -> condition.isRelatedToUnreachableItem()

            // Nothing is referenced in those actions
            is ScreenCondition.Color,
            is ScreenCondition.Image,
            is ScreenCondition.Text,
            is TriggerCondition.OnBroadcastReceived,
            is TriggerCondition.OnTimerReached -> false
        }

    private fun ScreenCondition.Number.isRelatedToUnreachableItem(): Boolean =
        when (val ctnValue = counterValue) {
            is CounterOperationValue.Counter -> editionRepository.editionState.getCounter(ctnValue.counterName) == null
            is CounterOperationValue.Number -> false
            is CounterOperationValue.Condition -> false
        }

    private fun TriggerCondition.OnCounterCountReached.isRelatedToUnreachableItem(): Boolean {
        if (editionRepository.editionState.getCounter(counterName) == null) return true

        return when (val ctnValue = counterValue) {
            is CounterOperationValue.Counter -> editionRepository.editionState.getCounter(ctnValue.counterName) == null
            is CounterOperationValue.Number -> false
            is CounterOperationValue.Condition -> false
        }
    }
}