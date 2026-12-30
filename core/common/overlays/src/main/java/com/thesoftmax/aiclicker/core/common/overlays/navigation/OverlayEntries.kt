package com.thesoftmax.aiclicker.core.common.overlays.navigation

import androidx.compose.runtime.Composable

import kotlin.reflect.KClass

/**
 * The UI of the overlay destinations declared by a module.
 *
 * Contributed to the overlay windows with a Hilt multibinding, once per module:
 * ```
 * @Binds @IntoSet
 * abstract fun bindsMyOverlayEntries(entries: MyOverlayEntries): OverlayEntries
 * ```
 * Destinations stay internal to their module: other modules navigate to them through its navigator, declared in
 * core:common:navigation.
 */
interface OverlayEntries {

    /** Register the UI of each destination of the module with [OverlayEntriesBuilder.entry]. */
    fun OverlayEntriesBuilder.register()
}

interface OverlayEntriesBuilder {

    /** Register the UI of the destinations of class [D]. A destination class must be registered only once. */
    fun <D : OverlayDestination> entry(destinationClass: KClass<D>, content: @Composable (destination: D) -> Unit)
}

/** Register the UI of the destinations of class [D]. A destination class must be registered only once. */
inline fun <reified D : OverlayDestination> OverlayEntriesBuilder.entry(
    noinline content: @Composable (destination: D) -> Unit,
) {
    entry(D::class, content)
}
