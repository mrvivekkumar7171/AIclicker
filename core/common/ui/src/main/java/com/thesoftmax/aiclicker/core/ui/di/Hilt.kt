package com.thesoftmax.aiclicker.core.ui.di

import com.thesoftmax.aiclicker.core.common.overlays.navigation.OverlayEntries
import com.thesoftmax.aiclicker.core.ui.internal.alert.AlertDialogEntries
import com.thesoftmax.aiclicker.core.ui.internal.moveto.MoveToDialogEntries
import com.thesoftmax.aiclicker.core.ui.internal.starter.ActivityStarterEntries

import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import dagger.multibindings.IntoSet

@Module
@InstallIn(SingletonComponent::class)
abstract class UiOverlaysModule {

    @Binds @IntoSet
    internal abstract fun bindsAlertDialogEntries(entries: AlertDialogEntries): OverlayEntries

    @Binds @IntoSet
    internal abstract fun bindsMoveToDialogEntries(entries: MoveToDialogEntries): OverlayEntries

    @Binds @IntoSet
    internal abstract fun bindsActivityStarterEntries(entries: ActivityStarterEntries): OverlayEntries
}
