package com.thesoftmax.aiclicker.core.common.tutorial.domain.model.tutorial

import androidx.annotation.StringRes

/**
 * Display metadata for a tutorial shown in selection UIs.
 *
 * @property id unique identifier for the tutorial.
 * @property nameResId string resource for the tutorial's short title.
 * @property descResId string resource for the tutorial's longer description.
 */
data class TutorialInfo(
    val id: String,
    @field:StringRes val nameResId: Int,
    @field:StringRes val descResId: Int,
)