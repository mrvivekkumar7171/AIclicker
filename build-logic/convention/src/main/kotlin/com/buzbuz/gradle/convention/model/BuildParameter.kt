package com.buzbuz.gradle.convention.model

import com.buzbuz.gradle.convention.plugins.getPropertyStringValue
import com.buzbuz.gradle.convention.plugins.toTypedValue
import org.gradle.api.Project

class BuildParameter<T : Any>(
    internal val rootProject: Project,
    internal val name: String,
    defaultValue: T,
) {
    val stringValue: String =
        rootProject.getPropertyStringValue(name, defaultValue)

    val typedValue: T =
        stringValue.toTypedValue(defaultValue::class)
}
