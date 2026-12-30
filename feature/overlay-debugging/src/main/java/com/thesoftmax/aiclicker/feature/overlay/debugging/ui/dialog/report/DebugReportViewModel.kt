package com.thesoftmax.aiclicker.feature.overlay.debugging.ui.dialog.report


import androidx.lifecycle.ViewModel
import com.thesoftmax.aiclicker.core.common.overlays.di.OverlayViewModel
import com.thesoftmax.aiclicker.core.smart.debugging.domain.DebuggingRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject


/** ViewModel for the [DebugReportScreen]. */
@OverlayViewModel
class DebugReportViewModel @Inject constructor(
    debuggingRepository: DebuggingRepository,
) : ViewModel() {

    val isDebugReportAvailable: Flow<Boolean> = debuggingRepository.isDebugReportAvailable

}