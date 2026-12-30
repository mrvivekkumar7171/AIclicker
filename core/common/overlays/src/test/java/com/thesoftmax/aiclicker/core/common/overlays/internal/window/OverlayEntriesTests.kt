package com.thesoftmax.aiclicker.core.common.overlays.internal.window

import com.thesoftmax.aiclicker.core.common.overlays.navigation.DialogDestination
import com.thesoftmax.aiclicker.core.common.overlays.navigation.MenuDestination
import com.thesoftmax.aiclicker.core.common.overlays.navigation.OverlayEntries
import com.thesoftmax.aiclicker.core.common.overlays.navigation.OverlayEntriesBuilder
import com.thesoftmax.aiclicker.core.common.overlays.navigation.entry

import org.junit.Test

class OverlayEntriesTests {

    private data object MainMenu : MenuDestination { override val menuPositionKey: String = "MainMenu" }
    private data object EventDialog : DialogDestination

    private class TestEntries(private val register: OverlayEntriesBuilder.() -> Unit) : OverlayEntries {
        override fun OverlayEntriesBuilder.register() = register(this)
    }

    @Test
    fun `entries of several modules are merged`() {
        setOf(
            TestEntries { entry<MainMenu> { } },
            TestEntries { entry<EventDialog> { } },
        ).toContentProvider()
    }

    @Test(expected = IllegalArgumentException::class)
    fun `destination registered twice in a module`() {
        setOf(
            TestEntries {
                entry<MainMenu> { }
                entry<MainMenu> { }
            },
        ).toContentProvider()
    }

    @Test(expected = IllegalArgumentException::class)
    fun `destination registered by two modules`() {
        setOf(
            TestEntries { entry<MainMenu> { } },
            TestEntries { entry<MainMenu> { } },
        ).toContentProvider()
    }
}
