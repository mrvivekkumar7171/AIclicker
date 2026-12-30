package com.thesoftmax.aiclicker.feature.tutorial.data.subjects.quickcountgame.text

import android.graphics.PointF
import com.thesoftmax.aiclicker.core.common.tutorial.domain.model.tutorial.subject.quickclickgame.QuickClickGameRules
import com.thesoftmax.aiclicker.core.common.tutorial.domain.model.tutorial.subject.quickclickgame.QuickClickGameTargetState
import com.thesoftmax.aiclicker.core.common.tutorial.domain.model.tutorial.subject.quickclickgame.QuickClickGameTargetType

internal class FourStillChangingTextRules : QuickClickGameRules {

    private var score: Int = 0

    private val topLeftPosition: PointF = PointF(0.25f, 0.25f)
    private val topRightPosition: PointF = PointF(0.75f, 0.25f)
    private val bottomLeftPosition: PointF = PointF(0.25f, 0.75f)
    private val bottomRightPosition: PointF = PointF(0.75f, 0.75f)


    override fun getScore(): Int = score

    override fun onStart(): Map<QuickClickGameTargetType, QuickClickGameTargetState> {
        score = 0

        return mapOf(
            QuickClickGameTargetType.TEXT_HELLO to QuickClickGameTargetState.StaticContent(topLeftPosition),
            QuickClickGameTargetType.TEXT_GOODBYE to QuickClickGameTargetState.StaticContent(topRightPosition),
            QuickClickGameTargetType.TEXT_NIGHT to QuickClickGameTargetState.StaticContent(bottomLeftPosition),
            QuickClickGameTargetType.TEXT_DAY to QuickClickGameTargetState.StaticContent(bottomRightPosition),
        )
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
        val positions = listOf(topLeftPosition, topRightPosition, bottomLeftPosition, bottomRightPosition).shuffled()
        return mapOf(
            QuickClickGameTargetType.TEXT_HELLO to QuickClickGameTargetState.StaticContent(positions[0]),
            QuickClickGameTargetType.TEXT_GOODBYE to QuickClickGameTargetState.StaticContent(positions[1]),
            QuickClickGameTargetType.TEXT_NIGHT to QuickClickGameTargetState.StaticContent(positions[2]),
            QuickClickGameTargetType.TEXT_DAY to QuickClickGameTargetState.StaticContent(positions[3]),
        )
    }

}