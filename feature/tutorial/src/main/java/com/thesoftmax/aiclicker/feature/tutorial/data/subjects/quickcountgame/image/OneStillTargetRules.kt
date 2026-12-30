package com.thesoftmax.aiclicker.feature.tutorial.data.subjects.quickcountgame.image

import android.graphics.PointF
import com.thesoftmax.aiclicker.core.common.tutorial.domain.model.tutorial.subject.quickclickgame.QuickClickGameRules
import com.thesoftmax.aiclicker.core.common.tutorial.domain.model.tutorial.subject.quickclickgame.QuickClickGameTargetState
import com.thesoftmax.aiclicker.core.common.tutorial.domain.model.tutorial.subject.quickclickgame.QuickClickGameTargetType

internal class OneStillTargetRules : QuickClickGameRules {

    private var score: Int = 0

    override fun getScore(): Int = score

    override fun onStart(): Map<QuickClickGameTargetType, QuickClickGameTargetState> {
        score = 0
        return mapOf(
            QuickClickGameTargetType.IMAGE_BLUE to QuickClickGameTargetState.StaticContent(
                position = PointF(0.5f, 0.5f),
            )
        )
    }

    override fun onTargetHit(
        current: Map<QuickClickGameTargetType, QuickClickGameTargetState>,
        type: QuickClickGameTargetType
    ): Map<QuickClickGameTargetType, QuickClickGameTargetState> {
        if (type != QuickClickGameTargetType.IMAGE_BLUE) return current
        score++

        return current
    }

    override fun onTimerTick(
        current: Map<QuickClickGameTargetType, QuickClickGameTargetState>,
        timeLeft: Long
    ): Map<QuickClickGameTargetType, QuickClickGameTargetState> = current

}