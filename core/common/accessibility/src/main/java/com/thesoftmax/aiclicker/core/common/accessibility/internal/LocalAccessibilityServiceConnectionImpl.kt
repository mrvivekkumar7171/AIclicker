package com.thesoftmax.aiclicker.core.common.accessibility.internal

import com.thesoftmax.aiclicker.core.common.accessibility.domain.LocalAccessibilityService
import com.thesoftmax.aiclicker.core.common.accessibility.domain.LocalAccessibilityServiceConnection
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
internal class LocalAccessibilityServiceConnectionImpl @Inject constructor() : LocalAccessibilityServiceConnection {

    private val _localServiceFlow: MutableStateFlow<LocalAccessibilityService?> = MutableStateFlow(null)
    override val localServiceFlow: StateFlow<LocalAccessibilityService?> = _localServiceFlow

    override fun onAccessibilityServiceStarted(service: LocalAccessibilityService) {
        _localServiceFlow.update { service }
    }

    override fun onAccessibilityServiceStopped() {
        _localServiceFlow.update { null }
    }

    override fun isServiceStarted(): Boolean = localServiceFlow.value != null
    override fun getLocalService(): LocalAccessibilityService? = localServiceFlow.value
}