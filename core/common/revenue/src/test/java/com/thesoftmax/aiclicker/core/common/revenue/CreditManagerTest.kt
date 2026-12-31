package com.thesoftmax.aiclicker.core.common.revenue

import com.thesoftmax.aiclicker.core.common.revenue.config.AppConfig
import com.thesoftmax.aiclicker.core.common.revenue.data.credits.CreditManager
import com.thesoftmax.aiclicker.core.common.revenue.data.credits.CreditStorage
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

class CreditManagerTest {

    private class InMemoryCreditStorage : CreditStorage {
        var raw: String? = null
        override fun readRaw(): String? = raw
        override fun writeRaw(value: String) {
            raw = value
        }
    }

    private lateinit var storage: InMemoryCreditStorage
    private lateinit var manager: CreditManager
    private var fakeNowMs: Long = 1_700_000_000_000L

    @Before
    fun setUp() {
        storage = InMemoryCreditStorage()
        manager = CreditManager(storage)
        manager.currentTimeMs = { fakeNowMs }
        manager.refreshStatus()
    }

    @Test
    fun `earning credits increments available count with no expiry`() {
        val status = manager.recordRewardedAdEarned()
        assertEquals(1, status.availableCredits)
        assertNull(status.earliestExpiryMs)
        assertEquals(1, status.adsWatchedIn12h)
        assertFalse(status.isAdFreeActive)
    }

    @Test
    fun `activate ad free day consumes 2 oldest credits FIFO`() {
        val t1 = fakeNowMs
        manager.recordRewardedAdEarned()

        fakeNowMs = t1 + 60_000L
        val t2 = fakeNowMs
        manager.recordRewardedAdEarned()

        fakeNowMs = t2 + 60_000L
        val t3 = fakeNowMs
        manager.recordRewardedAdEarned()

        assertEquals(3, manager.creditStatus.value.availableCredits)
        assertNull(manager.creditStatus.value.earliestExpiryMs)

        val activated = manager.activateAdFreeDay()
        assertTrue(activated)

        val after = manager.creditStatus.value
        assertEquals(1, after.availableCredits)
        assertNull(after.earliestExpiryMs)
        assertTrue(after.isAdFreeActive)
        assertEquals(t3 + AppConfig.AD_FREE_PASS_DURATION_MS, after.adFreeUntilMs)
    }

    @Test
    fun `activate ad free day fails when fewer than 2 credits`() {
        manager.recordRewardedAdEarned()
        assertFalse(manager.activateAdFreeDay())
        assertEquals(1, manager.creditStatus.value.availableCredits)
        assertFalse(manager.creditStatus.value.isAdFreeActive)
    }

    @Test
    fun `credits never expire even after 30 days`() {
        val start = fakeNowMs
        manager.recordRewardedAdEarned()

        fakeNowMs = start + 2L * 24L * 60L * 60L * 1000L
        manager.recordRewardedAdEarned()

        fakeNowMs = start + 30L * 24L * 60L * 60L * 1000L
        val status = manager.refreshStatus()

        assertEquals(2, status.availableCredits)
        assertNull(status.earliestExpiryMs)
    }

    @Test
    fun `ad free pass expires at exact 24 hours`() {
        manager.recordRewardedAdEarned()
        fakeNowMs += AppConfig.AD_COOLDOWN_MS
        manager.recordRewardedAdEarned()

        val activatedAt = fakeNowMs
        assertTrue(manager.activateAdFreeDay())

        fakeNowMs = activatedAt + AppConfig.AD_FREE_PASS_DURATION_MS - 1L
        assertTrue(manager.refreshStatus().isAdFreeActive)

        fakeNowMs = activatedAt + AppConfig.AD_FREE_PASS_DURATION_MS
        assertFalse(manager.refreshStatus().isAdFreeActive)
    }

    @Test
    fun `max 4 rewarded ads per 12h rolling window and recovers after 12h`() {
        val firstAdTime = fakeNowMs
        repeat(AppConfig.MAX_ADS_PER_WINDOW) {
            assertTrue(manager.canWatchAd())
            manager.recordRewardedAdEarned()
            fakeNowMs += AppConfig.AD_COOLDOWN_MS
        }

        val cappedStatus = manager.refreshStatus()
        assertEquals(AppConfig.MAX_ADS_PER_WINDOW, cappedStatus.adsWatchedIn12h)
        assertFalse(cappedStatus.canWatchAd)
        assertNotNull(cappedStatus.windowResetAtMs)
        assertEquals(firstAdTime + AppConfig.AD_WINDOW_DURATION_MS, cappedStatus.windowResetAtMs)

        fakeNowMs = firstAdTime + AppConfig.AD_WINDOW_DURATION_MS - 1L
        assertFalse(manager.canWatchAd())

        fakeNowMs = firstAdTime + AppConfig.AD_WINDOW_DURATION_MS
        val recovered = manager.refreshStatus()
        assertEquals(3, recovered.adsWatchedIn12h)
        assertTrue(recovered.canWatchAd)
        assertNull(recovered.windowResetAtMs)
    }

    @Test
    fun `10 second cooldown is enforced between rewarded ads`() {
        manager.recordRewardedAdEarned()
        assertFalse(manager.canWatchAd())
        assertEquals(AppConfig.AD_COOLDOWN_MS, manager.creditStatus.value.cooldownRemainingMs)

        fakeNowMs += 9_999L
        assertFalse(manager.canWatchAd())
        assertEquals(1L, manager.creditStatus.value.cooldownRemainingMs)

        fakeNowMs += 1L
        assertTrue(manager.canWatchAd())
        assertEquals(0L, manager.creditStatus.value.cooldownRemainingMs)
    }

    @Test
    fun `auto activate for playback succeeds with 2 credits and fails with less`() {
        assertFalse(manager.consumeCreditsIfAvailableForPlayback())

        manager.recordRewardedAdEarned()
        assertFalse(manager.consumeCreditsIfAvailableForPlayback())

        fakeNowMs += AppConfig.AD_COOLDOWN_MS
        manager.recordRewardedAdEarned()
        assertTrue(manager.consumeCreditsIfAvailableForPlayback())
        assertTrue(manager.creditStatus.value.isAdFreeActive)
        assertEquals(0, manager.creditStatus.value.availableCredits)

        assertTrue(manager.consumeCreditsIfAvailableForPlayback())
    }
}
