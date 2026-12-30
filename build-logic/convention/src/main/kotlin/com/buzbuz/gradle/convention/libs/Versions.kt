package com.buzbuz.gradle.convention.libs

import com.buzbuz.gradle.convention.model.AndroidSdkVersion

import org.gradle.api.JavaVersion
import org.gradle.api.artifacts.VersionCatalog

class Versions internal constructor(private val libs: VersionCatalog) {

    val android: Android by lazy { Android() }

    inner class Android internal constructor() {
        val compileSdk: AndroidSdkVersion
            get() = AndroidSdkVersion.parse(libs.getStringVersion("androidCompileSdk"))
        val targetSdk: Int
            get() = compileSdk.major
        val minSdk: Int
            get() = libs.getVersion("androidMinSdk")
        val ndk: String
            get() = libs.getStringVersion("androidNdk")
    }

    val java: JavaVersion
        get() = JavaVersion.valueOf("VERSION_${libs.getVersion("java")}")

    val jvmTarget: String
        get() = libs.getStringVersion("java")

    val protobuf: String
        get() = libs.getStringVersion("googleProtobufRuntime")


    private fun VersionCatalog.getVersion(alias: String): Int =
        getStringVersion(alias).toInt()

    private fun VersionCatalog.getStringVersion(alias: String): String =
        findVersion(alias).get().requiredVersion
}