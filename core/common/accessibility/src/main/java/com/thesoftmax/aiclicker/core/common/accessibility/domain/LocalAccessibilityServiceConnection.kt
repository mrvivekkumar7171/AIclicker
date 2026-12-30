package com.thesoftmax.aiclicker.core.common.accessibility.domain

import kotlinx.coroutines.flow.StateFlow


interface LocalAccessibilityServiceConnection {

    val localServiceFlow: StateFlow<LocalAccessibilityService?>

    fun onAccessibilityServiceStarted(service: LocalAccessibilityService)
    fun onAccessibilityServiceStopped()

    fun isServiceStarted(): Boolean = localServiceFlow.value != null
    fun getLocalService(): LocalAccessibilityService? = localServiceFlow.value
}