package com.thesoftmax.aiclicker.core.dumb.domain.model

import com.thesoftmax.aiclicker.core.base.ScenarioStats
import com.thesoftmax.aiclicker.core.base.interfaces.Identifiable
import com.thesoftmax.aiclicker.core.base.identifier.Identifier

data class DumbScenario(
    override val id: Identifier,
    val name: String,
    val dumbActions: List<DumbAction> = emptyList(),
    override val repeatCount: Int,
    override val isRepeatInfinite: Boolean,
    val maxDurationMin: Int,
    val isDurationInfinite: Boolean,
    val randomize: Boolean,
    val stats: ScenarioStats? = null,
) : Identifiable, Repeatable {

    fun isValid(): Boolean =
        name.isNotEmpty() && dumbActions.isNotEmpty() && dumbActions.all { action -> action.isValid() }
}

const val DUMB_SCENARIO_MIN_DURATION_MINUTES = 1
const val DUMB_SCENARIO_MAX_DURATION_MINUTES = 1440
