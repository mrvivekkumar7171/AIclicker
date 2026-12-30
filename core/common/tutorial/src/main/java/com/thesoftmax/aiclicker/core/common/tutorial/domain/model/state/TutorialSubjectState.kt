package com.thesoftmax.aiclicker.core.common.tutorial.domain.model.state

import com.thesoftmax.aiclicker.core.common.tutorial.domain.model.tutorial.subject.TutorialSubject
import com.thesoftmax.aiclicker.core.common.tutorial.domain.model.tutorial.subject.quickclickgame.QuickClickGameTargetState
import com.thesoftmax.aiclicker.core.common.tutorial.domain.model.tutorial.subject.quickclickgame.QuickClickGameTargetType

/**
 * Live state of the active tutorial subject, emitted on [TutorialSubjectController.Game.state].
 *
 * The sealed hierarchy mirrors [TutorialSubject]: each subject type has a matching state subtype.
 */
sealed interface TutorialSubjectState {

    val subject: TutorialSubject

    /**
     * Live state for a [TutorialSubject.QuickClickGame] subject.
     *
     * @property isFinished `true` once the game timer has reached zero.
     * @property isWon `true` if the player's score exceeded [TutorialSubject.QuickClickGame.scoreToReach],
     *   `false` if the game ended without reaching it, or `null` while the game is still in progress.
     * @property timeLeft remaining game duration in milliseconds; 0 before the game starts or after it ends.
     * @property score the player's current score as reported by [TutorialGameRules.getScore].
     * @property targets current target positions keyed by [QuickClickGameTargetType]; empty when no
     *   targets should be displayed (before start or after game over).
     */
    data class QuickClickGame(
        override val subject: TutorialSubject.QuickClickGame,
        val isFinished: Boolean,
        val isWon: Boolean?,
        val timeLeft: Long,
        val score: Int,
        val targets: Map<QuickClickGameTargetType, QuickClickGameTargetState>,
    ) : TutorialSubjectState

    data class TimingGame(
        override val subject: TutorialSubject.TimingGame,
        val isStarted: Boolean,
        val isWon: Boolean?,
        val clickCount: Int,
        val cumulativeTimeDiffMs: Long,
        val lastTimeDiffMs: Long,
    ) : TutorialSubjectState
}