package com.thesoftmax.aiclicker.core.common.overlays.internal.window

import androidx.compose.runtime.Composable

import com.thesoftmax.aiclicker.core.common.overlays.navigation.OverlayDestination
import com.thesoftmax.aiclicker.core.common.overlays.navigation.OverlayEntries
import com.thesoftmax.aiclicker.core.common.overlays.navigation.OverlayEntriesBuilder

import kotlin.reflect.KClass

/** Renders the UI of a destination, dispatching it to the entry registered for its class. */
internal typealias OverlayContentProvider = @Composable (OverlayDestination) -> Unit

internal fun Set<OverlayEntries>.toContentProvider(): OverlayContentProvider =
    OverlayEntriesBuilderImpl()
        .apply { forEach { entries -> with(entries) { register() } } }
        .build()

private class OverlayEntriesBuilderImpl : OverlayEntriesBuilder {

    private val renderers: MutableMap<KClass<*>, EntryRenderer<*>> = mutableMapOf()

    override fun <D : OverlayDestination> entry(destinationClass: KClass<D>, content: @Composable (D) -> Unit) {
        require(destinationClass !in renderers) { "$destinationClass is registered several times" }
        renderers[destinationClass] = EntryRenderer(destinationClass, content)
    }

    fun build(): OverlayContentProvider {
        val renderers = renderers.toMap()
        return { destination ->
            val renderer = checkNotNull(renderers[destination::class]) { "No OverlayEntries registers $destination" }
            renderer.Content(destination)
        }
    }
}

private class EntryRenderer<D : OverlayDestination>(
    private val destinationClass: KClass<D>,
    private val content: @Composable (D) -> Unit,
) {

    @Composable
    fun Content(destination: OverlayDestination) {
        content(destinationClass.java.cast(destination)!!)
    }
}
