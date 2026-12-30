package com.thesoftmax.aiclicker.core.database.di

import android.content.Context
import androidx.room.Room

import com.thesoftmax.aiclicker.core.database.ClickDatabase
import com.thesoftmax.aiclicker.core.database.backup.RoomSmartScenarioBackupCodec
import com.thesoftmax.aiclicker.core.database.datasource.RoomScenarioDataSource
import com.thesoftmax.aiclicker.core.database.migrations.Migration10to11
import com.thesoftmax.aiclicker.core.database.migrations.Migration12to13
import com.thesoftmax.aiclicker.core.database.migrations.Migration19to20
import com.thesoftmax.aiclicker.core.database.migrations.Migration21to22
import com.thesoftmax.aiclicker.core.database.migrations.Migration1to2
import com.thesoftmax.aiclicker.core.database.migrations.Migration23to24
import com.thesoftmax.aiclicker.core.database.migrations.Migration24to25
import com.thesoftmax.aiclicker.core.database.migrations.Migration25to26
import com.thesoftmax.aiclicker.core.database.migrations.Migration26to27
import com.thesoftmax.aiclicker.core.database.migrations.Migration27to28
import com.thesoftmax.aiclicker.core.database.migrations.Migration28to29
import com.thesoftmax.aiclicker.core.database.migrations.Migration2to3
import com.thesoftmax.aiclicker.core.database.migrations.Migration3to4
import com.thesoftmax.aiclicker.core.database.migrations.Migration4to5
import com.thesoftmax.aiclicker.core.database.migrations.Migration5to6
import com.thesoftmax.aiclicker.core.database.migrations.Migration6to7
import com.thesoftmax.aiclicker.core.database.migrations.Migration9to10
import com.thesoftmax.aiclicker.core.domain.SmartScenarioBackupCodec
import com.thesoftmax.aiclicker.core.domain.ScenarioDataSource

import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
internal object SmartDatabaseModule {
    @Provides
    @Singleton
    fun providesClickDatabase(
        @ApplicationContext context: Context,
    ): ClickDatabase =
        Room.databaseBuilder(
            context.applicationContext,
            ClickDatabase::class.java,
            "click_database"
        ).addMigrations(
            Migration1to2,
            Migration2to3,
            Migration3to4,
            Migration4to5,
            Migration5to6,
            Migration6to7,
            Migration9to10,
            Migration10to11,
            Migration12to13,
            Migration19to20,
            Migration21to22,
            Migration23to24,
            Migration24to25,
            Migration25to26(context.applicationContext),
            Migration26to27,
            Migration27to28,
            Migration28to29,
        ).build()

}

@Module
@InstallIn(SingletonComponent::class)
internal abstract class SmartDataSourceModule {

    @Binds
    abstract fun bindsScenarioDataSource(dataSource: RoomScenarioDataSource): ScenarioDataSource

    @Binds
    abstract fun bindsSmartScenarioBackupCodec(codec: RoomSmartScenarioBackupCodec): SmartScenarioBackupCodec
}
