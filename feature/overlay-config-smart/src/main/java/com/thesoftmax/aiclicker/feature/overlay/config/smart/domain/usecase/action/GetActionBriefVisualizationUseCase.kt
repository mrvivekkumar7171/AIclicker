package com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.usecase.action

import androidx.core.graphics.toPointF
import com.thesoftmax.aiclicker.core.domain.model.action.Action
import com.thesoftmax.aiclicker.core.domain.model.action.Click
import com.thesoftmax.aiclicker.core.domain.model.action.Gesture
import com.thesoftmax.aiclicker.core.domain.model.action.Pause
import com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.EditionRepository
import com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.formatters.action.getIconRes
import com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.model.action.ActionBriefVisualization
import com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.usecase.condition.GetScreenConditionUiItemUseCase
import javax.inject.Inject

/** Get what an action of the edited event does on the screen. The event edition must be started. */
class GetActionBriefVisualizationUseCase @Inject constructor(
    private val editionRepository: EditionRepository,
    private val getScreenConditionUiItem: GetScreenConditionUiItemUseCase,
    private val getGestureDescription: GetGestureDescriptionUseCase,
) {

    suspend operator fun invoke(action: Action): ActionBriefVisualization =
        when (action) {
            is Click -> action.toClickVisualization()
            is Gesture -> action.toGestureVisualization()
            is Pause -> ActionBriefVisualization.Pause(durationMs = action.pauseDuration ?: 1)
            else -> ActionBriefVisualization.Icon(action.getIconRes())
        }

    private fun Click.toClickVisualization(): ActionBriefVisualization.Click {
        val clickedConditionId = getClickOnConditionId()
        val clickedCondition = clickedConditionId?.let { conditionId ->
            editionRepository.editionState.getEditedEventScreenConditions()?.find { it.id == conditionId }
        }

        return ActionBriefVisualization.Click(
            position = getLiteralPosition()?.toPointF(),
            pressDurationMs = pressDuration ?: 1,
            condition = clickedCondition?.let { condition -> getScreenConditionUiItem(condition).visualization },
        )
    }

    private suspend fun Gesture.toGestureVisualization(): ActionBriefVisualization.Gesture =
        ActionBriefVisualization.Gesture(getGestureDescription(this))
}