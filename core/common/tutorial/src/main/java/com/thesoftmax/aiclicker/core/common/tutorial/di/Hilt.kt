package com.thesoftmax.aiclicker.core.common.tutorial.di

import com.thesoftmax.aiclicker.core.common.tutorial.domain.MonitoredViewsManager
import com.thesoftmax.aiclicker.core.common.tutorial.domain.TutorialRepository
import com.thesoftmax.aiclicker.core.common.tutorial.internal.TutorialRepositoryImpl
import com.thesoftmax.aiclicker.core.common.tutorial.internal.monitoring.MonitoredViewsManagerImpl

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton


@Module
@InstallIn(SingletonComponent::class)
object SmartTutorialModule {

    @Provides
    @Singleton
    internal fun providesTutorialRepository(repository: TutorialRepositoryImpl): TutorialRepository =
        repository

    @Provides
    @Singleton
    internal fun providesMonitoredViewManager(impl: MonitoredViewsManagerImpl): MonitoredViewsManager =
        impl
}
