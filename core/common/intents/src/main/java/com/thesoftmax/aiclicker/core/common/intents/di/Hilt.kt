package com.thesoftmax.aiclicker.core.common.intents.di

import com.thesoftmax.aiclicker.core.common.intents.AndroidIntentApiRepository
import com.thesoftmax.aiclicker.core.common.intents.application.AndroidApplicationsRepository
import com.thesoftmax.aiclicker.core.common.intents.internal.AndroidIntentApiRepositoryImpl
import com.thesoftmax.aiclicker.core.common.intents.internal.application.AndroidApplicationsRepositoryImpl
import com.thesoftmax.aiclicker.core.common.intents.internal.thirdparty.MacroDroidConnector
import com.thesoftmax.aiclicker.core.common.intents.internal.thirdparty.TaskerConnector
import com.thesoftmax.aiclicker.core.common.intents.internal.thirdparty.ThirdPartyRepositoryImpl
import com.thesoftmax.aiclicker.core.common.intents.thirdparty.ThirdPartyConnector
import com.thesoftmax.aiclicker.core.common.intents.thirdparty.ThirdPartyRepository

import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import dagger.multibindings.IntoSet

@Module
@InstallIn(SingletonComponent::class)
internal abstract class IntentsModule {

    @Binds
    abstract fun bindAndroidIntentApiRepository(impl: AndroidIntentApiRepositoryImpl): AndroidIntentApiRepository

    @Binds
    abstract fun bindAndroidApplicationsRepository(impl: AndroidApplicationsRepositoryImpl): AndroidApplicationsRepository

    @Binds
    abstract fun bindThirdPartyRepository(impl: ThirdPartyRepositoryImpl): ThirdPartyRepository

    @Binds
    @IntoSet
    abstract fun bindTaskerConnector(connector: TaskerConnector): ThirdPartyConnector

    @Binds
    @IntoSet
    abstract fun bindMacroDroidConnector(connector: MacroDroidConnector): ThirdPartyConnector
}
