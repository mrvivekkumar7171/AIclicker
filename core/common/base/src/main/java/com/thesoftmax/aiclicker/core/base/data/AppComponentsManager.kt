package com.thesoftmax.aiclicker.core.base.data

import android.content.ComponentName
import javax.inject.Inject
import javax.inject.Singleton


interface AppComponentsProvider {
    val originalAppId: String

    val klickrServiceComponentName: ComponentName

    /** The Quick Settings tile services, index 0 being the slot 1. Empty until they are registered. */
    val tileServiceComponentNames: List<ComponentName>
}


@Singleton
class AppComponentsManager @Inject constructor() : AppComponentsProvider {

    private lateinit var _originalAppId: String
    override val originalAppId: String
        get() = _originalAppId

    private lateinit var _klickrServiceComponentName: ComponentName
    override val klickrServiceComponentName: ComponentName
        get() = _klickrServiceComponentName

    private var _tileServiceComponentNames: List<ComponentName> = emptyList()
    override val tileServiceComponentNames: List<ComponentName>
        get() = _tileServiceComponentNames

    fun registerOriginalAppId(appId: String) {
        _originalAppId = appId
    }

    fun registerAiClickerService(componentName: ComponentName) {
        _klickrServiceComponentName = componentName
    }

    fun registerTileServices(componentNames: List<ComponentName>) {
        _tileServiceComponentNames = componentNames
    }
}