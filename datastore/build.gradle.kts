plugins {
    alias(libs.plugins.android.library)
    alias(libs.plugins.kotlinx.serialization)
    alias(libs.plugins.detekt)
}

android {
    namespace = "com.example.datastore"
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
                "proguard-rules.pro"
            )
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
}

detekt {
    autoCorrect = true
    config.setFrom("${rootDir}/config/detekt/detekt.yml")
}

dependencies {
    implementation(libs.androidx.core.ktx)
    // DataStore
    implementation(libs.datastore.preferences)
    // Coroutines
    implementation(libs.kotlinx.coroutines.core)
    // DI
    implementation(libs.javax.inject)
    // Serialization
    implementation(libs.kotlinx.serialization)
}
