package com.thesoftmax.aiclicker.core.common.revenue.data.billing

import android.os.Build

import com.thesoftmax.aiclicker.core.common.revenue.data.billing.sdk.InAppProduct

import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.TestScope
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

/** Tests for the [ProductDetailsManager]. */
@RunWith(RobolectricTestRunner::class)
@Config(sdk = [Build.VERSION_CODES.Q])
class ProductDetailsManagerTests {

    private var queryCount = 0
    private var querySuccess = true

    private suspend fun query(): Pair<Boolean, InAppProduct?> {
        queryCount++
        delay(QUERY_DURATION_MS)
        return if (querySuccess) true to InAppProduct.Debug() else false to null
    }

    private fun TestScope.subscribe(manager: ProductDetailsManager): Job =
        launch { manager.productDetails.collect { } }

    @Test
    fun `start monitoring with a subscriber queries once`() = runTest {
        val manager = ProductDetailsManager(StandardTestDispatcher(testScheduler))
        val subscriber = subscribe(manager)
        advanceUntilIdle()

        launch { manager.startMonitoring(::query) }
        advanceUntilIdle()

        assertEquals(1, queryCount)
        subscriber.cancel()
    }

    @Test
    fun `new subscriber after a successful query does not query again`() = runTest {
        val manager = ProductDetailsManager(StandardTestDispatcher(testScheduler))
        launch { manager.startMonitoring(::query) }
        advanceUntilIdle()

        val subscriber = subscribe(manager)
        advanceUntilIdle()

        assertEquals(1, queryCount)
        subscriber.cancel()
    }

    @Test
    fun `new subscriber after a failed query queries again`() = runTest {
        querySuccess = false
        val manager = ProductDetailsManager(StandardTestDispatcher(testScheduler))
        launch { manager.startMonitoring(::query) }
        advanceUntilIdle()

        val subscriber = subscribe(manager)
        advanceUntilIdle()

        assertEquals(2, queryCount)
        subscriber.cancel()
    }
}

private const val QUERY_DURATION_MS = 100L
