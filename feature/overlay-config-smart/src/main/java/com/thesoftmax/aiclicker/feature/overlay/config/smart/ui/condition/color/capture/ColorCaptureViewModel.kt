package com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.condition.color.capture

import android.graphics.Bitmap
import android.graphics.Point

import androidx.core.graphics.get
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope

import com.thesoftmax.aiclicker.core.common.overlays.di.OverlayViewModel
import com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.usecase.capture.TakeScreenshotUseCase
import com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.condition.color.extensions.toRgbaHexString

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

import javax.inject.Inject

/** ViewModel for the [ColorCaptureScreen]. */
@OverlayViewModel
class ColorCaptureViewModel @Inject constructor(
    private val takeScreenshot: TakeScreenshotUseCase,
) : ViewModel() {

    private val _uiState = MutableStateFlow<ColorCaptureUiState>(ColorCaptureUiState.ScreenSelection())
    val uiState: StateFlow<ColorCaptureUiState> = _uiState.asStateFlow()

    fun captureScreen() {
        if (_uiState.value !is ColorCaptureUiState.ScreenSelection) return
        _uiState.value = ColorCaptureUiState.Capturing

        viewModelScope.launch {
            val screenshot = takeScreenshot()
            _uiState.value =
                if (screenshot == null) ColorCaptureUiState.ScreenSelection(isCaptureFailed = true)
                else screenshot.toPixelSelection(Point(screenshot.width / 2, screenshot.height / 2))
        }
    }

    fun onCaptureFailureShown() {
        if ((_uiState.value as? ColorCaptureUiState.ScreenSelection)?.isCaptureFailed != true) return
        _uiState.value = ColorCaptureUiState.ScreenSelection()
    }

    /** Drop the screenshot to capture the screen again. */
    fun cancelPixelSelection() {
        if (_uiState.value !is ColorCaptureUiState.PixelSelection) return
        _uiState.value = ColorCaptureUiState.ScreenSelection()
    }

    /** Select the pixel at [x], [y] in the screenshot, kept in it. */
    fun selectPixel(x: Int, y: Int) {
        val state = _uiState.value as? ColorCaptureUiState.PixelSelection ?: return
        val screenshot = state.screenshot

        val pixel = Point(x.coerceIn(0, screenshot.width - 1), y.coerceIn(0, screenshot.height - 1))
        if (pixel == state.selectedPixel) return

        _uiState.value = screenshot.toPixelSelection(pixel)
    }

    private fun Bitmap.toPixelSelection(pixel: Point): ColorCaptureUiState.PixelSelection {
        val color = get(pixel.x, pixel.y)
        return ColorCaptureUiState.PixelSelection(
            screenshot = this,
            selectedPixel = pixel,
            selectedColor = color,
            selectedColorText = color.toRgbaHexString(),
        )
    }
}
