package com.buzbuz.gradle.convention.extensions

import com.android.build.api.dsl.LibraryDefaultConfig
import com.buzbuz.gradle.convention.model.BuildParameter
import org.gradle.api.GradleException

fun LibraryDefaultConfig.manifestPlaceholders(parameter: BuildParameter<*>) {
    manifestPlaceholders[parameter.name] = parameter.stringValue
}

fun LibraryDefaultConfig.buildConfigField(parameter: BuildParameter<*>) {
    when (parameter.typedValue) {
        is Int -> intBuildConfigField(parameter)
        is String -> stringBuildConfigField(parameter)
        is Array<*> -> stringArrayBuildConfigField(parameter)
        else -> throw GradleException("ERROR: Unsupported type as build config field ${parameter.name}")
    }
}

private fun LibraryDefaultConfig.intBuildConfigField(parameter: BuildParameter<*>) {
    buildConfigField(
        type = "int",
        name = parameter.name.asBuildConfigFieldName(),
        value = parameter.stringValue,
    )
}

private fun LibraryDefaultConfig.stringBuildConfigField(parameter: BuildParameter<*>) {
    buildConfigField(
        type = "String",
        name = parameter.name.asBuildConfigFieldName(),
        value = "\"${parameter.stringValue}\"",
    )
}

private fun LibraryDefaultConfig.stringArrayBuildConfigField(parameter: BuildParameter<*>) {
    buildConfigField(
        type = "String[]",
        name = parameter.name.asBuildConfigFieldName(),
        value = parameter.stringValue,
    )
}

private fun String.asBuildConfigFieldName(): String =
    buildString {
        this@asBuildConfigFieldName.forEach { char ->
            if (char.isUpperCase()) append('_').append(char)
            else append(char.uppercaseChar())
        }
    }
