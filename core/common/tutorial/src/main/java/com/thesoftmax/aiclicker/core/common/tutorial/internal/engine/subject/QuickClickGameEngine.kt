package com.thesoftmax.aiclicker.core.common.tutorial.internal.engine.subject

import android.util.Log

import com.thesoftmax.aiclicker.core.base.di.Dispatcher
import com.thesoftmax.aiclicker.core.base.di.HiltCoroutineDispatchers.IO
import com.thesoftmax.aiclicker.core.common.tutorial.domain.TutorialSubjectController
import com.thesoftmax.aiclicker.core.common.tutorial.domain.model.tutorial.subject.TutorialSubject
import com.thesoftmax.aiclicker.core.common.tutorial.domain.model.tutorial.subject.quickclickgame.QuickClickGameTargetType
import com.thesoftmax.aiclicker.core.common.tutorial.domain.model.state.TutorialSubjectState

import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlin.time.Duration.Companion.seconds


internal class QuickClickGameEngine (
    @Dispatcher(IO) ioDispatcher: CoroutineDispatcher,
    private val game: TutorialSubject.QuickClickGame,
) : TutorialSubjectController.QuickClickGame {

    private val coroutineScopeIo: CoroutineScope = CoroutineScope(SupervisorJob() + ioDispatcher)

    private var gameJob: Job? = null
    private var onGameCompleted: ((isWon: Boolean) -> Boolean)? = null


    private val _state: MutableStateFlow<TutorialSubjectState.QuickClickGame> = MutableStateFlow(defaultState())
    override val state: StateFlow<TutorialSubjectState.QuickClickGame> = _state


    override fun start() {
        if (gameJob != null) return

        gameJob = coroutineScopeIo.launch {
            Log.d(TAG, "Start game")

            // Init game values
            val initialTargets = game.rules.onStart()
            val gameDuration = game.durationSeconds
            _state.update { old ->
                old.copy(
                    isFinished = false,
                    score = 0,
                    timeLeft = gameDuration,
                    targets = initialTargets,
                )
            }

            // Loop for the total duration of the game, and update the timer one by one
            for (i in gameDuration - 1 downTo  0) {
                delay(1.seconds)

                Log.d(TAG, "onTimerTick $i")

                _state.update { old ->
                    val newTargets = game.rules.onTimerTick(old.targets, i)
                    old.copy(timeLeft = i, targets = newTargets, score = game.rules.getScore())
                }
            }

            // Game is over
            val isWon = game.rules.getScore() > game.scoreToReach
            Log.d(TAG, "Game over, victory=${isWon}")

            _state.update { old ->
                old.copy(
                    isFinished = true,
                    isWon = isWon,
                    timeLeft = 0,
                    targets = emptyMap()
                )
            }

            val consumed = onGameCompleted?.invoke(isWon) ?: true
            if (consumed) onGameCompleted = null
            gameJob = null
        }
    }

    override fun stop() {
        Log.d(TAG, "Stop game")

        onGameCompleted = null
        gameJob?.cancel()
        gameJob = null

        _state.update { defaultState() }
    }

    override fun onGameTargetHit(target: QuickClickGameTargetType) {
        _state.update { old ->
            val newTargets = game.rules.onTargetHit(old.targets, target)
            old.copy(
                targets = newTargets,
                score = game.rules.getScore(),
            )
        }
    }

    fun monitorNextCompletion(listener: ((isWon: Boolean) -> Boolean)?) {
        onGameCompleted = listener
    }

    private fun defaultState(): TutorialSubjectState.QuickClickGame =
        TutorialSubjectState.QuickClickGame(
            subject = game,
            isFinished = false,
            isWon = null,
            timeLeft = 0,
            score = 0,
            targets = emptyMap(),
        )
}



private const val TAG = "TutorialGameEngine"