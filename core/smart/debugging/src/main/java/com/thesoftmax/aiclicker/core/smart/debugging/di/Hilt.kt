package com.thesoftmax.aiclicker.core.smart.debugging.di

import com.thesoftmax.aiclicker.core.processing.domain.SmartProcessingListener
import com.thesoftmax.aiclicker.core.smart.debugging.domain.DebuggingRepository
import com.thesoftmax.aiclicker.core.smart.debugging.domain.DebuggingRepositoryImpl
import com.thesoftmax.aiclicker.core.smart.debugging.engine.DebugEngine
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton


@Module
@InstallIn(SingletonComponent::class)
object SmartDebuggingModule {

    @Provides
    @Singleton
    internal fun providesDebuggingRepository(debuggingRepositoryImpl: DebuggingRepositoryImpl): DebuggingRepository =
        debuggingRepositoryImpl

    @Provides
    @Singleton
    internal fun providesDebuggingListener(debugEngine: DebugEngine): SmartProcessingListener =
        debugEngine
}
