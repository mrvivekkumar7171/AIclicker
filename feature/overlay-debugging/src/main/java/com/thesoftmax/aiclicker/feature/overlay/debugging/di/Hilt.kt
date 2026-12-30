package com.thesoftmax.aiclicker.feature.overlay.debugging.di

import com.thesoftmax.aiclicker.core.common.navigation.navigator.DebuggingNavigator
import com.thesoftmax.aiclicker.core.common.overlays.navigation.OverlayEntries
import com.thesoftmax.aiclicker.feature.overlay.debugging.navigation.DebuggingNavigatorImpl
import com.thesoftmax.aiclicker.feature.overlay.debugging.ui.SmartDebuggingOverlayEntries
import dagger.Binds
import dagger.Module

import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import dagger.multibindings.IntoSet
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
internal abstract class DebuggingNavigationModule {

    @Binds
    @Singleton
    abstract fun bindDebuggingNavigator(impl: DebuggingNavigatorImpl): DebuggingNavigator

    @Binds @IntoSet
    abstract fun bindsSmartDebuggingOverlayEntries(entries: SmartDebuggingOverlayEntries): OverlayEntries
}