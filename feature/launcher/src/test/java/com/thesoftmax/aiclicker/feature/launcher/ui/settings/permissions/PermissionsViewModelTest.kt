package com.thesoftmax.aiclicker.feature.launcher.ui.settings.permissions

import androidx.activity.ComponentActivity

import com.thesoftmax.aiclicker.feature.launcher.domain.usecase.ServicePermission
import com.thesoftmax.aiclicker.feature.launcher.domain.usecase.ServicePermissionState
import com.thesoftmax.aiclicker.feature.launcher.domain.usecase.ServicePermissionsUseCase

import io.mockk.every
import io.mockk.justRun
import io.mockk.mockk
import io.mockk.verify

import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test

class PermissionsViewModelTest {

    private val mockServicePermissions: ServicePermissionsUseCase = mockk()

    private lateinit var viewModel: PermissionsViewModel

    @Before
    fun setUp() {
        every { mockServicePermissions.getStates() } returns allGranted
        viewModel = PermissionsViewModel(mockServicePermissions)
    }

    @Test
    fun `uiState contains the permissions states`() {
        assertEquals(allGranted, viewModel.uiState.value)
    }

    @Test
    fun `refresh reads the permissions states again`() {
        val states = listOf(ServicePermissionState(ServicePermission.OVERLAY, isGranted = false))
        every { mockServicePermissions.getStates() } returns states

        viewModel.refresh()

        assertEquals(states, viewModel.uiState.value)
    }

    @Test
    fun `requestPermission starts the request of the permission`() {
        val activity: ComponentActivity = mockk()
        justRun { mockServicePermissions.request(any(), any()) }

        viewModel.requestPermission(activity, ServicePermission.NOTIFICATION)

        verify(exactly = 1) { mockServicePermissions.request(activity, ServicePermission.NOTIFICATION) }
    }

    private val allGranted: List<ServicePermissionState> =
        ServicePermission.entries.map { ServicePermissionState(it, isGranted = true) }
}
