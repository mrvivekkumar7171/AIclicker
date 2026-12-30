package com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.condition.item

import android.graphics.Rect

import com.thesoftmax.aiclicker.core.base.identifier.Identifier
import com.thesoftmax.aiclicker.core.domain.model.EXACT
import com.thesoftmax.aiclicker.core.domain.model.condition.ScreenCondition
import com.thesoftmax.aiclicker.feature.overlay.config.smart.R
import com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.model.condition.ScreenConditionUiItem
import com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.model.condition.ScreenConditionVisualization

/** A [ScreenConditionUiItem] for the Compose previews. */
internal fun previewScreenConditionItem(
    name: String,
    visualization: ScreenConditionVisualization,
    isInError: Boolean,
    detectionTypeIcon: Int? = null,
): ScreenConditionUiItem =
    ScreenConditionUiItem(
        id = Identifier(id = name.hashCode().toLong()),
        name = name,
        shouldBeDetectedIcon = R.drawable.ds_ic_confirm,
        detectionTypeIcon = detectionTypeIcon,
        thresholdText = "4%",
        visualization = visualization,
        isInError = isInError,
    )

/** An image condition for the Compose previews. Its bitmap can't be loaded. */
internal fun previewImageCondition(): ScreenCondition.Image =
    ScreenCondition.Image(
        id = Identifier(id = 1L),
        eventId = Identifier(id = 1L),
        name = "Reward button",
        threshold = 4,
        shouldBeDetected = true,
        priority = 0,
        path = "",
        area = Rect(0, 0, 10, 10),
        detectionType = EXACT,
    )
