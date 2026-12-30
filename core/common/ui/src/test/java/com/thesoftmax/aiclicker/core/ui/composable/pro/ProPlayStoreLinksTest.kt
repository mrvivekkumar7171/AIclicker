package com.thesoftmax.aiclicker.core.ui.composable.pro

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class ProPlayStoreLinksTest {

    @Test
    fun `default browser is used`() {
        assertEquals(
            FIREFOX,
            pickWebBrowserPackage(defaultPackage = FIREFOX, candidatePackages = listOf(CHROME, FIREFOX)),
        )
    }

    @Test
    fun `first browser without default one`() {
        assertEquals(
            CHROME,
            pickWebBrowserPackage(defaultPackage = RESOLVER, candidatePackages = listOf(PLAY_STORE, CHROME, FIREFOX)),
        )
        assertEquals(CHROME, pickWebBrowserPackage(defaultPackage = null, candidatePackages = listOf(CHROME)))
    }

    @Test
    fun `play store is never used`() {
        assertEquals(
            CHROME,
            pickWebBrowserPackage(defaultPackage = PLAY_STORE, candidatePackages = listOf(PLAY_STORE, CHROME)),
        )
        assertNull(pickWebBrowserPackage(defaultPackage = PLAY_STORE, candidatePackages = listOf(PLAY_STORE)))
    }

    @Test
    fun `no browser`() {
        assertNull(pickWebBrowserPackage(defaultPackage = RESOLVER, candidatePackages = emptyList()))
    }
}

private const val CHROME = "com.android.chrome"
private const val FIREFOX = "org.mozilla.firefox"
private const val PLAY_STORE = "com.android.vending"
private const val RESOLVER = "android"
