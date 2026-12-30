package com.thesoftmax.aiclicker.feature.qstile.di

import com.thesoftmax.aiclicker.core.common.navigation.navigator.QSTileNavigator
import com.thesoftmax.aiclicker.core.common.navigation.ScreenEntries
import com.thesoftmax.aiclicker.feature.qstile.navigation.QSTileNavigatorImpl
import com.thesoftmax.aiclicker.feature.qstile.navigation.ScenarioTileScreenEntries

import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import dagger.multibindings.IntoSet

import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
internal abstract class QSTileNavigationModule {

    @Binds
    @Singleton
    abstract fun bindQSTileNavigator(impl: QSTileNavigatorImpl): QSTileNavigator

    @Binds
    @IntoSet
    abstract fun bindsScenarioTileScreenEntries(entries: ScenarioTileScreenEntries): ScreenEntries
}
