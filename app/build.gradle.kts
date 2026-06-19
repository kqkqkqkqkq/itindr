plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.compose.compiler)
    alias(libs.plugins.kotlinx.serialization)
    alias(libs.plugins.ksp)
    alias(libs.plugins.detekt)
}

android {
    namespace = "k.itindr"

    testOptions {
        unitTests.isIncludeAndroidResources = true
    }

    compileSdk {
        version = release(libs.versions.compileSdk.get().toInt())
    }

    defaultConfig {
        applicationId = "k.itindr"
        minSdk = libs.versions.minSdk.get().toInt()
        targetSdk = libs.versions.targetSdk.get().toInt()
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"

        buildConfigField("String", "ITINDR_API_BASE_URL", "\"http://158.160.26.231:18080/itindr/api/mobile/\"")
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

    buildFeatures {
        compose = true
        viewBinding = true
        buildConfig = true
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
    implementation(libs.androidx.activity)
    implementation(libs.androidx.constraintlayout)
    // SplashScreen
    implementation(libs.splashscreen)
    // Compose
    implementation(platform(libs.compose.bom))
    implementation(libs.compose.material3)
    implementation(libs.compose.activity)
    implementation(libs.compose.ui.tooling.preview)
    debugImplementation(libs.compose.ui.tooling)
    // Navigation
    implementation(libs.androidx.navigation)
    // Serialization
    implementation(libs.kotlinx.serialization)
    // Retrofit
    implementation(libs.retrofit)
    implementation(libs.kotlinx.serialization.json.converter)
    // DataStore
    implementation(libs.datastore.preferences)
    // Coil
    implementation(libs.bundles.coil)
    // DI
    implementation(libs.dagger)
    ksp(libs.dagger.compiler)
    // Lifecycle
    implementation(libs.androidx.lifecycle.viewmodel)
    implementation(libs.androidx.lifecycle.viewmodel.ktx)
    implementation(libs.androidx.lifecycle.livedata.ktx)
    // Coroutines
    implementation(libs.kotlinx.coroutines.core)
    // Testing
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)

    androidTestImplementation(libs.kaspresso)
    androidTestImplementation(libs.kaspresso.compose)

    detektPlugins(libs.detekt.formatting)
    detekt(libs.detekt.cli)
    detekt(libs.detekt.rules.compose)
    // Modules
    implementation(projects.featureChat)
    implementation(projects.coreUi)
    implementation(projects.coreNavigation)
    implementation(projects.featureChat)
    implementation(projects.domainChat)
    implementation(projects.dataChat)
    implementation(projects.commonKotlinExt)
    implementation(projects.coreNetwork)
    implementation(projects.database)
    implementation(projects.datastore)
}
