package com.thesoftmax.aiclicker.feature.launcher.ui.settings.permissions

import androidx.activity.ComponentActivity
import androidx.lifecycle.ViewModel

import com.thesoftmax.aiclicker.feature.launcher.domain.usecase.ServicePermission
import com.thesoftmax.aiclicker.feature.launcher.domain.usecase.ServicePermissionState
import com.thesoftmax.aiclicker.feature.launcher.domain.usecase.ServicePermissionsUseCase

import dagger.hilt.android.lifecycle.HiltViewModel

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

import javax.inject.Inject

@HiltViewModel
class PermissionsViewModel @Inject constructor(
    private val servicePermissions: ServicePermissionsUseCase,
) : ViewModel() {

    private val _uiState: MutableStateFlow<List<ServicePermissionState>> =
        MutableStateFlow(servicePermissions.getStates())
    val uiState: StateFlow<List<ServicePermissionState>> = _uiState.asStateFlow()

    /** The user may come back from the settings of the device, with a permission granted or revoked. */
    fun refresh() {
        _uiState.value = servicePermissions.getStates()
    }

    fun requestPermission(activity: ComponentActivity, permission: ServicePermission) {
        servicePermissions.request(activity, permission)
    }
}
