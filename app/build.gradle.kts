import java.util.Properties

plugins {
    alias(libs.plugins.android.application)
}

// Google Maps API 金鑰放在 local.properties（不進版本控制），避免金鑰被公開到 GitHub
val localProperties = Properties().apply {
    val file = rootProject.file("local.properties")
    if (file.exists()) file.inputStream().use { load(it) }
}

android {
    namespace = "com.example.hw4"
    compileSdk {
        version = release(37)
    }

    defaultConfig {
        applicationId = "com.example.hw4"
        minSdk = 24
        targetSdk = 37
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
        manifestPlaceholders["MAPS_API_KEY"] = localProperties.getProperty("MAPS_API_KEY", "")
    }

    buildTypes {
        release {
            optimization {
                enable = false
            }
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
}

dependencies {
    implementation(libs.activity.ktx)
    implementation(libs.appcompat)
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.9.0")
    implementation("com.google.android.gms:play-services-maps:19.2.0")
    testImplementation(libs.junit)
    androidTestImplementation(libs.espresso.core)
    androidTestImplementation(libs.ext.junit)
}

configurations.configureEach {
    resolutionStrategy.force("androidx.customview:customview:1.1.0")
    resolutionStrategy.force("androidx.drawerlayout:drawerlayout:1.1.1")
}
