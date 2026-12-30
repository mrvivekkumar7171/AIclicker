package com.buzbuz.gradle.convention.plugins

import com.buzbuz.gradle.convention.extensions.getLibs
import com.buzbuz.gradle.convention.extensions.androidLib
import com.buzbuz.gradle.convention.extensions.plugins

import org.gradle.api.Plugin
import org.gradle.api.Project

class AndroidLibraryConventionPlugin : Plugin<Project> {

    override fun apply(target: Project): Unit = with(target) {
        val libs = getLibs()

        plugins {
            apply(libs.plugins.android.library)
        }

        androidLib {
            val compileSdkVersion = libs.versions.android.compileSdk
            compileSdk {
                version = release(compileSdkVersion.major) { minorApiLevel = compileSdkVersion.minor }
            }
            lint.targetSdk = libs.versions.android.targetSdk

            defaultConfig.apply {
                minSdk = libs.versions.android.minSdk
            }

            ndkVersion = libs.versions.android.ndk

            compileOptions.apply {
                sourceCompatibility = libs.versions.java
                targetCompatibility = libs.versions.java
            }
        }
    }
}
