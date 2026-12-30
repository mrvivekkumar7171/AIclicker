package com.thesoftmax.aiclicker.core.common.permissions.di

import com.thesoftmax.aiclicker.core.common.permissions.domain.PermissionsController
import com.thesoftmax.aiclicker.core.common.permissions.internal.PermissionsControllerImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.android.components.ActivityRetainedComponent

@Module
@InstallIn(ActivityRetainedComponent::class)
internal abstract class PermissionModule {

    @Binds
    abstract fun bindPermissionsController(impl: PermissionsControllerImpl): PermissionsController
}