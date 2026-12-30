package com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.counter.reference

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope

import com.thesoftmax.aiclicker.core.common.overlays.di.OverlayViewModel
import com.thesoftmax.aiclicker.core.common.overlays.navigation.OverlayDestination
import com.thesoftmax.aiclicker.core.domain.model.condition.ScreenCondition
import com.thesoftmax.aiclicker.core.domain.model.condition.TriggerCondition
import com.thesoftmax.aiclicker.feature.overlay.config.smart.R
import com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.usecase.counter.GetReferencedCountersUseCase
import com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.model.counter.CounterReference
import com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.model.counter.ReferencedCounter
import com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.usecase.action.GetActionUiItemUseCase
import com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.usecase.condition.GetScreenConditionUiItemUseCase
import com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.usecase.condition.GetTriggerConditionUiItemUseCase
import com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.formatters.getConditionIconRes

import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

/** ViewModel for the [CounterReferenceDialog]. */
@OverlayViewModel
class CounterReferenceViewModel @Inject constructor(
    destination: OverlayDestination,
    getReferencedCountersUseCase: GetReferencedCountersUseCase,
    private val getActionUiItem: GetActionUiItemUseCase,
    private val getScreenConditionUiItem: GetScreenConditionUiItemUseCase,
    private val getTriggerConditionUiItem: GetTriggerConditionUiItemUseCase,
) : ViewModel() {

    private val args = destination as CounterReferenceDestination

    /** Null while loading. */
    val uiState: StateFlow<CounterReferenceUiState?> = getReferencedCountersUseCase()
        .map { counters ->
            val counter = counters.find { it.counter.counterName == args.counterName }
            CounterReferenceUiState(
                references = counter?.getReferences(args.type).orEmpty()
                    .map { it.toUiItem(getActionUiItem, getScreenConditionUiItem, getTriggerConditionUiItem) },
            )
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), null)
}

private fun ReferencedCounter.getReferences(type: CounterReferencesType): Set<CounterReference> =
    when (type) {
        CounterReferencesType.READ -> readReferences
        CounterReferencesType.WRITE -> writeReferences
    }

private fun CounterReference.toUiItem(
    getActionUiItem: GetActionUiItemUseCase,
    getScreenConditionUiItem: GetScreenConditionUiItemUseCase,
    getTriggerConditionUiItem: GetTriggerConditionUiItemUseCase,
): CounterReferenceUiItem {
    val eventName = event.name
    val eventIcon = R.drawable.ic_condition

    return when (this) {
        is CounterReference.ActionElement -> {
            val item = getActionUiItem(action, event)
            CounterReferenceUiItem(
                elementIconRes = item.icon,
                elementName = item.name,
                eventIconRes = eventIcon,
                eventName = eventName,
                referenceDesc = item.description,
            )
        }

        is CounterReference.ConditionElement -> when (val cond = condition) {
            is ScreenCondition -> {
                val item = getScreenConditionUiItem(cond)
                CounterReferenceUiItem(
                    elementIconRes = cond.getConditionIconRes(),
                    elementName = item.name,
                    eventIconRes = eventIcon,
                    eventName = eventName,
                    referenceDesc = item.thresholdText,
                )
            }

            is TriggerCondition -> {
                val item = getTriggerConditionUiItem(cond)
                CounterReferenceUiItem(
                    elementIconRes = item.icon,
                    elementName = item.name,
                    eventIconRes = eventIcon,
                    eventName = eventName,
                    referenceDesc = item.description,
                )
            }
        }
    }
}
