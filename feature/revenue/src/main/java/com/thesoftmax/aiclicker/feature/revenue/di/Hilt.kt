package com.thesoftmax.aiclicker.feature.revenue.di

import com.thesoftmax.aiclicker.core.common.navigation.ScreenEntries
import com.thesoftmax.aiclicker.core.common.navigation.navigator.RevenueNavigator
import com.thesoftmax.aiclicker.feature.revenue.navigation.RevenueNavigatorImpl
import com.thesoftmax.aiclicker.feature.revenue.navigation.RevenueScreenEntries
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import dagger.multibindings.IntoSet
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
internal abstract class RevenueNavigationModule {

    @Binds
    @Singleton
    abstract fun bindRevenueNavigator(impl: RevenueNavigatorImpl): RevenueNavigator

    @Binds
    @IntoSet
    abstract fun bindRevenueScreenEntries(entries: RevenueScreenEntries): ScreenEntries
}
