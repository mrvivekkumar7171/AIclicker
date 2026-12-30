package com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.usecase.action

import android.content.Context

import com.thesoftmax.aiclicker.core.domain.model.action.position.Position
import com.thesoftmax.aiclicker.feature.overlay.config.smart.R

import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject

/** Creates the description of the offset of a click or of a gesture motion. */
class GetOffsetDescriptionUseCase @Inject constructor(
    @param:ApplicationContext private val context: Context,
) {

    /** @return the coordinates of [offset], or a description of no offset at all if it has no coordinates. */
    operator fun invoke(offset: Position?): String {
        val coordinates = offset as? Position.Coordinates
            ?: return context.getString(R.string.field_click_offset_desc_none)

        return context.getString(
            R.string.field_click_offset_desc,
            coordinates.x.toDisplayString(),
            coordinates.y.toDisplayString(),
        )
    }
}
