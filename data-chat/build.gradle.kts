plugins {
    alias(libs.plugins.android.library)
    alias(libs.plugins.room)
    alias(libs.plugins.ksp)
    alias(libs.plugins.detekt)
    alias(libs.plugins.kotlinx.serialization)
}

android {
    namespace = "ru.k.data_chat"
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

    room {
        schemaDirectory("$projectDir/schemas")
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
    // Detekt
    detektPlugins(libs.detekt.formatting)
    detekt(libs.detekt.rules.compose)
    detekt(libs.detekt.cli)
    // DI
    implementation(libs.javax.inject)
    // Serialization
    implementation(libs.kotlinx.serialization)
    // Retrofit
    implementation(libs.retrofit)
    implementation(libs.kotlinx.serialization.json.converter)
    // Room
    implementation(libs.room.runtime)
    ksp(libs.room.compiler)
    annotationProcessor(libs.room.compiler)
    // Coroutines
    implementation(libs.room.coroutines)
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    // Project
    implementation(projects.domainChat)
    implementation(projects.coreNetwork)
    implementation(projects.database)
    implementation(projects.commonKotlinExt)
}
