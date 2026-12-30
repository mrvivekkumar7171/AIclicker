package com.thesoftmax.aiclicker.core.display.di

import com.thesoftmax.aiclicker.core.display.config.DisplayConfigManager
import com.thesoftmax.aiclicker.core.display.internal.config.DisplayConfigManagerImpl
import com.thesoftmax.aiclicker.core.display.internal.recorder.DisplayRecorderImpl
import com.thesoftmax.aiclicker.core.display.recorder.DisplayRecorder

import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
internal abstract class DisplayModule {

    @Binds
    abstract fun bindDisplayConfigManager(impl: DisplayConfigManagerImpl): DisplayConfigManager

    @Binds
    abstract fun bindDisplayRecorder(impl: DisplayRecorderImpl): DisplayRecorder
}