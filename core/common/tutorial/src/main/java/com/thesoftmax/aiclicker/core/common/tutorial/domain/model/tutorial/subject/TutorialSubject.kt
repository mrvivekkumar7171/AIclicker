package com.thesoftmax.aiclicker.core.common.tutorial.domain.model.tutorial.subject

import androidx.annotation.StringRes
import com.thesoftmax.aiclicker.core.common.tutorial.domain.model.tutorial.subject.quickclickgame.QuickClickGameRules

/**
 * Describes the interactive subject that runs alongside a tutorial's step sequence.
 *
 * The engine creates a matching [TutorialSubjectController] from the concrete subtype and exposes
 * it to the feature layer so UI components can drive and observe the subject.
 */
sealed interface TutorialSubject {

    /**
     * A timed mini-game subject where the user must reach a target score before time runs out.
     *
     * @property instructionsResId string resource explaining how to play, shown before the game starts.
     * @property scoreToReach minimum score (exclusive) the user must exceed to win.
     * @property durationSeconds total game duration in seconds.
     * @property rules strategy object that controls target placement, movement, and scoring.
     */
    data class QuickClickGame(
        @field:StringRes val instructionsResId: Int,
        val scoreToReach: Int,
        val durationSeconds: Long,
        val rules: QuickClickGameRules,
    ) : TutorialSubject

    /**
     *
     */
    data class TimingGame(
        @field:StringRes val instructionsResId: Int,
        val clickCount: Int,
        val frequencyMs: Int,
        val targetTotalDiffMs: Long,
    ) : TutorialSubject
}