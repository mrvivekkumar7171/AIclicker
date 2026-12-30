package com.buzbuz.gradle.convention.extensions

import com.android.build.api.dsl.AndroidResources
import com.android.build.api.dsl.ApplicationExtension
import com.android.build.api.dsl.BuildFeatures
import com.android.build.api.dsl.BuildType
import com.android.build.api.dsl.CommonExtension
import com.android.build.api.dsl.DefaultConfig
import com.android.build.api.dsl.Installation
import com.android.build.api.dsl.LibraryExtension
import com.buzbuz.gradle.convention.libs.VersionCatalogWrapper
import com.buzbuz.gradle.convention.model.AiClickerBuildType
import com.google.protobuf.gradle.ProtobufExtension

import org.gradle.api.Project
import org.gradle.api.artifacts.VersionCatalogsExtension
import org.gradle.api.plugins.PluginManager
import org.gradle.kotlin.dsl.configure
import org.gradle.kotlin.dsl.findByType
import org.gradle.kotlin.dsl.getByType
import org.gradle.kotlin.dsl.support.uppercaseFirstChar
import org.jetbrains.kotlin.tooling.core.closure

/**
 * Check if the current build is for the provided variant.
 * This method will check if the variant name is contained in the command that executed the build.
 */
fun Project.isBuildForVariant(variantName: String?): Boolean {
    if (variantName == null) return false
    val normalizedName = variantName.uppercaseFirstChar()

    return project.gradle.startParameter.taskRequests.find { taskExecRequest ->
        taskExecRequest.args.find { taskName -> taskName.contains(normalizedName) } != null
    } != null
}

fun Project.isBuildForVariant(buildType: AiClickerBuildType? = null): Boolean =
    isBuildForVariant(buildType?.buildTypeName)


internal fun Project.getLibs(): VersionCatalogWrapper =
    VersionCatalogWrapper(extensions.getByType<VersionCatalogsExtension>().named("libs"))

internal inline fun Project.plugins(closure: PluginManager.() -> Unit) =
    closure(pluginManager)

internal inline fun Project.androidApp(crossinline closure: ApplicationExtension.() -> Unit) =
    plugins.withId("com.android.application") {
        extensions.configure<ApplicationExtension> { closure() }
    }

internal inline fun Project.androidLib(crossinline closure: LibraryExtension.() -> Unit) =
    plugins.withId("com.android.library") {
        extensions.configure<LibraryExtension> { closure() }
    }

internal inline fun Project.protobuf(crossinline closure: ProtobufExtension.() -> Unit) =
    plugins.withId("com.google.protobuf") {
        extensions.configure<ProtobufExtension> { closure() }
    }
