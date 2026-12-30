package com.thesoftmax.aiclicker.feature.overlay.config.dumb.ui.actions.selection

import android.content.Context

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes

import com.thesoftmax.aiclicker.core.dumb.domain.model.DumbAction
import com.thesoftmax.aiclicker.feature.overlay.config.dumb.R
import com.thesoftmax.aiclicker.feature.overlay.config.dumb.domain.EditedDumbActionsBuilder

/** The types of dumb action the user can create, in their display order. */
enum class DumbActionType(
    @field:StringRes val title: Int,
    @field:StringRes val description: Int,
    @field:DrawableRes val icon: Int,
) {
    CLICK(
        title = R.string.item_title_dumb_click,
        description = R.string.item_desc_dumb_click,
        icon = R.drawable.ic_action_click,
    ),
    GESTURE(
        title = R.string.item_title_dumb_gesture,
        description = R.string.item_desc_dumb_gesture,
        icon = R.drawable.ic_action_gesture,
    ),
    PAUSE(
        title = R.string.item_title_dumb_pause,
        description = R.string.item_desc_dumb_pause,
        icon = R.drawable.ic_action_pause,
    ),
}

/** Creates a new dumb action of [type] with the default values. It is not added to the edited scenario. */
internal fun EditedDumbActionsBuilder.createNewDumbAction(context: Context, type: DumbActionType): DumbAction =
    when (type) {
        DumbActionType.CLICK -> createNewDumbClick(context)
        DumbActionType.GESTURE -> createNewDumbGesture(context)
        DumbActionType.PAUSE -> createNewDumbPause(context)
    }
