package com.thesoftmax.aiclicker.core.database

import androidx.room.AutoMigration
import androidx.room.Database

import com.thesoftmax.aiclicker.core.database.entity.ActionEntity
import com.thesoftmax.aiclicker.core.database.entity.ConditionEntity
import com.thesoftmax.aiclicker.core.database.entity.CountersEntity
import com.thesoftmax.aiclicker.core.database.entity.EventEntity
import com.thesoftmax.aiclicker.core.database.entity.EventGroupEntity
import com.thesoftmax.aiclicker.core.database.entity.EventToggleEntity
import com.thesoftmax.aiclicker.core.database.entity.GestureFingerEntity
import com.thesoftmax.aiclicker.core.database.entity.GestureFingerMotionEntity
import com.thesoftmax.aiclicker.core.database.entity.IntentExtraEntity
import com.thesoftmax.aiclicker.core.database.entity.ScenarioEntity
import com.thesoftmax.aiclicker.core.database.entity.ScenarioStatsEntity
import com.thesoftmax.aiclicker.core.database.migrations.*

import javax.inject.Singleton

@Singleton
@Database(
    entities = [
        ActionEntity::class,
        EventEntity::class,
        EventGroupEntity::class,
        ScenarioEntity::class,
        ConditionEntity::class,
        IntentExtraEntity::class,
        EventToggleEntity::class,
        ScenarioStatsEntity::class,
        CountersEntity::class,
        GestureFingerEntity::class,
        GestureFingerMotionEntity::class,
    ],
    version = DATABASE_VERSION,
    exportSchema = true,
    autoMigrations = [
        AutoMigration (from = 7, to = 8),
        AutoMigration (from = 8, to = 9, spec = Migration8to9::class),
        AutoMigration (from = 11, to = 12),
        AutoMigration (from = 13, to = 14),
        AutoMigration (from = 14, to = 15),
        AutoMigration (from = 15, to = 16),
        AutoMigration (from = 16, to = 17),
        AutoMigration (from = 17, to = 18),
        AutoMigration (from = 18, to = 19),
        AutoMigration (from = 20, to = 21),
        AutoMigration (from = 22, to = 23),
    ]
)
internal abstract class ClickDatabase : ScenarioDatabase()
