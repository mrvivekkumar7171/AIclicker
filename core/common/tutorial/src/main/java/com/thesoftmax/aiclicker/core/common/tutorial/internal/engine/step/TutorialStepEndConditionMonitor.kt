package com.thesoftmax.aiclicker.core.common.tutorial.internal.engine.step

import com.thesoftmax.aiclicker.core.base.di.Dispatcher
import com.thesoftmax.aiclicker.core.base.di.HiltCoroutineDispatchers.IO
import com.thesoftmax.aiclicker.core.common.overlays.OverlayWindowsController
import com.thesoftmax.aiclicker.core.common.tutorial.domain.model.tutorial.step.TutorialStepEndCondition
import com.thesoftmax.aiclicker.core.common.tutorial.internal.monitoring.MonitoredViewsManagerImpl

import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.launch
import javax.inject.Inject
import javax.inject.Provider

internal class TutorialStepEndConditionMonitor @Inject constructor(
    @param:Dispatcher(IO) private val ioDispatcher: CoroutineDispatcher,
    private val monitoredViewsManager: MonitoredViewsManagerImpl,
    // Provided: the windows controller depends on the overlay entries, some of them on the tutorial.
    private val overlayWindowsController: Provider<OverlayWindowsController>,
) {

    private val coroutineScopeIo: CoroutineScope = CoroutineScope(SupervisorJob() + ioDispatcher)
    private var stepConditionMonitoringJob: Job? = null


    fun monitorCondition(
        condition: TutorialStepEndCondition,
        onConditionReached: () -> Unit
    ) = when (condition) {

        is TutorialStepEndCondition.MonitoredViewClicked -> {
            monitoredViewsManager.monitorNextClick(
                type = condition.type,
                listener = onConditionReached,
            )
        }

        is TutorialStepEndCondition.OverlayStackVisibilityChanged -> {
            val expectedVisibility = condition.newVisibility
            stepConditionMonitoringJob = coroutineScopeIo.launch {
                overlayWindowsController.get().isSuspended.collect { isSuspended ->
                    if (isSuspended == expectedVisibility) return@collect

                    onConditionReached()
                    stepConditionMonitoringJob?.cancel()
                    stepConditionMonitoringJob = null
                }
            }
        }

        TutorialStepEndCondition.Immediate ->
            onConditionReached()

        TutorialStepEndCondition.NextButton -> Unit // handled via onNextStepButtonPressed
    }

    fun stopMonitoring(condition: TutorialStepEndCondition) {
        when (condition) {
            is TutorialStepEndCondition.MonitoredViewClicked -> {
                monitoredViewsManager.stopNextClickMonitoring(condition.type)
            }

            is TutorialStepEndCondition.OverlayStackVisibilityChanged -> {
                stepConditionMonitoringJob?.cancel()
                stepConditionMonitoringJob = null
            }

            TutorialStepEndCondition.NextButton,
            TutorialStepEndCondition.Immediate -> Unit
        }
    }

    fun clearMonitoring() {
        stepConditionMonitoringJob?.cancel()
        stepConditionMonitoringJob = null
    }
}