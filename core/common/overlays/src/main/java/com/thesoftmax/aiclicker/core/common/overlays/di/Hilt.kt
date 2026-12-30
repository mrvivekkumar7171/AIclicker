package com.thesoftmax.aiclicker.core.common.overlays.di

import androidx.lifecycle.ViewModelProvider

import com.thesoftmax.aiclicker.core.common.overlays.navigation.OverlayBackStack
import com.thesoftmax.aiclicker.core.common.overlays.OverlayWindowsController
import com.thesoftmax.aiclicker.core.common.overlays.internal.OverlayWindowsControllerImpl
import com.thesoftmax.aiclicker.core.common.overlays.internal.backstack.OverlayBackStackImpl
import com.thesoftmax.aiclicker.core.common.overlays.internal.viewmodel.OverlayViewModelFactory

import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

import javax.inject.Qualifier

@Module
@InstallIn(SingletonComponent::class)
abstract class OverlaysComposeModule {

    @Binds
    internal abstract fun bindsOverlayBackStack(backStack: OverlayBackStackImpl): OverlayBackStack

    @Binds
    internal abstract fun bindsOverlayWindowsController(windowsController: OverlayWindowsControllerImpl): OverlayWindowsController

    @Binds @OverlayEntryViewModelFactory
    internal abstract fun bindsOverlayEntryViewModelFactory(factory: OverlayViewModelFactory): ViewModelProvider.Factory
}

/** The default ViewModel factory of the overlay entries. */
@Qualifier
@Retention(AnnotationRetention.BINARY)
internal annotation class OverlayEntryViewModelFactory
