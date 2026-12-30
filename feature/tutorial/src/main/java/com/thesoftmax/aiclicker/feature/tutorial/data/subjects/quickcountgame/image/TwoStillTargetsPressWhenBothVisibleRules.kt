package com.thesoftmax.aiclicker.feature.tutorial.data.subjects.quickcountgame.image

import android.graphics.PointF
import com.thesoftmax.aiclicker.core.common.tutorial.domain.model.tutorial.subject.quickclickgame.QuickClickGameRules
import com.thesoftmax.aiclicker.core.common.tutorial.domain.model.tutorial.subject.quickclickgame.QuickClickGameTargetState
import com.thesoftmax.aiclicker.core.common.tutorial.domain.model.tutorial.subject.quickclickgame.QuickClickGameTargetType

internal class TwoStillTargetsPressWhenBothVisibleRules : QuickClickGameRules {

    private var redTargetPosition: PointF? = null
    private var score: Int = 0


    override fun getScore(): Int =
        score

    override fun onStart(): Map<QuickClickGameTargetType, QuickClickGameTargetState> {
        score = 0
        redTargetPosition = PointF(0.75f, 0.5f)

        return toggleRedVisibility(
            mapOf(QuickClickGameTargetType.IMAGE_BLUE to QuickClickGameTargetState.StaticContent(PointF(0.25f, 0.5f)))
        )
    }

    override fun onTargetHit(
        current: Map<QuickClickGameTargetType, QuickClickGameTargetState>,
        type: QuickClickGameTargetType
    ): Map<QuickClickGameTargetType, QuickClickGameTargetState> {
        val blueIsVisible = current.containsKey(QuickClickGameTargetType.IMAGE_BLUE)
        val redIsVisible = current.containsKey(QuickClickGameTargetType.IMAGE_RED)

        if (type == QuickClickGameTargetType.IMAGE_BLUE && blueIsVisible && redIsVisible) score++
        else score--

        return current
    }

    override fun onTimerTick(
        current: Map<QuickClickGameTargetType, QuickClickGameTargetState>,
        timeLeft: Long
    ): Map<QuickClickGameTargetType, QuickClickGameTargetState> =
        toggleRedVisibility(current)

    private fun toggleRedVisibility(
        targets: Map<QuickClickGameTargetType, QuickClickGameTargetState>,
    ): Map<QuickClickGameTargetType, QuickClickGameTargetState> {

        val redPosition = redTargetPosition ?: return targets

        val newTargets = targets.toMutableMap().apply {
            if (containsKey(QuickClickGameTargetType.IMAGE_RED)) remove(QuickClickGameTargetType.IMAGE_RED)
            else put(QuickClickGameTargetType.IMAGE_RED, QuickClickGameTargetState.StaticContent(redPosition))
        }

        return newTargets
    }
}