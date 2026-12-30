package com.thesoftmax.aiclicker.core.common.tutorial.internal.monitoring

import android.graphics.Rect

import com.thesoftmax.aiclicker.core.base.di.Dispatcher
import com.thesoftmax.aiclicker.core.base.di.HiltCoroutineDispatchers.IO
import com.thesoftmax.aiclicker.core.common.tutorial.domain.MonitoredViewsManager
import com.thesoftmax.aiclicker.core.common.tutorial.domain.model.monitoring.MonitoredViewType

import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject
import javax.inject.Singleton
import kotlin.collections.set

@Singleton
internal class MonitoredViewsManagerImpl @Inject constructor(
    @Dispatcher(IO) ioDispatcher: CoroutineDispatcher,
) : MonitoredViewsManager {

    private val coroutineScopeIo: CoroutineScope = CoroutineScope(SupervisorJob() + ioDispatcher)
    private val monitoredViews: MutableMap<MonitoredViewType, MonitoredElement> = mutableMapOf()
    private val monitoredClicks: MutableMap<MonitoredViewType, () -> Unit> = mutableMapOf()

    private var textMonitoringJob: Job? = null
    private var numberMonitoringJob: Job? = null

    private var isViewMonitoringEnabled: MutableStateFlow<Boolean> = MutableStateFlow(false)


    internal fun setViewMonitoringState(isEnabled: Boolean) {
        isViewMonitoringEnabled.update { isEnabled }
    }

    override fun attach(type: MonitoredViewType, screenPosition: Rect): Boolean {
        if (!isViewMonitoringEnabled.value) return false

        monitoredViews.getOrPut(type, ::MonitoredElement).setPosition(screenPosition)
        return true
    }

    override fun detach(type: MonitoredViewType) {
        monitoredViews[type]?.reset()
    }

    override fun notifyClick(type: MonitoredViewType) {
        monitoredClicks[type]?.invoke()
    }

    override fun notifyTextChanged(type: MonitoredViewType, text: String) {
        monitoredViews[type]?.setText(text)
    }

    override fun getViewPosition(type: MonitoredViewType): StateFlow<Rect>? =
        monitoredViews[type]?.position

    fun setExpectedViews(types: Set<MonitoredViewType>) {
        types.forEach { type -> monitoredViews.getOrPut(type, ::MonitoredElement) }
    }

    fun clearExpectedViews() {
        monitoredViews.clear()
    }

    fun monitorNextClick(type: MonitoredViewType, listener: () -> Unit) {
        monitoredClicks[type] = {
            monitoredClicks.remove(type)
            listener()
        }
    }

    fun stopNextClickMonitoring(type: MonitoredViewType) {
        monitoredClicks.remove(type)
    }

    fun monitorText(type: MonitoredViewType, text: String, listener: () -> Unit) {
        textMonitoringJob = coroutineScopeIo.launch {
            monitoredViews[type]?.text?.collect { viewText ->
                if (text != viewText) return@collect

                monitoredClicks.remove(type)
                listener()

                textMonitoringJob?.cancel()
                textMonitoringJob = null
            }
        }
    }

    fun monitorNumber(type: MonitoredViewType, number: Double, listener: () -> Unit) {
        numberMonitoringJob = coroutineScopeIo.launch {
            monitoredViews[type]?.text?.collect { viewText ->
                val value = viewText?.toDoubleOrNull()
                if (value != number) return@collect

                monitoredClicks.remove(type)
                listener()

                numberMonitoringJob?.cancel()
                numberMonitoringJob = null
            }
        }
    }

    fun stopMonitoring(type: MonitoredViewType) {
        monitoredClicks.remove(type)

        textMonitoringJob?.cancel()
        textMonitoringJob = null

        numberMonitoringJob?.cancel()
        numberMonitoringJob = null
    }
}