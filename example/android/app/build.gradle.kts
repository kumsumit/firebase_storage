plugins {
    id("com.android.application")
    // START: FlutterFire Configuration
    id("com.google.gms.google-services")
    // END: FlutterFire Configuration
    // AGP 9 provides Kotlin support directly; do not apply kotlin-android.
    id("dev.flutter.flutter-gradle-plugin")
}

apply(from = file("../../../android/local-config.gradle"))

android {
    namespace = "io.flutter.plugins.firebasestorageexample"
    compileSdk = 37
    buildToolsVersion = "37.0.0"
    ndkVersion = "30.0.16138531"

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_21
        targetCompatibility = JavaVersion.VERSION_21
    }

    defaultConfig {
        applicationId = "io.flutter.plugins.firebasestorageexample"
        minSdk = flutter.minSdkVersion
        targetSdk = 37
        versionCode = flutter.versionCode
        versionName = flutter.versionName
    }

    buildTypes {
        release {
            // Signing with debug keys keeps `flutter run --release` usable.
            signingConfig = signingConfigs.getByName("debug")
        }
    }
}

kotlin {
    compilerOptions {
        jvmTarget.set(org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_21)
    }
}

flutter {
    source = "../.."
}
