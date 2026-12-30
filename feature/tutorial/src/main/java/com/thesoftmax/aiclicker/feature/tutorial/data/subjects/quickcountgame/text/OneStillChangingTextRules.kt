package com.thesoftmax.aiclicker.feature.tutorial.data.subjects.quickcountgame.text

import android.graphics.PointF
import com.thesoftmax.aiclicker.core.common.tutorial.domain.model.tutorial.subject.quickclickgame.QuickClickGameRules
import com.thesoftmax.aiclicker.core.common.tutorial.domain.model.tutorial.subject.quickclickgame.QuickClickGameTargetState
import com.thesoftmax.aiclicker.core.common.tutorial.domain.model.tutorial.subject.quickclickgame.QuickClickGameTargetType

internal class OneStillChangingTextRules : QuickClickGameRules {

    private var score: Int = 0
    private val targetPosition: PointF = PointF(0.5f, 0.5f)

    override fun getScore(): Int = score

    override fun onStart(): Map<QuickClickGameTargetType, QuickClickGameTargetState> {
        score = 0

        return mapOf(QuickClickGameTargetType.TEXT_HELLO to QuickClickGameTargetState.StaticContent(targetPosition))
    }

    override fun onTargetHit(
        current: Map<QuickClickGameTargetType, QuickClickGameTargetState>,
        type: QuickClickGameTargetType
    ): Map<QuickClickGameTargetType, QuickClickGameTargetState> {
        if (type == QuickClickGameTargetType.TEXT_HELLO) score++
        else score--

        return current
    }

    override fun onTimerTick(
        current: Map<QuickClickGameTargetType, QuickClickGameTargetState>,
        timeLeft: Long
    ): Map<QuickClickGameTargetType, QuickClickGameTargetState> {
        val newType =
            if (timeLeft % 2 == 1L) QuickClickGameTargetType.TEXT_HELLO
            else QuickClickGameTargetType.TEXT_GOODBYE

        return mapOf(newType to QuickClickGameTargetState.StaticContent(targetPosition))
    }

}