package com.thesoftmax.aiclicker.core.common.actions.di

import com.thesoftmax.aiclicker.core.common.actions.AndroidActionExecutor
import com.thesoftmax.aiclicker.core.common.actions.internal.AndroidActionExecutorImpl

import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
internal abstract class ActionsModule {

    @Binds
    abstract fun bindAndroidActionExecutor(impl: AndroidActionExecutorImpl): AndroidActionExecutor
}
