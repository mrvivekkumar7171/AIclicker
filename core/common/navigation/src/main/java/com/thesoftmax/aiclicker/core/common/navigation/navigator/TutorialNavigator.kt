package com.thesoftmax.aiclicker.core.common.navigation.navigator

import android.content.Context
import androidx.annotation.MainThread
import com.thesoftmax.aiclicker.core.common.navigation.NavigationEntryPoint
import com.thesoftmax.aiclicker.core.common.overlays.navigation.OverlayBackStack
import com.thesoftmax.aiclicker.core.common.tutorial.domain.model.Tip
import dagger.hilt.EntryPoints

/** The tutorials opened in the overlays. The tutorial screens are reached with [com.thesoftmax.aiclicker.core.common.navigation.TutorialRoute]. */
interface TutorialNavigator {

    /**
     * Push the dialog of a tip in the Compose overlays.
     *
     * @param onDismissed called once the tip is closed, after it is popped: it can navigate.
     */
    @MainThread
    fun pushTip(backStack: OverlayBackStack, tip: Tip, onDismissed: () -> Unit = {})

}

fun Context.getTutorialNavigator(): TutorialNavigator =
    EntryPoints
        .get(applicationContext, NavigationEntryPoint::class.java)
        .tutorialNavigator()
