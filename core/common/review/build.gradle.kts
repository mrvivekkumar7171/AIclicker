plugins {
    alias(libs.plugins.buzbuz.androidLibrary)
    alias(libs.plugins.buzbuz.hilt)
}

android {
    namespace = "com.thesoftmax.aiclicker.core.common.review"
}

dependencies {
    implementation(libs.androidx.datastore)

    implementation(project(":core:common:base"))
}
