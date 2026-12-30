package com.thesoftmax.aiclicker.feature.tutorial.data.subjects.quickcountgame.image

import android.graphics.PointF

import com.thesoftmax.aiclicker.core.base.extensions.nextFloat
import com.thesoftmax.aiclicker.core.common.tutorial.domain.model.tutorial.subject.quickclickgame.QuickClickGameRules
import com.thesoftmax.aiclicker.core.common.tutorial.domain.model.tutorial.subject.quickclickgame.QuickClickGameTargetState
import com.thesoftmax.aiclicker.core.common.tutorial.domain.model.tutorial.subject.quickclickgame.QuickClickGameTargetType

import kotlin.random.Random

internal class OneMovingTargetRules : QuickClickGameRules {

    private val random: Random = Random(System.currentTimeMillis())

    private var score: Int = 0

    override fun getScore(): Int = score

    override fun onStart(): Map<QuickClickGameTargetType, QuickClickGameTargetState> {
        score = 0
        return updateTargetPosition()
    }

    override fun onTargetHit(
        current: Map<QuickClickGameTargetType, QuickClickGameTargetState>,
        type: QuickClickGameTargetType,
    ): Map<QuickClickGameTargetType, QuickClickGameTargetState> {

        if (type != QuickClickGameTargetType.IMAGE_BLUE) return current

        score++
        return updateTargetPosition()
    }

    override fun onTimerTick(
        current: Map<QuickClickGameTargetType, QuickClickGameTargetState>,
        timeLeft: Long,
    ): Map<QuickClickGameTargetType, QuickClickGameTargetState> = current

    private fun updateTargetPosition() : Map<QuickClickGameTargetType, QuickClickGameTargetState> =
        mapOf(
            QuickClickGameTargetType.IMAGE_BLUE to QuickClickGameTargetState.StaticContent(
                position = PointF(
                    random.nextFloat(TARGET_MARGIN, 1f - TARGET_MARGIN),
                    random.nextFloat(TARGET_MARGIN, 1f - TARGET_MARGIN),
                )
            ),
        )
}

private const val TARGET_MARGIN = 0.05f