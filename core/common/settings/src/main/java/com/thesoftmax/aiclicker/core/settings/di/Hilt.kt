package com.thesoftmax.aiclicker.core.settings.di

import com.thesoftmax.aiclicker.core.base.di.Dispatcher
import com.thesoftmax.aiclicker.core.base.di.HiltCoroutineDispatchers.IO
import com.thesoftmax.aiclicker.core.settings.engine.data.ScenarioSortSettingsDataSource
import com.thesoftmax.aiclicker.core.settings.engine.data.SettingsDataSource
import com.thesoftmax.aiclicker.core.settings.domain.SettingsRepository
import com.thesoftmax.aiclicker.core.settings.engine.SettingsRepositoryImpl

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import kotlinx.coroutines.CoroutineDispatcher
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object SettingsHiltModule {

    @Provides
    @Singleton
    internal fun providesSettingsRepository(
        @Dispatcher(IO) ioDispatcher: CoroutineDispatcher,
        dataSource: SettingsDataSource,
        scenarioSortSettingsDatasource: ScenarioSortSettingsDataSource,
    ): SettingsRepository =
        SettingsRepositoryImpl(ioDispatcher, dataSource, scenarioSortSettingsDatasource)
}