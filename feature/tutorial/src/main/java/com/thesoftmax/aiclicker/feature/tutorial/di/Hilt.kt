package com.thesoftmax.aiclicker.feature.tutorial.di

import com.thesoftmax.aiclicker.core.common.navigation.ScreenEntries
import com.thesoftmax.aiclicker.core.common.navigation.navigator.TutorialNavigator
import com.thesoftmax.aiclicker.core.common.overlays.navigation.OverlayEntries
import com.thesoftmax.aiclicker.feature.tutorial.navigation.TutorialNavigatorImpl
import com.thesoftmax.aiclicker.feature.tutorial.navigation.TutorialScreenEntries
import com.thesoftmax.aiclicker.feature.tutorial.ui.TutorialOverlayEntries

import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import dagger.multibindings.IntoSet
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
internal abstract class TutorialNavigationModule {

    @Binds
    @Singleton
    abstract fun bindTutorialNavigator(impl: TutorialNavigatorImpl): TutorialNavigator

    @Binds @IntoSet
    abstract fun bindsTutorialOverlayEntries(entries: TutorialOverlayEntries): OverlayEntries

    @Binds @IntoSet
    abstract fun bindsTutorialScreenEntries(entries: TutorialScreenEntries): ScreenEntries
}