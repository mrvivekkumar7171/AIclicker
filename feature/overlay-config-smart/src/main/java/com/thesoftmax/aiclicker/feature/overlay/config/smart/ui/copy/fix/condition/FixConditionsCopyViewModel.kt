package com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.copy.fix.condition

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope

import com.thesoftmax.aiclicker.core.base.identifier.Identifier
import com.thesoftmax.aiclicker.core.common.overlays.di.OverlayViewModel
import com.thesoftmax.aiclicker.core.common.overlays.navigation.OverlayDestination
import com.thesoftmax.aiclicker.core.domain.model.condition.Condition
import com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.usecase.copy.GetFixConditionCopyItemUseCase
import com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.model.copy.MissingCopyReference
import com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.usecase.copy.references.ReplaceMissingCounterReferenceUseCase

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update

import javax.inject.Inject

/**
 * View model for the [FixConditionsCopyScreen].
 * The conditions are copied into the currently edited event, so its edition state is used as reference.
 */
@OverlayViewModel
class FixConditionsCopyViewModel @Inject constructor(
    destination: OverlayDestination,
    private val getFixConditionCopyItem: GetFixConditionCopyItemUseCase,
    private val replaceMissingCounterReferenceUseCase: ReplaceMissingCounterReferenceUseCase,
) : ViewModel() {

    private val args = destination as FixConditionsCopyDestination

    private val conditionsToCopy: MutableStateFlow<List<Condition>> = MutableStateFlow(args.conditionsToCopy)

    val uiState: StateFlow<FixConditionsCopyUiState?> = conditionsToCopy
        .map { conditions -> conditions.toUiState() }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), null)


    fun updateCounter(
        conditionId: Identifier,
        missingRef: MissingCopyReference.CounterReference,
        replacement: String,
    ) {
        val condition = conditionsToCopy.value.find { condition -> condition.id == conditionId } ?: return
        val newCondition = replaceMissingCounterReferenceUseCase(condition, missingRef, replacement) ?: return

        conditionsToCopy.update { old ->
            old.map { condition -> if (condition.id == newCondition.id) newCondition else condition }
        }
    }

    fun getFixedConditionsToCopy(): List<Condition> =
        conditionsToCopy.value

    private fun List<Condition>.toUiState(): FixConditionsCopyUiState {
        val items = map { condition -> getFixConditionCopyItem(condition) }

        return FixConditionsCopyUiState(
            items = items,
            canBeCopied = items.all { item -> item.isValidForCopy },
        )
    }
}
