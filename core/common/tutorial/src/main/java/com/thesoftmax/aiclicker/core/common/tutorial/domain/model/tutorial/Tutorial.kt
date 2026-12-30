package com.thesoftmax.aiclicker.core.common.tutorial.domain.model.tutorial

import com.thesoftmax.aiclicker.core.common.tutorial.domain.model.tutorial.step.TutorialStep
import com.thesoftmax.aiclicker.core.common.tutorial.domain.model.tutorial.subject.TutorialSubject

/**
 * Root definition of a single tutorial.
 *
 * Implementations are declared in the feature module and passed to the engine at runtime.
 * The engine drives the [steps] sequence and delegates subject-specific logic to a controller
 * created from [subject].
 *
 * @property info Display metadata (name and description string resources).
 * @property subject The interactive subject (e.g. a mini-game) that runs alongside the step sequence.
 * @property steps Ordered sequence of steps the user must complete to finish the tutorial.
 */
data class Tutorial(
    val info: TutorialInfo,
    val subject: TutorialSubject,
    val steps: List<TutorialStep>,
)

