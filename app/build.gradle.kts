plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "com.example.licensemaker"
    compileSdk = 34

    defaultConfig {
        applicationId = "com.example.licensemaker"
        minSdk = 24
        targetSdk = 34
        versionCode = 1
        versionName = "1.0"
    }
    // کلید امضای ثابت: همه‌ی نسخه‌ها (دیباگ و ریلیز) با یک کلید امضا می‌شوند تا نسخه‌ی جدید روی قبلی نصب شود
    signingConfigs {
        create("fixed") {
            storeFile = rootProject.file("gym.keystore")
            storePassword = "gymfixed2026"
            keyAlias = "gym"
            keyPassword = "gymfixed2026"
        }
    }

    buildTypes {
        debug {
            signingConfig = signingConfigs.getByName("fixed")
        }
        release {
            isMinifyEnabled = false
            signingConfig = signingConfigs.getByName("fixed")
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    kotlinOptions {
        jvmTarget = "17"
    }
}

dependencies {
    implementation("androidx.webkit:webkit:1.11.0")
    implementation("androidx.core:core-ktx:1.13.1")
}
