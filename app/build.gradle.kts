import com.buzbuz.gradle.convention.model.AiClickerBuildType

plugins {
    alias(libs.plugins.buzbuz.androidApplication)
    alias(libs.plugins.buzbuz.androidCompose)
    alias(libs.plugins.buzbuz.androidUnitTest)
    alias(libs.plugins.buzbuz.buildParameters)
    alias(libs.plugins.buzbuz.hilt)
    alias(libs.plugins.buzbuz.kotlinSerialization)
}

android {
    namespace = "com.thesoftmax.aiclicker"

    buildFeatures {
        viewBinding = true
        buildConfig = true
    }

    defaultConfig {
        applicationId = "com.thesoftmax.aiclicker"

        versionCode = 1
        versionName = "1.0.0"

        buildConfigField("String", "SENTRY_DSN", "\"${buildParameters.sentryDsn.stringValue}\"")
    }

    signingConfigs {
        create(AiClickerBuildType.RELEASE.buildTypeName) {
            storeFile = file("./upload-keystore.jks")
            storePassword = buildParameters.signingStorePassword.typedValue
            keyAlias = buildParameters.signingKeyAlias.typedValue
            keyPassword = buildParameters.signingKeyPassword.typedValue
        }
    }

    // Text recognition alphabet models downloaded with PlayAssetDelivery
    assetPacks.addAll(
        listOf(
            ":core:smart:detection-models:models:text:arabic",
            ":core:smart:detection-models:models:text:chinese_simplified",
            ":core:smart:detection-models:models:text:chinese_traditional",
            ":core:smart:detection-models:models:text:cyrillic",
            ":core:smart:detection-models:models:text:devanagari",
            ":core:smart:detection-models:models:text:japanese",
            ":core:smart:detection-models:models:text:kannada",
            ":core:smart:detection-models:models:text:korean",
            ":core:smart:detection-models:models:text:tamil",
            ":core:smart:detection-models:models:text:telugu",
        )
    )
}

// Apply signature convention after declaring the signingConfigs
apply(plugin = libs.plugins.buzbuz.androidSigning.get().pluginId)

// Apply gms/firebase/crashlytics plugins
apply(plugin = libs.plugins.buzbuz.crashlytics.get().pluginId)

dependencies {
    implementation(libs.kotlinx.coroutines.core)

    implementation(libs.androidx.appCompat)
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.core.splashscreen)
    implementation(libs.androidx.datastore)

    implementation(libs.androidx.lifecycle.viewmodel.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.lifecycle.runtime.compose)
    implementation(libs.androidx.lifecycle.viewmodel.compose)

    implementation(libs.androidx.activity.compose)
    implementation(libs.androidx.compose.animation)
    implementation(libs.androidx.navigation.compose)
    implementation(libs.androidx.hilt.lifecycle.viewmodel.compose)

    implementation(libs.airbnb.lottie.compose)
    implementation(libs.google.material)
    implementation(libs.sentry.android)

    implementation(project(":core:common:accessibility"))
    implementation(project(":core:common:actions"))
    implementation(project(":core:common:base"))
    implementation(project(":core:common:bitmaps"))
    implementation(project(":core:common:designsystem"))
    implementation(project(":core:common:revenue"))
    implementation(project(":core:common:review"))
    implementation(project(":core:common:display"))
    implementation(project(":core:common:navigation"))
    implementation(project(":core:common:overlays"))
    implementation(project(":core:common:permissions"))
    implementation(project(":core:common:quality"))
    implementation(project(":core:common:quick-settings-tile"))
    implementation(project(":core:common:settings"))
    implementation(project(":core:common:ui"))
    implementation(project(":core:dumb"))
    implementation(project(":core:smart:database"))
    implementation(project(":core:smart:debugging"))
    implementation(project(":core:smart:detection"))
    implementation(project(":core:smart:domain"))
    implementation(project(":core:smart:processing"))

    implementation(project(":feature:backup"))
    implementation(project(":feature:launcher"))
    implementation(project(":feature:notifications"))
    implementation(project(":feature:quick-settings-tile"))
    implementation(project(":feature:revenue"))
    implementation(project(":feature:review"))
    implementation(project(":feature:overlay-config-smart"))
    implementation(project(":feature:overlay-debugging"))
    implementation(project(":feature:overlay-config-dumb"))
}
