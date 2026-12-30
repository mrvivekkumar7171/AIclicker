package com.thesoftmax.aiclicker.core.common.tutorial.domain.model.tutorial.subject.quickclickgame

import android.graphics.PointF

sealed interface QuickClickGameTargetState {

    val position: PointF

    data class StaticContent(
        override val position: PointF,
    ) : QuickClickGameTargetState

    data class ChangingContent(
        override val position: PointF,
        val content: Int,
    ) : QuickClickGameTargetState
}