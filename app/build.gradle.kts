plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.kotlin.compose)
    kotlin("plugin.serialization") version "2.0.21"
    alias(libs.plugins.ksp.devtooles)
    alias(libs.plugins.kotzilla)
}

android {
    namespace = "com.examdple.bloggin_platform"
    compileSdk {
        version = release(36)
    }

    defaultConfig {
        applicationId = "com.examdple.bloggin_platform"
        minSdk = 24
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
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
    kotlinOptions {
        jvmTarget = "11"
    }
    buildFeatures {
        compose = true
    }
}
dependencies {
    /**
     * compose
     * viewmodel
     * navigation
     * ktor
     * koin
     * room
     * coil
     * datastore
     * material design 3
     * google fonts
     */
    implementation("org.slf4j:slf4j-android:1.7.36")

    // dataStore
    implementation(libs.androidx.datastore.preferences)

    // material design 3
    implementation(libs.androidx.material3)
    implementation(libs.androidx.compose.material3.window.size.class1)
    implementation(libs.androidx.compose.material3.adaptive.navigation.suite)
    implementation(libs.androidx.compose.adaptive)
    implementation(libs.androidx.compose.adaptive.layout)
    implementation(libs.androidx.compose.adaptive.navigation)

    // google fonts
    implementation(libs.androidx.compose.ui.text.google.fonts)

    // coil
    implementation(libs.coil.compose)
    implementation(libs.coil.network.okhttp)

    // room
    implementation(libs.androidx.room.runtime)
    implementation(libs.androidx.room.ktx)
    ksp(libs.androidx.room.compiler)

    // ktor
    implementation(libs.ktor.client.core)
    implementation(libs.ktor.client.cio)
    implementation(libs.ktor.client.content.negotiation)
    implementation(libs.ktor.client.logging)
    implementation(libs.ktor.kotlin.serialization.json)
    implementation(libs.ktor.kotlin.serialization.gson)
    implementation(libs.ktor.kotlin.serialization.jackson)
    implementation(libs.ktor.client.auth)
    // navigation
    implementation(libs.androidx.navigation.compose)

    // json serialization
    implementation(libs.org.jetbrains.kotlinx.json.serialization)

    // koin
    implementation(libs.io.koin.android)
    implementation(libs.io.koin.androidx.compose)
    implementation(libs.kotzilla.sdk)

    // Koin for Tests
    testImplementation(libs.io.koin.test.junit4)
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.activity.compose)
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.ui.graphics)
    implementation(libs.androidx.compose.ui.tooling.preview)
    implementation(libs.androidx.compose.material3)
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.compose.ui.test.junit4)
    debugImplementation(libs.androidx.compose.ui.tooling)
    debugImplementation(libs.androidx.compose.ui.test.manifest)
    androidTestImplementation(libs.androidx.navigation.test)
}