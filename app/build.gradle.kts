Kotlin

plugins {
    id("com.android.application")
}

android {
    namespace = "com.jarvis.vision"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.jarvis.vision"
        minSdk = 24
        targetSdk = 35
        versionCode = 1
        versionName = "1.0"
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
}

dependencies {
    // Android activity support
    implementation("androidx.activity:activity-ktx:1.13.0")

    // CameraX
    val cameraXVersion = "1.7.0"

    implementation("androidx.camera:camera-core:$cameraXVersion")
    implementation("androidx.camera:camera-camera2:$cameraXVersion")
    implementation("androidx.camera:camera-lifecycle:$cameraXVersion")
    implementation("androidx.camera:camera-view:$cameraXVersion")

    // On-device AI object detection
    implementation("com.google.mediapipe:tasks-vision:1.1.1")
}
