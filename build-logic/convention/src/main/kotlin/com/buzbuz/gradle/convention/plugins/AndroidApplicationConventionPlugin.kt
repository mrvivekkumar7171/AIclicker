package com.buzbuz.gradle.convention.plugins

import com.buzbuz.gradle.convention.extensions.getLibs
import com.buzbuz.gradle.convention.extensions.androidApp
import com.buzbuz.gradle.convention.extensions.plugins

import org.gradle.api.Plugin
import org.gradle.api.Project

class AndroidApplicationConventionPlugin : Plugin<Project> {

    override fun apply(target: Project): Unit = with(target) {
        val libs = getLibs()

        plugins {
            apply(libs.plugins.android.application)
        }

        androidApp {
            val compileSdkVersion = libs.versions.android.compileSdk
            compileSdk {
                version = release(compileSdkVersion.major) { minorApiLevel = compileSdkVersion.minor }
            }

            defaultConfig.apply {
                targetSdk = libs.versions.android.targetSdk
                minSdk = libs.versions.android.minSdk
            }

            ndkVersion = libs.versions.android.ndk

            compileOptions.apply {
                sourceCompatibility = libs.versions.java
                targetCompatibility = libs.versions.java
            }

            buildTypes {
                release {
                    isMinifyEnabled = true
                    isShrinkResources = true
                    proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"), "proguard-rules.pro")
                }
            }
        }
    }
}
