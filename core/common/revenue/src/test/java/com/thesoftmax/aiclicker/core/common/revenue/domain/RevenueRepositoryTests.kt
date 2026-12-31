package com.thesoftmax.aiclicker.core.common.revenue.domain

import android.app.Activity
import android.content.Context
import android.os.Build

import com.thesoftmax.aiclicker.core.common.quality.domain.Quality
import com.thesoftmax.aiclicker.core.common.quality.domain.QualityRepository
import com.thesoftmax.aiclicker.core.common.revenue.domain.model.UserBillingState
import com.thesoftmax.aiclicker.core.common.revenue.data.InstallSourceDataSource
import com.thesoftmax.aiclicker.core.common.revenue.data.UserConsentDataSource
import com.thesoftmax.aiclicker.core.common.revenue.data.ads.RewardedAdsDataSource
import com.thesoftmax.aiclicker.core.common.revenue.domain.model.RemoteAdState
import com.thesoftmax.aiclicker.core.common.revenue.data.billing.BillingDataSource
import com.thesoftmax.aiclicker.core.common.revenue.data.billing.InAppPurchaseState
import com.thesoftmax.aiclicker.core.common.revenue.data.billing.MISSING_PURCHASE_GRACE_MS
import com.thesoftmax.aiclicker.core.common.revenue.data.billing.PurchaseDetails
import com.thesoftmax.aiclicker.core.common.revenue.data.billing.cache.RevokedPurchase
import com.thesoftmax.aiclicker.core.common.revenue.data.billing.issue.BillingIssueReporter
import com.thesoftmax.aiclicker.core.common.revenue.data.billing.sdk.InAppProduct
import com.thesoftmax.aiclicker.core.common.revenue.data.credits.CreditManager
import com.thesoftmax.aiclicker.core.common.revenue.data.credits.CreditStorage
import com.thesoftmax.aiclicker.core.common.revenue.domain.model.AdState
import com.thesoftmax.aiclicker.core.common.revenue.domain.model.ProDiagnostics
import com.thesoftmax.aiclicker.core.common.revenue.domain.model.ProPurchase
import com.thesoftmax.aiclicker.core.common.revenue.domain.model.ProStatus
import com.thesoftmax.aiclicker.core.common.revenue.domain.model.PurchaseState


import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.awaitCancellation
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.currentTime
import kotlinx.coroutines.test.runCurrent
import kotlinx.coroutines.test.runTest
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue

import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.mockito.Mock
import org.mockito.Mockito
import org.mockito.MockitoAnnotations
import org.mockito.kotlin.doSuspendableAnswer
import org.mockito.kotlin.never
import org.mockito.kotlin.times
import org.mockito.kotlin.verify
import org.mockito.kotlin.verifyBlocking
import org.mockito.kotlin.whenever
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config


/** Tests for the [RevenueRepository]. */
@ExperimentalCoroutinesApi
@RunWith(RobolectricTestRunner::class)
@Config(sdk = [Build.VERSION_CODES.Q])
class RevenueRepositoryTests {

    private val testDispatcher = StandardTestDispatcher()

    @Mock private lateinit var mockContext: Context
    @Mock private lateinit var mockActivity: Activity
    @Mock private lateinit var mockBillingDataSource: BillingDataSource
    @Mock private lateinit var mockUserConsentDataSource: UserConsentDataSource
    @Mock private lateinit var mockAdsDataSource: RewardedAdsDataSource
    @Mock private lateinit var mockQualityRepository: QualityRepository
    @Mock private lateinit var mockInstallSourceDataSource: InstallSourceDataSource
    @Mock private lateinit var mockBillingIssueReporter: BillingIssueReporter

    private val userConsent = MutableStateFlow(false)
    private val adState: MutableStateFlow<RemoteAdState> = MutableStateFlow(RemoteAdState.SdkNotInitialized)
    private val rewardEarned = MutableSharedFlow<Unit>(extraBufferCapacity = 1)
    private val purchaseState = MutableStateFlow(InAppPurchaseState.NOT_PURCHASED)
    private val product = MutableStateFlow<InAppProduct?>(null)
    private val purchaseDetails = MutableStateFlow(PurchaseDetails())
    private val quality: MutableStateFlow<Quality> = MutableStateFlow(Quality.High)
    private val plans = MutableStateFlow<List<com.thesoftmax.aiclicker.core.common.revenue.domain.model.SubscriptionPlan>>(emptyList())
    private lateinit var creditManager: CreditManager

    private lateinit var testedBillingRepository: RevenueRepository

    @Before
    fun setUp() {
        MockitoAnnotations.openMocks(this)

        creditManager = CreditManager(object : CreditStorage {
            private var raw: String? = null
            override fun readRaw(): String? = raw
            override fun writeRaw(value: String) {
                raw = value
            }
        })

        Mockito.`when`(mockUserConsentDataSource.isUserConsentingForAds).thenReturn(userConsent)
        Mockito.`when`(mockAdsDataSource.remoteAdState).thenReturn(adState)
        Mockito.`when`(mockAdsDataSource.rewardEarned).thenReturn(rewardEarned)
        Mockito.`when`(mockBillingDataSource.purchaseState).thenReturn(purchaseState)
        Mockito.`when`(mockBillingDataSource.product).thenReturn(product)
        Mockito.`when`(mockBillingDataSource.plans).thenReturn(plans)
        Mockito.`when`(mockQualityRepository.quality).thenReturn(quality)
        Mockito.`when`(mockBillingDataSource.purchaseDetails).thenReturn(purchaseDetails)
        Mockito.`when`(mockInstallSourceDataSource.isInstalledFromPlay).thenReturn(true)

        testedBillingRepository = RevenueRepository(
            mockContext,
            testDispatcher,
            mockUserConsentDataSource,
            mockAdsDataSource,
            mockBillingDataSource,
            mockInstallSourceDataSource,
            mockBillingIssueReporter,
            creditManager,
            mockQualityRepository,
        )
    }

    @After
    fun tearDown() {
        userConsent.value = false
        adState.value = RemoteAdState.SdkNotInitialized
        product.value = null
        purchaseState.value = InAppPurchaseState.NOT_PURCHASED
        purchaseDetails.value = PurchaseDetails()
        quality.value = Quality.High
    }

    @Test
    fun `initial states`() {
        testedBillingRepository.assertStates(
            ad = AdState.NOT_INITIALIZED,
            purchase = PurchaseState.CANNOT_PURCHASE,
            billing = UserBillingState.AD_REQUESTED,
        )
    }

    @Test
    fun `can purchase`() {
        product.value = InAppProduct.Debug()
        purchaseState.value = InAppPurchaseState.NOT_PURCHASED

        testedBillingRepository.assertStates(
            ad = AdState.NOT_INITIALIZED,
            purchase = PurchaseState.NOT_PURCHASED,
            billing = UserBillingState.AD_REQUESTED,
        )
    }

    @Test
    fun `purchased product`() {
        purchaseState.value = InAppPurchaseState.PURCHASED_AND_ACKNOWLEDGED

        testedBillingRepository.assertStates(
            ad = AdState.NOT_INITIALIZED,
            purchase = PurchaseState.PURCHASED,
            billing = UserBillingState.PURCHASED,
        )
    }

    @Test
    fun `playStore billing in progress`() {
        purchaseState.value = InAppPurchaseState.PENDING

        testedBillingRepository.assertStates(
            ad = AdState.NOT_INITIALIZED,
            purchase = PurchaseState.PENDING,
            billing = UserBillingState.AD_REQUESTED,
        )
    }

    @Test
    fun `quality not high`() {
        quality.value = Quality.Crashed
        testedBillingRepository.assertStates(
            ad = AdState.NOT_INITIALIZED,
            purchase = PurchaseState.CANNOT_PURCHASE,
            billing = UserBillingState.EXEMPTED,
        )
    }

    @Test
    fun `load ad if needed loads when quality not high and not purchased`() {
        quality.value = Quality.Crashed
        purchaseState.value = InAppPurchaseState.NOT_PURCHASED
        testDispatcher.scheduler.advanceUntilIdle()

        testedBillingRepository.loadAdIfNeeded(mockContext)

        verify(mockAdsDataSource, times(1)).loadAd(mockContext)
    }

    @Test
    fun `load ad if needed skips when purchased`() {
        purchaseState.value = InAppPurchaseState.PURCHASED_AND_ACKNOWLEDGED
        testDispatcher.scheduler.advanceUntilIdle()

        testedBillingRepository.loadAdIfNeeded(mockContext)

        verify(mockAdsDataSource, never()).loadAd(mockContext)
    }

    @Test
    fun `ads initialization should not happen without user consent`() {
        verify(mockAdsDataSource, never()).initialize(mockContext)
    }

    @Test
    fun `ads initialization on user consent`() {
        adState.value = RemoteAdState.SdkNotInitialized
        userConsent.value = true
        testDispatcher.scheduler.advanceUntilIdle()

        verify(mockAdsDataSource, times(1)).initialize(mockContext)
    }

    @Test
    fun `ads initialization not twice`() {
        userConsent.value = true
        adState.value = RemoteAdState.Initialized
        testDispatcher.scheduler.advanceUntilIdle()

        verify(mockAdsDataSource, never()).initialize(mockContext)
    }

    @Test
    fun `single reward earned records credit keeps ad requested and resets ads immediately`() {
        var fakeNow = 1_700_000_000_000L
        creditManager.currentTimeMs = { fakeNow }
        creditManager.refreshStatus()
        testDispatcher.scheduler.advanceUntilIdle()

        userConsent.value = true
        adState.value = RemoteAdState.Shown
        rewardEarned.tryEmit(Unit)
        testDispatcher.scheduler.advanceUntilIdle()

        assertEquals(1, testedBillingRepository.creditStatus.value.availableCredits)
        assertEquals(UserBillingState.AD_REQUESTED, testedBillingRepository.userBillingState.value)
        verify(mockAdsDataSource, times(1)).reset()
    }

    @Test
    fun `activating 2 credits switches user billing state to ad watched`() {
        var fakeNow = 1_700_000_000_000L
        creditManager.currentTimeMs = { fakeNow }
        creditManager.refreshStatus()
        testDispatcher.scheduler.advanceUntilIdle()

        rewardEarned.tryEmit(Unit)
        testDispatcher.scheduler.advanceUntilIdle()
        fakeNow += 10_000L
        rewardEarned.tryEmit(Unit)
        testDispatcher.scheduler.advanceUntilIdle()

        assertEquals(2, testedBillingRepository.creditStatus.value.availableCredits)
        assertEquals(UserBillingState.AD_REQUESTED, testedBillingRepository.userBillingState.value)

        assertTrue(testedBillingRepository.activateAdFreeDay())
        testDispatcher.scheduler.advanceUntilIdle()

        assertEquals(0, testedBillingRepository.creditStatus.value.availableCredits)
        assertTrue(testedBillingRepository.creditStatus.value.isAdFreeActive)
        assertEquals(UserBillingState.AD_WATCHED, testedBillingRepository.userBillingState.value)
    }

    @Test
    fun `play store billing ui flow when not purchased`() {
        product.value = InAppProduct.Debug()
        purchaseState.value = InAppPurchaseState.NOT_PURCHASED
        testDispatcher.scheduler.advanceUntilIdle()

        testedBillingRepository.startPlayStoreBillingUiFlow(mockActivity)

        verify(mockBillingDataSource, times(1)).launchBillingFlow(mockActivity)
    }

    @Test
    fun `play store billing ui flow when already purchased`() {
        product.value = InAppProduct.Debug()
        purchaseState.value = InAppPurchaseState.PURCHASED_AND_ACKNOWLEDGED
        testDispatcher.scheduler.advanceUntilIdle()

        testedBillingRepository.startPlayStoreBillingUiFlow(mockActivity)

        verify(mockBillingDataSource, never()).launchBillingFlow(mockActivity)
    }

    @Test
    fun `play store billing ui flow when product is unavailable`() {
        purchaseState.value = InAppPurchaseState.NOT_PURCHASED
        testDispatcher.scheduler.advanceUntilIdle()

        testedBillingRepository.startPlayStoreBillingUiFlow(mockActivity)

        verify(mockBillingDataSource, never()).launchBillingFlow(mockActivity)
    }

    @Test
    fun `paywall finished notification`() = runTest(testDispatcher) {
        var paywallFinishedCount = 0
        backgroundScope.launch { testedBillingRepository.paywallFinished.collect { paywallFinishedCount++ } }
        runCurrent()

        testedBillingRepository.notifyPaywallFinished()
        runCurrent()

        assertEquals(1, paywallFinishedCount)
    }

    @Test
    fun `trial request`() {
        testedBillingRepository.requestTrial()

        testedBillingRepository.assertStates(
            ad = AdState.NOT_INITIALIZED,
            purchase = PurchaseState.CANNOT_PURCHASE,
            billing = UserBillingState.TRIAL,
        )
    }

    @Test
    fun `trial consume`() {
        testedBillingRepository.requestTrial()
        testDispatcher.scheduler.advanceUntilIdle()

        testedBillingRepository.consumeTrial()
        testDispatcher.scheduler.advanceUntilIdle()

        testedBillingRepository.assertStates(
            ad = AdState.NOT_INITIALIZED,
            purchase = PurchaseState.CANNOT_PURCHASE,
            billing = UserBillingState.AD_REQUESTED,
        )
    }

    @Test
    fun `refresh unsettled purchases waits for the purchase to be granted`() = runTest(testDispatcher) {
        purchaseState.value = InAppPurchaseState.PURCHASED_AND_ACKNOWLEDGED

        testedBillingRepository.refreshUnsettledPurchases()

        verifyBlocking(mockBillingDataSource) { refreshUnsettledPurchases() }
        assertEquals(UserBillingState.PURCHASED, testedBillingRepository.userBillingState.value)
    }

    @Test
    fun `refresh unsettled purchases does not wait when not purchased`() = runTest(testDispatcher) {
        testedBillingRepository.refreshUnsettledPurchases()

        assertEquals(0L, currentTime)
    }

    @Test
    fun `refresh unsettled purchases gives up when google play does not answer`() = runTest(testDispatcher) {
        whenever { mockBillingDataSource.refreshUnsettledPurchases() } doSuspendableAnswer { awaitCancellation() }

        testedBillingRepository.refreshUnsettledPurchases()

        assertEquals(UNSETTLED_PURCHASES_REFRESH_TIMEOUT.inWholeMilliseconds, currentTime)
        assertEquals(UserBillingState.AD_REQUESTED, testedBillingRepository.userBillingState.value)
    }

    @Test
    fun `pro status is billing unavailable while verifying`() {
        assertProStatus(ProStatus.BillingUnavailable(isVerifying = true))
    }

    @Test
    fun `pro status stops verifying when the purchases query failed`() {
        purchaseDetails.value = PurchaseDetails(isQueryFailing = true)

        assertProStatus(ProStatus.BillingUnavailable(isVerifying = false))
    }

    @Test
    fun `pro status is billing unavailable when play answered without product`() {
        purchaseDetails.value = PurchaseDetails(isSettled = true)

        assertProStatus(ProStatus.BillingUnavailable(isVerifying = false))
    }

    @Test
    fun `pro status is verified`() {
        purchaseDetails.value = PurchaseDetails(
            state = InAppPurchaseState.PURCHASED_AND_ACKNOWLEDGED,
            isSettled = true,
            purchase = TEST_PURCHASE,
        )

        assertProStatus(ProStatus.Verified(TEST_PURCHASE))
    }

    @Test
    fun `pro status is cached until play answers`() {
        purchaseDetails.value = PurchaseDetails(
            state = InAppPurchaseState.PURCHASED_AND_ACKNOWLEDGED,
            purchase = TEST_PURCHASE,
            lastVerifiedMs = 10L,
        )

        assertProStatus(ProStatus.Cached(TEST_PURCHASE, lastVerifiedMs = 10L))
    }

    @Test
    fun `pro status is grace period when purchase is missing`() {
        Mockito.`when`(mockInstallSourceDataSource.isInstalledFromPlay).thenReturn(false)
        purchaseDetails.value = PurchaseDetails(
            state = InAppPurchaseState.PURCHASED_AND_ACKNOWLEDGED,
            isSettled = true,
            purchase = TEST_PURCHASE,
            lastVerifiedMs = 10L,
            missingSinceMs = 100L,
        )

        assertProStatus(
            ProStatus.GracePeriod(
                purchase = TEST_PURCHASE,
                lastVerifiedMs = 10L,
                missingSinceMs = 100L,
                graceEndMs = 100L + MISSING_PURCHASE_GRACE_MS,
                isInstalledFromPlay = false,
            )
        )
    }

    @Test
    fun `pro status is revoked when a tombstone exists`() {
        product.value = InAppProduct.Debug()
        purchaseDetails.value = PurchaseDetails(isSettled = true, revoked = RevokedPurchase(TEST_PURCHASE, 500L))

        assertProStatus(
            ProStatus.Revoked(TEST_PURCHASE, revokedAtMs = 500L, price = "4.99€", isInstalledFromPlay = true)
        )
    }

    @Test
    fun `pro status is payment pending`() {
        purchaseDetails.value = PurchaseDetails(state = InAppPurchaseState.PENDING, isSettled = true)

        assertProStatus(ProStatus.PaymentPending)
    }

    @Test
    fun `pro status is finalizing when not acknowledged`() {
        purchaseDetails.value = PurchaseDetails(
            state = InAppPurchaseState.PURCHASED,
            purchase = TEST_PURCHASE,
            isAcknowledgeFailing = true,
        )

        assertProStatus(ProStatus.Finalizing(TEST_PURCHASE, isAcknowledgeFailing = true))
    }

    @Test
    fun `pro status is owned not delivered`() {
        product.value = InAppProduct.Debug()
        purchaseDetails.value = PurchaseDetails(
            isSettled = true,
            isOwnedPurchaseNotFound = true,
            revoked = RevokedPurchase(TEST_PURCHASE, 500L),
        )

        assertProStatus(ProStatus.OwnedNotDelivered(isInstalledFromPlay = true))
    }

    @Test
    fun `pro status is error`() {
        purchaseDetails.value = PurchaseDetails(state = InAppPurchaseState.ERROR, isSettled = true)

        assertProStatus(ProStatus.Error)
    }

    @Test
    fun `pro status is not purchased`() {
        product.value = InAppProduct.Debug()
        purchaseDetails.value = PurchaseDetails(isSettled = true)

        assertProStatus(ProStatus.NotPurchased("4.99€"))
    }

    @Test
    fun `pro status ignores trial and exempted device`() {
        product.value = InAppProduct.Debug()
        quality.value = Quality.Crashed
        purchaseDetails.value = PurchaseDetails(isSettled = true)
        testedBillingRepository.requestTrial()

        assertProStatus(ProStatus.NotPurchased("4.99€"))
    }

    @Test
    fun `check purchases again returns play answer`() = runTest(testDispatcher) {
        whenever { mockBillingDataSource.checkPurchases() } doSuspendableAnswer { true }

        assertTrue(testedBillingRepository.checkPurchasesAgain())
    }

    @Test
    fun `check purchases again gives up when google play does not answer`() = runTest(testDispatcher) {
        whenever { mockBillingDataSource.checkPurchases() } doSuspendableAnswer { awaitCancellation() }

        assertFalse(testedBillingRepository.checkPurchasesAgain())
        assertEquals(CHECK_PURCHASES_AGAIN_TIMEOUT.inWholeMilliseconds, currentTime)
    }

    @Test
    fun `pro diagnostics during grace period`() {
        Mockito.`when`(mockBillingIssueReporter.lastIssueKey).thenReturn("CACHED_PURCHASE_MISSING/null")
        Mockito.`when`(mockInstallSourceDataSource.installerPackageName).thenReturn("com.android.vending")
        purchaseDetails.value = PurchaseDetails(
            state = InAppPurchaseState.PURCHASED_AND_ACKNOWLEDGED,
            isSettled = true,
            purchase = TEST_PURCHASE,
            lastVerifiedMs = 10L,
            missingSinceMs = 100L,
        )
        testDispatcher.scheduler.advanceUntilIdle()

        assertEquals(
            ProDiagnostics(
                status = "GRACE_PERIOD",
                orderId = TEST_PURCHASE.orderId,
                purchaseTimeMs = TEST_PURCHASE.purchaseTimeMs,
                lastVerifiedMs = 10L,
                missingSinceMs = 100L,
                revokedAtMs = null,
                lastBillingIssue = "CACHED_PURCHASE_MISSING/null",
                installerPackageName = "com.android.vending",
            ),
            testedBillingRepository.getProDiagnostics(),
        )
    }

    private fun assertProStatus(expected: ProStatus) {
        testDispatcher.scheduler.advanceUntilIdle()
        assertEquals(expected, testedBillingRepository.proStatus.value)
    }

    private fun RevenueRepository.assertStates(ad: AdState, purchase: PurchaseState, billing: UserBillingState) {
        testDispatcher.scheduler.advanceUntilIdle()

        assertEquals(ad, adsState.value)
        assertEquals(purchase, purchaseState.value)
        assertEquals(billing, userBillingState.value)
    }
}

private val TEST_PURCHASE = ProPurchase(orderId = "GPA.0000", purchaseTimeMs = 1L)
