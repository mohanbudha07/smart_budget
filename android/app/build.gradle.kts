plugins {
    id("com.android.application")
    id("kotlin-android")
    id("dev.flutter.flutter-gradle-plugin")
}

android {
    namespace = "com.example.smart_budget"
    compileSdk = 34 // replace with flutter.compileSdkVersion if needed
    ndkVersion = "25.2.9519653" // replace with flutter.ndkVersion if needed

    defaultConfig {
        applicationId = "com.example.smart_budget"
        minSdk = 21 // Flutter default minSdk
        targetSdk = 34
        versionCode = 1
        versionName = "1.0"
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    kotlinOptions {
        jvmTarget = JavaVersion.VERSION_17.toString()
    }

    buildTypes {
        release {
            signingConfig = signingConfigs.getByName("debug")
        }
    }
}

flutter {
    source = "../.."
}

// Apply Firebase plugin at the bottom
apply plugin: 'com.google.gms.google-services'
