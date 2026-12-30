package com.thesoftmax.aiclicker.core.common.tutorial.impl.engine

import android.os.Build

import com.thesoftmax.aiclicker.core.common.tutorial.domain.model.tutorial.step.TutorialStep
import com.thesoftmax.aiclicker.core.common.tutorial.domain.model.tutorial.step.TutorialStepEndCondition
import com.thesoftmax.aiclicker.core.common.tutorial.domain.model.tutorial.step.TutorialStepStartCondition
import com.thesoftmax.aiclicker.core.common.tutorial.internal.engine.step.TutorialStepsOrchestrator

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [Build.VERSION_CODES.Q])
class TutorialStepsOrchestratorTest {

    private lateinit var orchestrator: TutorialStepsOrchestrator

    private val onStepEnded = mutableListOf<TutorialStep>()
    private val onNewStep = mutableListOf<TutorialStep>()
    private var completionCount = 0

    private fun makeStep(index: Int): TutorialStep.TutorialOverlay =
        TutorialStep.TutorialOverlay(
            stepStartCondition = TutorialStepStartCondition.Immediate,
            stepEndCondition = TutorialStepEndCondition.NextButton,
            contentTextResId = index,
        )

    @Before
    fun setUp() {
        orchestrator = TutorialStepsOrchestrator()
        onStepEnded.clear()
        onNewStep.clear()
        completionCount = 0
    }

    private fun initWith(vararg steps: TutorialStep) {
        orchestrator.init(
            steps = steps.toList(),
            onStepEnded = { onStepEnded.add(it) },
            onNewStep = { onNewStep.add(it) },
            onCompleted = { completionCount++ },
        )
    }

    // --- init ---

    @Test
    fun `init sets current step to first step`() {
        val step0 = makeStep(0)
        val step1 = makeStep(1)
        initWith(step0, step1)

        assertEquals(step0, orchestrator.getCurrentStep())
    }

    @Test
    fun `init invokes onNewStep with first step`() {
        val step0 = makeStep(0)
        initWith(step0)

        assertEquals(listOf(step0), onNewStep)
    }

    @Test
    fun `init does not invoke onStepEnded`() {
        initWith(makeStep(0))

        assertEquals(emptyList<TutorialStep>(), onStepEnded)
    }

    @Test
    fun `init does not invoke onCompleted`() {
        initWith(makeStep(0))

        assertEquals(0, completionCount)
    }

    // --- getStep ---

    @Test
    fun `getStep returns step at given valid index`() {
        val step0 = makeStep(0)
        val step1 = makeStep(1)
        initWith(step0, step1)

        assertEquals(step1, orchestrator.getStep(1))
    }

    @Test
    fun `getStep returns null for out-of-range index`() {
        initWith(makeStep(0))

        assertNull(orchestrator.getStep(5))
    }

    @Test
    fun `getStep returns null before init`() {
        assertNull(orchestrator.getStep(0))
    }

    // --- nextStep ---

    @Test
    fun `nextStep advances to second step`() {
        val step0 = makeStep(0)
        val step1 = makeStep(1)
        initWith(step0, step1)

        orchestrator.nextStep()

        assertEquals(step1, orchestrator.getCurrentStep())
    }

    @Test
    fun `nextStep invokes onStepEnded with old step`() {
        val step0 = makeStep(0)
        initWith(step0, makeStep(1))

        orchestrator.nextStep()

        assertEquals(listOf(step0), onStepEnded)
    }

    @Test
    fun `nextStep invokes onNewStep with new step`() {
        val step1 = makeStep(1)
        initWith(makeStep(0), step1)
        onNewStep.clear() // ignore init callback

        orchestrator.nextStep()

        assertEquals(listOf(step1), onNewStep)
    }

    @Test
    fun `nextStep on last step invokes onCompleted`() {
        initWith(makeStep(0))

        orchestrator.nextStep()

        assertEquals(1, completionCount)
    }

    @Test
    fun `nextStep on last step does not change current step`() {
        val step0 = makeStep(0)
        initWith(step0)

        orchestrator.nextStep()

        // stepIndex is never incremented past lastIndex; step is still accessible
        assertEquals(step0, orchestrator.getCurrentStep())
    }

    @Test
    fun `nextStep before init does nothing`() {
        orchestrator.nextStep()

        assertEquals(0, completionCount)
        assertEquals(emptyList<TutorialStep>(), onNewStep)
    }

    // --- setStepIndex ---

    @Test
    fun `setStepIndex with valid index updates current step`() {
        val step1 = makeStep(1)
        initWith(makeStep(0), step1, makeStep(2))

        orchestrator.setStepIndex(1)

        assertEquals(step1, orchestrator.getCurrentStep())
    }

    @Test
    fun `setStepIndex invokes onStepEnded with previous step`() {
        val step0 = makeStep(0)
        initWith(step0, makeStep(1))

        orchestrator.setStepIndex(1)

        assertEquals(listOf(step0), onStepEnded)
    }

    @Test
    fun `setStepIndex invokes onNewStep with new step`() {
        val step1 = makeStep(1)
        initWith(makeStep(0), step1)
        onNewStep.clear()

        orchestrator.setStepIndex(1)

        assertEquals(listOf(step1), onNewStep)
    }

    @Test
    fun `setStepIndex with lastIndex plus one triggers completion`() {
        initWith(makeStep(0), makeStep(1))

        orchestrator.setStepIndex(2)

        assertEquals(1, completionCount)
    }

    @Test
    fun `setStepIndex with out-of-range index is ignored`() {
        val step0 = makeStep(0)
        initWith(step0)
        onNewStep.clear()

        orchestrator.setStepIndex(99)

        assertEquals(step0, orchestrator.getCurrentStep())
        assertEquals(emptyList<TutorialStep>(), onNewStep)
    }

    @Test
    fun `setStepIndex with negative index is ignored`() {
        val step0 = makeStep(0)
        initWith(step0)
        onNewStep.clear()

        orchestrator.setStepIndex(-1)

        assertEquals(step0, orchestrator.getCurrentStep())
        assertEquals(emptyList<TutorialStep>(), onNewStep)
    }

    // --- clear ---

    @Test
    fun `clear makes getCurrentStep return null`() {
        initWith(makeStep(0))

        orchestrator.clear()

        assertNull(orchestrator.getCurrentStep())
    }

    @Test
    fun `clear makes getStep return null`() {
        initWith(makeStep(0), makeStep(1))

        orchestrator.clear()

        assertNull(orchestrator.getStep(0))
    }

    @Test
    fun `nextStep after clear does nothing`() {
        initWith(makeStep(0))
        orchestrator.clear()
        completionCount = 0
        onNewStep.clear()

        orchestrator.nextStep()

        assertEquals(0, completionCount)
        assertEquals(emptyList<TutorialStep>(), onNewStep)
    }
}
