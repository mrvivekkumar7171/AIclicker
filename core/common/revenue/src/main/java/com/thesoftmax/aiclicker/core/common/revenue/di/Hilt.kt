package com.thesoftmax.aiclicker.core.common.revenue.di

import com.thesoftmax.aiclicker.core.common.revenue.data.ads.sdk.GoogleAdsSdk
import com.thesoftmax.aiclicker.core.common.revenue.data.ads.sdk.IAdsSdk
import com.thesoftmax.aiclicker.core.common.revenue.data.billing.cache.PurchaseCache
import com.thesoftmax.aiclicker.core.common.revenue.data.billing.cache.PurchaseCacheDataSource
import com.thesoftmax.aiclicker.core.common.revenue.data.credits.CreditStorage
import com.thesoftmax.aiclicker.core.common.revenue.data.credits.EncryptedCreditDataSource
import com.thesoftmax.aiclicker.core.common.revenue.domain.IRevenueRepository
import com.thesoftmax.aiclicker.core.common.revenue.domain.RevenueRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object BillingHiltModule {

    @Provides
    @Singleton
    internal fun providesRevenueRepository(revenueRepository: RevenueRepository): IRevenueRepository =
        revenueRepository

    @Provides
    @Singleton
    internal fun providesAdsSdk(googleAdsSdk: GoogleAdsSdk): IAdsSdk =
        googleAdsSdk

    @Provides
    @Singleton
    internal fun providesPurchaseCache(purchaseCacheDataSource: PurchaseCacheDataSource): PurchaseCache =
        purchaseCacheDataSource

    @Provides
    @Singleton
    internal fun providesCreditStorage(encryptedCreditDataSource: EncryptedCreditDataSource): CreditStorage =
        encryptedCreditDataSource
}
