plugins {
    alias(libs.plugins.androidApplication) apply false
    alias(libs.plugins.androidLibrary) apply false
    alias(libs.plugins.googleDaggerHiltAndroid) apply false
    alias(libs.plugins.googleKsp) apply false
    alias(libs.plugins.googleProtobufGradle) apply false
    alias(libs.plugins.jetbrainsKotlinCompose) apply false
    alias(libs.plugins.jetbrainsKotlinJvm) apply false
    alias(libs.plugins.jetbrainsKotlinSerialization) apply false
    alias(libs.plugins.androidxRoom) apply false

    alias(libs.plugins.googleCrashlytics) apply false
    alias(libs.plugins.googleGms) apply false
}
