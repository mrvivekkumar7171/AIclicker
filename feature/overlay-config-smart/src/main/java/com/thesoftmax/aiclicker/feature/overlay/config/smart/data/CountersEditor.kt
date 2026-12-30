package com.thesoftmax.aiclicker.feature.overlay.config.smart.data

import com.thesoftmax.aiclicker.core.domain.model.counter.Counter
import com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.model.EditedListState

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.update

internal class CountersEditor {

    private val referenceList: MutableStateFlow<List<Counter>?> = MutableStateFlow(null)

    private val _editedList: MutableStateFlow<List<Counter>?> = MutableStateFlow(null)
    val editedList: StateFlow<List<Counter>?> = _editedList

    val listState: Flow<EditedListState<Counter>> = combine(referenceList, _editedList) { ref, edit ->
        val hasChanged =
            if (ref == null || edit == null) false
            else ref != edit

        var canBeSaved = true
        val itemValidity: MutableList<Boolean> = ArrayList(edit?.size ?: 0)
        when {
            edit == null -> canBeSaved = false
            edit.isEmpty() -> canBeSaved = true
            else -> {
                edit.forEach { item ->
                    if (!item.isComplete()) {
                        canBeSaved = false
                        itemValidity.add(false)
                    } else {
                        itemValidity.add(true)
                    }
                }
            }
        }

        EditedListState(edit, itemValidity, hasChanged, canBeSaved)
    }


    fun startEdition(referenceItems: List<Counter>) {
        referenceList.value = referenceItems.toList()
        _editedList.value = referenceItems.toList()
    }

    fun getCounter(name: String): Counter? =
        _editedList.value?.find { counter -> counter.counterName == name }

    fun isCounterDefined(counterName: String): Boolean =
        _editedList.value?.let { it.find { counter -> counter.counterName == counterName } != null } ?: false

    fun addCounter(item: Counter) {
        val currentCounters = _editedList.value ?: emptyList()
        if (isCounterDefined(item.counterName)) return

        _editedList.value = buildList {
            addAll(currentCounters)
            add(item)
        }
    }

    fun updateCounter(item: Counter) {
        _editedList.update { currentCounters ->
            val toBeUpdatedIndex = currentCounters?.indexOfFirst { counter ->
                counter.counterName == item.counterName
            } ?: return
            if (toBeUpdatedIndex !in currentCounters.indices) return

            currentCounters.toMutableList().apply {
                set(toBeUpdatedIndex, item)
            }.toList()
        }
    }

    fun deleteEditedCounter(item: Counter) {
        val currentCounters = _editedList.value ?: emptyList()
        _editedList.value = currentCounters.toMutableList().apply { remove(item) }
    }

    fun stopEdition() {
        referenceList.value = null
        _editedList.value = null
    }
}