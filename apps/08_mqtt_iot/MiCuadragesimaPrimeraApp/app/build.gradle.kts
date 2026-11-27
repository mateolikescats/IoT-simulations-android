plugins {
    id("com.android.application")
}

android {
    namespace = "com.curso_simulaciones.micuadragesimaprimeraapp"
    compileSdk = 34

    defaultConfig {
        applicationId = "com.curso_simulaciones.micuadragesimaprimeraapp"
        minSdk = 24
        targetSdk = 34
        versionCode = 1
        versionName = "1.0"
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
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
}

dependencies {
    implementation("com.github.hannesa2:paho.mqtt.android:3.3.5")
    implementation("com.google.android.material:material:1.11.0")
}
