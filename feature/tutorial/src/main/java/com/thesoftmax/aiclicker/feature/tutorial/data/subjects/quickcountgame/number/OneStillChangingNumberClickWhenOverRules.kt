package com.thesoftmax.aiclicker.feature.tutorial.data.subjects.quickcountgame.number

import android.graphics.PointF
import com.thesoftmax.aiclicker.core.common.tutorial.domain.model.tutorial.subject.quickclickgame.QuickClickGameRules
import com.thesoftmax.aiclicker.core.common.tutorial.domain.model.tutorial.subject.quickclickgame.QuickClickGameTargetState
import com.thesoftmax.aiclicker.core.common.tutorial.domain.model.tutorial.subject.quickclickgame.QuickClickGameTargetType
import kotlin.random.Random

internal class OneStillChangingNumberClickWhenOverRules(
    private val validWhenClickIsOver: Int,
    private val maxValue: Int,
) : QuickClickGameRules {

    private val random = Random(System.currentTimeMillis())

    private var score: Int = 0
    private val targetPosition: PointF = PointF(0.5f, 0.5f)

    override fun getScore(): Int = score

    override fun onStart(): Map<QuickClickGameTargetType, QuickClickGameTargetState> {
        score = 0

        return mapOf(QuickClickGameTargetType.NUMBER to QuickClickGameTargetState.ChangingContent(
            position = targetPosition,
            content = getNextRandomNumberTargetType(false),
        ))
    }

    override fun onTargetHit(
        current: Map<QuickClickGameTargetType, QuickClickGameTargetState>,
        type: QuickClickGameTargetType,
    ): Map<QuickClickGameTargetType, QuickClickGameTargetState> {
        if (type == QuickClickGameTargetType.NUMBER) {
            val state = current[type]
            if (state is QuickClickGameTargetState.ChangingContent && state.content >= validWhenClickIsOver) {
                score++
                return current
            }
        }

        score--
        return current
    }

    override fun onTimerTick(
        current: Map<QuickClickGameTargetType, QuickClickGameTargetState>,
        timeLeft: Long
    ): Map<QuickClickGameTargetType, QuickClickGameTargetState> =
        mapOf(QuickClickGameTargetType.NUMBER to QuickClickGameTargetState.ChangingContent(
            position = targetPosition,
            content =  getNextRandomNumberTargetType(valid = timeLeft % 2 == 1L)
        ))

    private fun getNextRandomNumberTargetType(valid: Boolean): Int =
        if (valid) random.nextInt(validWhenClickIsOver + 1 , maxValue)
        else random.nextInt(0, validWhenClickIsOver + 1)
}