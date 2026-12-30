package com.buzbuz.gradle.sourcedl

import org.gradle.api.DefaultTask
import org.gradle.api.provider.Property
import org.gradle.api.tasks.Input
import org.gradle.api.tasks.OutputFile
import org.gradle.api.tasks.TaskAction
import java.io.File

import java.io.FileOutputStream
import java.net.URI
import java.net.URL

abstract class DownloadZipTask : DefaultTask() {

    @get:Input
    abstract val projectAccount: Property<String>
    @get:Input
    abstract val projectName: Property<String>
    @get:Input
    abstract val projectVersion: Property<String>

    @get:OutputFile
    abstract val outputFile: Property<File>

    @TaskAction
    fun download() {
        val zipFile = outputFile.get()
        if (zipFile.exists()) {
            project.delete(zipFile)
        }
        project.mkdir(zipFile.parentFile)

        getUrlFromInputs().openStream().use {
            it.copyTo(FileOutputStream(zipFile))
        }
    }

    private fun getUrlFromInputs(): URL =
        URI("https://github.com/${projectAccount.get()}/${projectName.get()}/archive/refs/tags/${projectVersion.get()}.zip")
            .toURL()
}