package com.thesoftmax.aiclicker.core.common.overlays.di

import androidx.lifecycle.ViewModel
import dagger.MapKey
import javax.inject.Scope
import kotlin.reflect.KClass

/**
 * Registers a ViewModel in the [OverlayViewModelComponent], the overlay equivalent of @HiltViewModel:
 * ```
 * @OverlayViewModel
 * class MyViewModel @Inject constructor(...) : ViewModel()
 * ```
 * The KSP processor of core:common:overlays:overlays-ksp-processor, added by the buzbuz.hilt convention plugin,
 * generates the Hilt module binding it with an [OverlayViewModelKey].
*/
@Target(AnnotationTarget.CLASS)
@Retention(AnnotationRetention.BINARY)
annotation class OverlayViewModel

/** A single instance of the binding is shared by the dependencies of a ViewModel. */
@Scope
@Retention(AnnotationRetention.BINARY)
annotation class OverlayViewModelScoped

/** Map key registering a ViewModel in the [OverlayViewModelComponent], see [OverlayViewModel]. */
@MapKey
@Retention(AnnotationRetention.RUNTIME)
annotation class OverlayViewModelKey(val value: KClass<out ViewModel>)