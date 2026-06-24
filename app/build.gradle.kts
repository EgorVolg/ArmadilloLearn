plugins {
    id("com.android.application") version "9.1.1"
    id("org.jetbrains.kotlin.plugin.compose") version "2.3.0"
}

android {
    namespace = "com.example.words"

    compileSdk = 36

    defaultConfig {
        applicationId = "com.example.words"

        minSdk = 24
        targetSdk = 36

        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner =
            "androidx.test.runner.AndroidJUnitRunner"
    }

    buildFeatures {
        compose = true
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
}

dependencies {

    implementation(
        platform("androidx.compose:compose-bom:2026.05.01")
    )
    androidTestImplementation(
        platform("androidx.compose:compose-bom:2026.05.01")
    )

    // Compose
    implementation("androidx.compose.ui:ui")
    implementation("androidx.compose.ui:ui-graphics")
    implementation("androidx.compose.ui:ui-tooling-preview")
    implementation("androidx.compose.material3:material3")

    // Activity
    implementation("androidx.activity:activity-compose:1.13.0")

    // AndroidX
    implementation("androidx.core:core-ktx:1.18.0")

    // Lifecycle
    implementation(
        "androidx.lifecycle:lifecycle-runtime-ktx:2.10.0"
    )
    implementation(
        "androidx.lifecycle:lifecycle-viewmodel-compose:2.10.0"
    )

    // Tests
    testImplementation("junit:junit:4.13.2")

    androidTestImplementation(
        "androidx.test.ext:junit:1.3.0"
    )
    androidTestImplementation(
        "androidx.test.espresso:espresso-core:3.7.0"
    )
    androidTestImplementation(
        "androidx.compose.ui:ui-test-junit4"
    )

    // Debug
    debugImplementation(
        "androidx.compose.ui:ui-tooling"
    )
    debugImplementation(
        "androidx.compose.ui:ui-test-manifest"
    )
}