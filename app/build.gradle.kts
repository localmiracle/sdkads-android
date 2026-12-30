plugins {
    id("com.android.application") version "8.7.3"
    id("org.jetbrains.kotlin.android") version "2.0.21"
}

android {
    namespace = "online.sdkads.sample"
    compileSdk = 35
    defaultConfig {
        applicationId = providers.gradleProperty("sampleApplicationId").orElse("online.sdkads.sample").get()
        minSdk = 26
        targetSdk = 35
        versionCode = 1
        versionName = "1.0"
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    kotlinOptions { jvmTarget = "17" }
}

dependencies {
    implementation("online.sdkads:android:0.11.1")
}
