package com.thesoftmax.aiclicker.core.common.overlays.internal.viewmodel

import android.app.Application
import android.content.Context

import androidx.lifecycle.SavedStateViewModelFactory
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.viewmodel.CreationExtras
import androidx.lifecycle.viewmodel.MutableCreationExtras

import com.thesoftmax.aiclicker.core.common.overlays.navigation.OverlayDestination
import com.thesoftmax.aiclicker.core.common.overlays.di.OverlayViewModelComponent
import com.thesoftmax.aiclicker.core.common.overlays.di.OverlayViewModelComponentBuilder
import com.thesoftmax.aiclicker.core.common.overlays.di.OverlayViewModelsEntryPoint

import dagger.hilt.EntryPoints
import dagger.hilt.android.qualifiers.ApplicationContext

import javax.inject.Inject
import javax.inject.Provider
import javax.inject.Singleton

/** The destination of the entry creating the ViewModel, set in its default CreationExtras. */
internal val OVERLAY_DESTINATION_KEY: CreationExtras.Key<OverlayDestination> =
    object : CreationExtras.Key<OverlayDestination> {}

/**
 * Creates the ViewModels registered in the [OverlayViewModelComponent], with a new component for each of them. The
 * other ones are created by a [SavedStateViewModelFactory], like the default factory of an Activity.
 */
@Singleton
internal class OverlayViewModelFactory @Inject constructor(
    @ApplicationContext context: Context,
    private val componentBuilder: Provider<OverlayViewModelComponentBuilder>,
) : ViewModelProvider.Factory {

    private val application: Application = context.applicationContext as Application
    private val fallbackFactory: ViewModelProvider.Factory = SavedStateViewModelFactory()

    override fun <T : ViewModel> create(modelClass: Class<T>, extras: CreationExtras): T {
        val destination = checkNotNull(extras[OVERLAY_DESTINATION_KEY]) {
            "$modelClass must be created from an OverlayEntry"
        }
        val overlayExtras = MutableCreationExtras(extras).apply { set(APPLICATION_KEY, application) }

        val component = componentBuilder.get()
            .destination(destination)
            .creationExtras(overlayExtras)
            .build()
        val viewModelProvider = EntryPoints.get(component, OverlayViewModelsEntryPoint::class.java)
            .overlayViewModels()[modelClass]
            ?: return fallbackFactory.create(modelClass, overlayExtras)

        return modelClass.cast(viewModelProvider.get())!!
    }
}
