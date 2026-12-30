package com.thesoftmax.aiclicker.feature.overlay.config.smart.di

import com.thesoftmax.aiclicker.core.common.navigation.navigator.SmartConfigNavigator
import com.thesoftmax.aiclicker.core.common.overlays.navigation.OverlayEntries
import com.thesoftmax.aiclicker.feature.overlay.config.smart.navigation.SmartConfigNavigatorImpl
import com.thesoftmax.aiclicker.feature.overlay.config.smart.ui.SmartConfigOverlayEntries

import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import dagger.multibindings.IntoSet

import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
internal abstract class SmartConfigOverlaysModule {

    @Binds
    @Singleton
    abstract fun bindSmartConfigNavigator(impl: SmartConfigNavigatorImpl): SmartConfigNavigator

    @Binds @IntoSet
    abstract fun bindsSmartConfigOverlayEntries(entries: SmartConfigOverlayEntries): OverlayEntries
}
