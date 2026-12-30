package com.thesoftmax.aiclicker.core.common.overlays.di

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.createSavedStateHandle
import androidx.lifecycle.viewmodel.CreationExtras

import com.thesoftmax.aiclicker.core.common.overlays.navigation.OverlayDestination

import dagger.BindsInstance
import dagger.Module
import dagger.Provides
import dagger.hilt.DefineComponent
import dagger.hilt.EntryPoint
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import dagger.multibindings.Multibinds

import javax.inject.Provider

/**
 * The Hilt component of the ViewModels of the overlay destinations, the overlay equivalent of Hilt ViewModelComponent:
 * one instance is created for each ViewModel.
 *
 * Its ViewModels can inject, in addition of the singletons:
 * - the [OverlayDestination] of the entry owning them, to read its arguments.
 * - a [SavedStateHandle], scoped to the ViewModel. The overlay windows are not restored after the process death: it
 *   lives as long as the ViewModel.
 *
 * A ViewModel with an @Inject constructor is registered by annotating it with [OverlayViewModel]. It is then created by
 * the default factory of the overlay entries, the content of a destination gets it with `viewModel<MyViewModel>()`.
 * The ViewModels not registered are created with their no-argument, `SavedStateHandle` or `Application` constructor.
 */
@OverlayViewModelScoped
@DefineComponent(parent = SingletonComponent::class)
interface OverlayViewModelComponent

@DefineComponent.Builder
interface OverlayViewModelComponentBuilder {
    fun destination(@BindsInstance destination: OverlayDestination): OverlayViewModelComponentBuilder
    fun creationExtras(@BindsInstance extras: CreationExtras): OverlayViewModelComponentBuilder
    fun build(): OverlayViewModelComponent
}


@Module
@InstallIn(OverlayViewModelComponent::class)
internal abstract class OverlayViewModelModule {

    /** Allows the map to be empty, until the feature modules register their ViewModels. */
    @Multibinds
    abstract fun overlayViewModels(): Map<Class<out ViewModel>, ViewModel>

    companion object {
        /** Only created if the ViewModel requests it: it registers its state in the entry SavedStateRegistry. */
        @Provides
        @OverlayViewModelScoped
        fun providesSavedStateHandle(extras: CreationExtras): SavedStateHandle =
            extras.createSavedStateHandle()
    }
}

@EntryPoint
@InstallIn(OverlayViewModelComponent::class)
internal interface OverlayViewModelsEntryPoint {
    fun overlayViewModels(): Map<Class<out ViewModel>, @JvmSuppressWildcards Provider<ViewModel>>
}
