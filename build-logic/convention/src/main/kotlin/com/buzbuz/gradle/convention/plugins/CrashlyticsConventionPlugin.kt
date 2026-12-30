package com.buzbuz.gradle.convention.plugins

import com.buzbuz.gradle.convention.extensions.getLibs
import com.buzbuz.gradle.convention.extensions.implementation
import com.buzbuz.gradle.convention.extensions.androidApp
import com.buzbuz.gradle.convention.extensions.plugins

import com.google.firebase.crashlytics.buildtools.gradle.CrashlyticsExtension

import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.configure
import org.gradle.kotlin.dsl.dependencies

class CrashlyticsConventionPlugin : Plugin<Project> {

    override fun apply(target: Project): Unit = with(target) {
        val libs = getLibs()

        plugins {
            apply(libs.plugins.google.crashlytics)
            apply(libs.plugins.google.gms)
        }

        androidApp {
            buildTypes {
                getByName("release") {
                    configure<CrashlyticsExtension> {
                        nativeSymbolUploadEnabled = true
                    }
                }
            }
        }

        dependencies {
            implementation(platform(libs.getLibrary("google.firebase.bom")))
            implementation(libs.getLibrary("google.firebase.crashlytics.ktx"))
            implementation(libs.getLibrary("google.firebase.crashlytics.ndk"))
        }
    }
}