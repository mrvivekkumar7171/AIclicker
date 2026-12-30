/*
 * Copyright (C) 2024 Kevin Buzeau
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with this program.  If not, see <http://www.gnu.org/licenses/>.
 */
package com.thesoftmax.aiclicker.core.common.revenue.di

import com.thesoftmax.aiclicker.core.common.revenue.data.ads.sdk.GoogleAdsSdk
import com.thesoftmax.aiclicker.core.common.revenue.data.ads.sdk.IAdsSdk
import com.thesoftmax.aiclicker.core.common.revenue.data.billing.cache.PurchaseCache
import com.thesoftmax.aiclicker.core.common.revenue.data.billing.cache.PurchaseCacheDataSource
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
}