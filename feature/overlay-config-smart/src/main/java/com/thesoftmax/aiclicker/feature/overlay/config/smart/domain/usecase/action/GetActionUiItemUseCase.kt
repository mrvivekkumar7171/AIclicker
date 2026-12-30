package com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.usecase.action

import android.content.Context

import com.thesoftmax.aiclicker.core.common.intents.application.AndroidApplicationsRepository
import com.thesoftmax.aiclicker.core.domain.model.action.Action
import com.thesoftmax.aiclicker.core.domain.model.event.Event
import com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.model.action.ActionUiItem
import com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.formatters.action.getActionDescription
import com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.formatters.action.getIconRes

import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject

class GetActionUiItemUseCase @Inject constructor(
    @param:ApplicationContext private val context: Context,
    private val applicationsRepository: AndroidApplicationsRepository,
) {

    /**
     * @param parent the event of the action, to describe the conditions it refers to.
     * @param isInError true if the action must be displayed in error. Defaults to its completeness.
     */
    operator fun invoke(action: Action, parent: Event?, isInError: Boolean = !action.isComplete()): ActionUiItem =
        ActionUiItem(
            id = action.id,
            icon = action.getIconRes(),
            name = action.name.orEmpty(),
            description = action.getActionDescription(context, applicationsRepository, parent, isInError),
            isInError = isInError,
        )
}
