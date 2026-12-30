package com.buzbuz.gradle.sourcedl

import org.gradle.api.NamedDomainObjectContainer
import org.gradle.api.provider.ListProperty
import org.gradle.api.provider.MapProperty
import org.gradle.api.provider.Property
import java.io.File

abstract class SourceDownloadPluginExtension {
    abstract val projects: NamedDomainObjectContainer<SourceProject>
}

abstract class SourceProject {
    abstract val name: String

    abstract val projectAccount: Property<String>
    abstract val projectName: Property<String>
    abstract val projectVersion: Property<String>

    abstract val unzipPath: Property<File>
    abstract val fileFiltersRegexes: ListProperty<String>
    abstract val foldersMapping: MapProperty<String, String>

    abstract val requiredForTask: Property<String>
}