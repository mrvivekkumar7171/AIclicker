package com.buzbuz.gradle.convention.libs

import org.gradle.api.artifacts.MinimalExternalModuleDependency
import org.gradle.api.artifacts.VersionCatalog
import org.gradle.api.provider.Provider


internal class VersionCatalogWrapper internal constructor(private val libs: VersionCatalog) {

    val plugins: Plugins by lazy { Plugins(libs) }
    val versions: Versions by lazy { Versions(libs) }

    fun getLibrary(alias: String): Provider<MinimalExternalModuleDependency> =
        libs.findLibrary(alias).get()
}
