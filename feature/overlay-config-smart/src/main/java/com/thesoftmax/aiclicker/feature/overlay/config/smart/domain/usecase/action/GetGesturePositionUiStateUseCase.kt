package com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.usecase.action

import com.thesoftmax.aiclicker.core.domain.model.action.position.ConditionTarget
import com.thesoftmax.aiclicker.core.domain.model.action.position.CoordinatesValue
import com.thesoftmax.aiclicker.core.domain.model.action.position.Position
import com.thesoftmax.aiclicker.core.domain.model.action.position.canBeTargeted
import com.thesoftmax.aiclicker.core.domain.model.condition.ScreenCondition
import com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.usecase.condition.GetScreenConditionUiItemUseCase
import com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.model.position.GesturePositionUiState

import javax.inject.Inject

/** Creates the [GesturePositionUiState] displaying the position of a click or of a gesture motion. */
class GetGesturePositionUiStateUseCase @Inject constructor(
    private val getScreenConditionUiItem: GetScreenConditionUiItemUseCase,
) {

    /**
     * @param position the position to display. A missing one is displayed as an empty pair of coordinates.
     * @param eventConditions the screen conditions of the parent event.
     */
    operator fun invoke(
        position: Position?,
        eventConditions: List<ScreenCondition>,
    ): GesturePositionUiState =
        when (position) {
            null -> GesturePositionUiState.Coordinates(x = "", y = "")

            is Position.Coordinates -> GesturePositionUiState.Coordinates(
                x = position.x.toDisplayString(),
                y = position.y.toDisplayString(),
            )

            is Position.Condition -> when (val target = position.target) {
                ConditionTarget.FirstDetected -> GesturePositionUiState.OnCondition(
                    condition = null,
                    isFirstDetected = true,
                    inError = eventConditions.none { it.canBeTargeted() },
                )

                is ConditionTarget.Specific -> {
                    val condition = eventConditions
                        .find { it.id == target.conditionId }
                        ?.takeIf { it.canBeTargeted() }

                    GesturePositionUiState.OnCondition(
                        condition = condition?.let { getScreenConditionUiItem(it) },
                        isFirstDetected = false,
                        inError = condition == null,
                    )
                }
            }
        }
}

/** @return the value as displayed in a coordinate field: the number, or the counter reference as `{name}`. */
internal fun CoordinatesValue.toDisplayString(): String =
    when (this) {
        is CoordinatesValue.Literal -> value.toString()
        is CoordinatesValue.Counter -> "{$counterName}"
    }
