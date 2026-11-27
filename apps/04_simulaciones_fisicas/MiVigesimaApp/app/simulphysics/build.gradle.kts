plugins {
    id("com.android.library")
}

android {
    namespace = "com.curso_simulaciones.simulphysics"
    compileSdk = 34

    defaultConfig {
        minSdk = 24
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
}
