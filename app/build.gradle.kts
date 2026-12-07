plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.compose)
}

android {
    namespace = "com.example.shafco"
    compileSdk = 35 

    defaultConfig {
        applicationId = "com.example.shafco"
        minSdk = 24
        targetSdk = 35
        versionCode = 1
       versionName  = "1.0 "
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
    buildFeatures {
        compose = true
    }
}

// Force stable versions to stop libraries from pulling API 37/16 dependencies
configurations.all {
    resolutionStrategy {
        // Forcing Core and Lifecycle
        force("androidx.core:core:1.15.0")
        force("androidx.core:core-ktx:1.15.0")
        force("androidx.lifecycle:lifecycle-runtime:2.8.7")
        force("androidx.lifecycle:lifecycle-runtime-ktx:2.8.7")
        force("androidx.lifecycle:lifecycle-runtime-compose:2.8.7")
        force("androidx.lifecycle:lifecycle-viewmodel-compose:2.8.7")
        
        // Forcing ALL Compose UI and Runtime components to stable 1.7.5
        force("androidx.compose.ui:ui:1.7.5")
        force("androidx.compose.ui:ui-android:1.7.5")
        force("androidx.compose.ui:ui-graphics:1.7.5")
        force("androidx.compose.ui:ui-graphics-android:1.7.5")
        force("androidx.compose.ui:ui-text:1.7.5")
        force("androidx.compose.ui:ui-text-android:1.7.5")
        force("androidx.compose.ui:ui-tooling:1.7.5")
        force("androidx.compose.ui:ui-tooling-android:1.7.5")
        force("androidx.compose.ui:ui-tooling-data:1.7.5")
        force("androidx.compose.ui:ui-tooling-data-android:1.7.5")
        force("androidx.compose.ui:ui-tooling-preview:1.7.5")
        force("androidx.compose.ui:ui-tooling-preview-android:1.7.5")
        force("androidx.compose.runtime:runtime:1.7.5")
        force("androidx.compose.runtime:runtime-android:1.7.5")
        force("androidx.compose.runtime:runtime-saveable:1.7.5")
        force("androidx.compose.runtime:runtime-saveable-android:1.7.5")
        
        // Forcing Navigation and Activity
        force("androidx.navigation:navigation-compose:2.8.5")
        force("androidx.activity:activity-compose:1.9.3")
    }
}

dependencies {

    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.activity.compose)
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.ui.graphics)
    implementation(libs.androidx.compose.ui.tooling.preview)
    implementation(libs.androidx.compose.material3)
    implementation(libs.androidx.compose.material.icons.extended)
    implementation(libs.androidx.navigation.compose)
    implementation(libs.androidx.compose.ui.text)
    // Google Maps Compose & Play Services Maps
    implementation("com.google.maps.android:maps-compose:4.3.3")
    implementation("com.google.android.gms:play-services-maps:19.0.0")

    // Image loading for picked profile photos
    implementation("io.coil-kt:coil-compose:2.7.0")
    // --- ROOM DATABASE DEPENDENCIES ---
    val roomVersion = "2.6.1"
    implementation("androidx.room:room-runtime:$roomVersion")
    implementation("androidx.room:room-ktx:$roomVersion")
    annotationProcessor("androidx.room:room-compiler:$roomVersion")

    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.compose.ui.test.junit4)
    debugImplementation(libs.androidx.compose.ui.tooling)
    debugImplementation(libs.androidx.compose.ui.test.manifest)
}
