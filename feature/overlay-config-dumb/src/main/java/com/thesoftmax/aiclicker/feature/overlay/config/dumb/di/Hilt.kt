package com.thesoftmax.aiclicker.feature.overlay.config.dumb.di

import com.thesoftmax.aiclicker.core.common.navigation.navigator.DumbConfigNavigator
import com.thesoftmax.aiclicker.core.common.overlays.navigation.OverlayEntries
import com.thesoftmax.aiclicker.feature.overlay.config.dumb.navigation.DumbConfigNavigatorImpl
import com.thesoftmax.aiclicker.feature.overlay.config.dumb.ui.DumbConfigOverlayEntries

import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import dagger.multibindings.IntoSet

import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
internal abstract class DumbConfigOverlaysModule {

    @Binds
    @Singleton
    abstract fun bindDumbConfigNavigator(impl: DumbConfigNavigatorImpl): DumbConfigNavigator

    @Binds @IntoSet
    abstract fun bindsDumbConfigOverlayEntries(entries: DumbConfigOverlayEntries): OverlayEntries
}
