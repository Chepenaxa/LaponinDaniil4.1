plugins {
    alias(libs.plugins.android.application)
}

android {
    namespace = "com.example.laponindaniil4"
    compileSdk = 36  // Исправлено: было version = release(36)

    defaultConfig {
        applicationId = "com.example.laponindaniil4"
        minSdk = 24
        targetSdk = 34  // Рекомендуется 34 для стабильности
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
}

dependencies {
    implementation(libs.appcompat)
    implementation(libs.material)
    implementation(libs.activity)
    implementation(libs.constraintlayout)

    // для работы с фрагментами (Пр4 Часть 2)
    implementation("androidx.fragment:fragment:1.6.2")

    // для (Пр4 Часть 1)
    implementation("androidx.activity:activity:1.8.2")

    testImplementation(libs.junit)
    androidTestImplementation(libs.ext.junit)
    androidTestImplementation(libs.espresso.core)
}