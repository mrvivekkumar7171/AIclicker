package com.thesoftmax.aiclicker.core.common.tutorial.internal.engine.subject

import android.util.Log
import com.thesoftmax.aiclicker.core.common.tutorial.domain.TutorialSubjectController
import com.thesoftmax.aiclicker.core.common.tutorial.domain.model.tutorial.subject.TutorialSubject
import com.thesoftmax.aiclicker.core.common.tutorial.domain.model.state.TutorialSubjectState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import javax.inject.Inject
import kotlin.math.abs


internal class TimingGameEngine @Inject constructor(
    private val game: TutorialSubject.TimingGame,
) : TutorialSubjectController.TimingGame {

    private val _state: MutableStateFlow<TutorialSubjectState.TimingGame> = MutableStateFlow(defaultState())
    override val state: StateFlow<TutorialSubjectState.TimingGame> = _state

    private var lastClickTimestamp: Long? = null

    override fun start() {
        if (game.clickCount <= 0 || game.targetTotalDiffMs <= 0) {
            Log.e(TAG, "Can't start timing game, declaration values are invalid $game")
            return
        }

        lastClickTimestamp = System.currentTimeMillis()
        _state.update { old ->
            old.copy(
                isStarted = true,
                isWon = null,
                cumulativeTimeDiffMs = 0,
                lastTimeDiffMs = 0,
                clickCount = 1,
            )
        }
    }

    override fun onGameTimingButtonHit() {
        val previousGameState = _state.value
        if (!previousGameState.isStarted || previousGameState.isWon != null) return

        val previousTimestampMs = lastClickTimestamp ?: return
        val newTimestampMs = System.currentTimeMillis()
        lastClickTimestamp = newTimestampMs

        val diffMs = game.frequencyMs - (newTimestampMs - previousTimestampMs)
        val newCumulativeDiffMs = previousGameState.cumulativeTimeDiffMs + diffMs
        val newClickCount = previousGameState.clickCount + 1
        val isWon: Boolean? =
            if (newClickCount >= game.clickCount) {
                abs(newCumulativeDiffMs) <= game.targetTotalDiffMs
            } else null

        _state.update { old ->
            old.copy(
                cumulativeTimeDiffMs = newCumulativeDiffMs,
                lastTimeDiffMs = diffMs,
                clickCount = newClickCount,
                isWon = isWon,
            )
        }
    }

    override fun stop() {
        lastClickTimestamp = null
        _state.update { defaultState() }
    }

    private fun defaultState(): TutorialSubjectState.TimingGame =
        TutorialSubjectState.TimingGame(
            subject = game,
            isStarted = false,
            isWon = null,
            clickCount = 0,
            cumulativeTimeDiffMs = 0,
            lastTimeDiffMs = 0,
        )
}

private const val TAG = "TimingGameEngine"