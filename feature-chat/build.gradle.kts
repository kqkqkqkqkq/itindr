plugins {
    alias(libs.plugins.android.library)
    alias(libs.plugins.compose.compiler)
    alias(libs.plugins.detekt)
}

android {
    namespace = "ru.k.feature_chat"
    compileSdk {
        version = release(libs.versions.compileSdk.get().toInt())
    }

    defaultConfig {
        minSdk = libs.versions.minSdk.get().toInt()

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
        consumerProguardFiles("consumer-rules.pro")
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro",
            )
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
    buildFeatures {
        compose = true
    }
}

detekt {
    autoCorrect = true
    config.setFrom("${rootDir}/config/detekt/detekt.yml")
}

dependencies {
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.material)
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    // Coil
    implementation(libs.bundles.coil)
    // Navigation
    implementation(libs.androidx.navigation)
    // DI
    implementation(libs.javax.inject)
    // Detekt
    detektPlugins(libs.detekt.formatting)
    detekt(libs.detekt.cli)
    detekt(libs.detekt.rules.compose)
    // Modules
    implementation(projects.coreUi)
    implementation(projects.coreNavigation)
    implementation(projects.domainChat)
    implementation(projects.datastore)
    implementation(projects.commonKotlinExt)
    // DateTime
    implementation(libs.kotlinx.datetime)
}
