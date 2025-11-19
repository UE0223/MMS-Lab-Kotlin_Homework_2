plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
}

// ⬇️ 這是唯一且完整的 android { ... } 區塊 ⬇️
android {
    namespace = "com.example.hw_lab4"

    // 1. 合併 buildFeatures 配置
    buildFeatures {
        viewBinding = true
    }

    // 2. 保持 compileSdk 配置
    compileSdk = 36 // 注意：這裡通常使用數字或變數，`release(36)` 可能是自定義的函式，建議使用實際 SDK 版本，例如 34 或 36。

    defaultConfig {
        applicationId = "com.example.hw_lab4"
        minSdk = 24
        targetSdk = 36 // 這裡也應保持一致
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
}
// ⬆️ 這是唯一且完整的 android { ... } 區塊 ⬆️

dependencies {
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.material)
    implementation(libs.androidx.activity)
    implementation(libs.androidx.constraintlayout)
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
}