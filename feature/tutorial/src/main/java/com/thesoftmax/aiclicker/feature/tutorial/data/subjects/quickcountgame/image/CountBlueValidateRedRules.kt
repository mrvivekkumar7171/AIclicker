package com.thesoftmax.aiclicker.feature.tutorial.data.subjects.quickcountgame.image

import android.graphics.PointF
import com.thesoftmax.aiclicker.core.common.tutorial.domain.model.tutorial.subject.quickclickgame.QuickClickGameRules
import com.thesoftmax.aiclicker.core.common.tutorial.domain.model.tutorial.subject.quickclickgame.QuickClickGameTargetState
import com.thesoftmax.aiclicker.core.common.tutorial.domain.model.tutorial.subject.quickclickgame.QuickClickGameTargetType


internal class CountBlueValidateRedRules : QuickClickGameRules {

    private val bluePosition = PointF(0.25f, 0.5f)
    private val redPosition = PointF(0.75f, 0.5f)

    private var bluePressCount: Int = 0
    private var score: Int = 0

    override fun getScore(): Int = score

    override fun onStart(): Map<QuickClickGameTargetType, QuickClickGameTargetState> {
        bluePressCount = 0
        score = 0
        return staticTargets()
    }

    override fun onTargetHit(
        current: Map<QuickClickGameTargetType, QuickClickGameTargetState>,
        type: QuickClickGameTargetType
    ): Map<QuickClickGameTargetType, QuickClickGameTargetState> {
        when (type) {
            QuickClickGameTargetType.IMAGE_BLUE ->
                bluePressCount++

            QuickClickGameTargetType.IMAGE_RED -> {
                score += (REQUIRED_BLUE_PRESSES - (REQUIRED_BLUE_PRESSES - bluePressCount))
                    .coerceAtLeast(-REQUIRED_BLUE_PRESSES)
                bluePressCount = 0
            }

            else -> Unit
        }

        return current
    }

    override fun onTimerTick(
        current: Map<QuickClickGameTargetType, QuickClickGameTargetState>,
        timeLeft: Long
    ): Map<QuickClickGameTargetType, QuickClickGameTargetState> = current

    private fun staticTargets(): Map<QuickClickGameTargetType, QuickClickGameTargetState> = mapOf(
        QuickClickGameTargetType.IMAGE_BLUE to QuickClickGameTargetState.StaticContent(bluePosition),
        QuickClickGameTargetType.IMAGE_RED to QuickClickGameTargetState.StaticContent(redPosition),
    )
}

private const val REQUIRED_BLUE_PRESSES = 10