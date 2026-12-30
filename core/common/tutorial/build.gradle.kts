plugins {
    alias(libs.plugins.buzbuz.androidLibrary)
    alias(libs.plugins.buzbuz.androidCompose)
    alias(libs.plugins.buzbuz.androidUnitTest)
    alias(libs.plugins.buzbuz.hilt)
}

android {
    namespace = "com.thesoftmax.aiclicker.core.common.tutorial"
}

dependencies {
    implementation(libs.androidx.datastore)

    implementation(project(":core:common:accessibility"))
    implementation(project(":core:common:base"))
    implementation(project(":core:common:display"))
    api(project(":core:common:overlays"))

    implementation(project(":core:smart:domain"))
}
