plugins {
    alias(libs.plugins.buzbuz.androidLibrary)
    alias(libs.plugins.buzbuz.androidUnitTest)
    alias(libs.plugins.buzbuz.hilt)
    alias(libs.plugins.buzbuz.protobuf)
}

android {
    namespace = "com.thesoftmax.aiclicker.core.smart.debugging"
}

dependencies {
    implementation(project(":core:common:base"))
    implementation(project(":core:smart:domain"))
    implementation(project(":core:smart:processing"))

    implementation(libs.androidx.datastore)

    testImplementation(libs.kotlinx.coroutines.test)
}
