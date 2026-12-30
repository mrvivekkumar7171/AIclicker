package com.thesoftmax.aiclicker.core.domain.di

import com.thesoftmax.aiclicker.core.bitmaps.BitmapRepository
import com.thesoftmax.aiclicker.core.domain.SmartRepository
import com.thesoftmax.aiclicker.core.domain.internal.Repository
import com.thesoftmax.aiclicker.core.domain.ScenarioDataSource

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object RepositoryHiltModule {

    @Provides
    @Singleton
    internal fun providesRepository(
        dataSource: ScenarioDataSource,
        bitmapManager: BitmapRepository,
    ): SmartRepository = Repository(dataSource, bitmapManager)
}
