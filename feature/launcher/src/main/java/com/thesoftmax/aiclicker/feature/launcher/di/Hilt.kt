package com.thesoftmax.aiclicker.feature.launcher.di

import com.thesoftmax.aiclicker.core.common.navigation.navigator.ScenarioPickerNavigator
import com.thesoftmax.aiclicker.core.common.overlays.navigation.OverlayEntries
import com.thesoftmax.aiclicker.feature.launcher.navigation.ScenarioPickerNavigatorImpl
import com.thesoftmax.aiclicker.feature.launcher.ui.overlay.LauncherOverlayEntries

import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import dagger.multibindings.IntoSet

import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
internal abstract class LauncherOverlaysModule {

    @Binds
    @Singleton
    abstract fun bindScenarioPickerNavigator(impl: ScenarioPickerNavigatorImpl): ScenarioPickerNavigator

    @Binds @IntoSet
    abstract fun bindsLauncherOverlayEntries(entries: LauncherOverlayEntries): OverlayEntries
}
