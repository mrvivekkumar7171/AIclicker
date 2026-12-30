plugins {
    alias(libs.plugins.buzbuz.androidLibrary)
    alias(libs.plugins.buzbuz.androidUnitTest)
    alias(libs.plugins.buzbuz.hilt)
}

android {
    namespace = "com.thesoftmax.aiclicker.core.common.qstile"
}

dependencies {
    implementation(libs.kotlinx.coroutines.core)
    implementation(libs.androidx.datastore)

    implementation(project(":core:common:accessibility"))
    implementation(project(":core:common:base"))
    implementation(project(":core:common:navigation"))
    implementation(project(":core:common:tutorial"))
    implementation(project(":core:dumb"))
    implementation(project(":core:smart:domain"))
    implementation(project(":core:smart:processing"))
}
