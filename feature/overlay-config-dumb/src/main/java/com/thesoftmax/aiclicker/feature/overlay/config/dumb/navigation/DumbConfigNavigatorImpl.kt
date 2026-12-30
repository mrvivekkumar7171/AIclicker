package com.thesoftmax.aiclicker.feature.overlay.config.dumb.navigation

import com.thesoftmax.aiclicker.core.common.navigation.navigator.DumbConfigNavigator
import com.thesoftmax.aiclicker.core.common.overlays.navigation.OverlayBackStack
import com.thesoftmax.aiclicker.feature.overlay.config.dumb.domain.DumbEditionRepository
import com.thesoftmax.aiclicker.feature.overlay.config.dumb.ui.mainmenu.DumbMainMenuDestination

import javax.inject.Inject
import javax.inject.Singleton

@Singleton
internal class DumbConfigNavigatorImpl @Inject constructor(
    private val backStack: OverlayBackStack,
    private val dumbEditionRepository: DumbEditionRepository,
) : DumbConfigNavigator {

    override fun showMainMenu(onStopClicked: () -> Unit) {
        backStack.push(DumbMainMenuDestination(onStopClicked))
    }

    override fun isEditingScenario(): Boolean =
        dumbEditionRepository.editedDumbScenario.value != null

    override fun closeOverMainMenu() {
        val isEditing = isEditingScenario()
        if (backStack.popUpTo { it is DumbMainMenuDestination } && isEditing) dumbEditionRepository.stopEdition()
    }
}
