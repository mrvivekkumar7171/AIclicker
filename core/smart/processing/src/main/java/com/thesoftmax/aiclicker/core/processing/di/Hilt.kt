package com.thesoftmax.aiclicker.core.processing.di

import com.thesoftmax.aiclicker.core.processing.domain.SmartProcessingRepository
import com.thesoftmax.aiclicker.core.processing.domain.SmartProcessingRepositoryImpl
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton


@Module
@InstallIn(SingletonComponent::class)
object ProcessingModule {

    @Provides
    @Singleton
    internal fun providesProcessingRepository(impl: SmartProcessingRepositoryImpl): SmartProcessingRepository =
        impl

}
