package com.thesoftmax.aiclicker.feature.overlay.config.smart.navigation

import com.thesoftmax.aiclicker.core.common.navigation.navigator.SmartConfigNavigator
import com.thesoftmax.aiclicker.core.common.overlays.navigation.OverlayBackStack
import com.thesoftmax.aiclicker.feature.overlay.config.smart.domain.EditionRepository
import com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.mainmenu.MainMenuDestination

import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.SharedFlow

import javax.inject.Inject
import javax.inject.Singleton

@Singleton
internal class SmartConfigNavigatorImpl @Inject constructor(
    private val backStack: OverlayBackStack,
    private val editionRepository: EditionRepository,
) : SmartConfigNavigator {

    private val _overMainMenuClosed: MutableSharedFlow<Unit> = MutableSharedFlow(extraBufferCapacity = 1)
    /** Emits when the overlays above the main menu have been closed: the edition they were doing must be cancelled. */
    val overMainMenuClosed: SharedFlow<Unit> = _overMainMenuClosed

    override fun showMainMenu(onStopClicked: () -> Unit) {
        backStack.push(MainMenuDestination(onStopClicked))
    }

    override fun isEditingScenario(): Boolean =
        editionRepository.isEditionRunning()

    override fun closeOverMainMenu() {
        val isEditing = isEditingScenario()
        if (backStack.popUpTo { it is MainMenuDestination } && isEditing) _overMainMenuClosed.tryEmit(Unit)
    }

    override fun onMediaProjectionLost() {
        closeOverMainMenu()
    }
}
