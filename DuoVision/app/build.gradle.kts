plugins { id("com.android.application"); id("org.jetbrains.kotlin.android") }
android {
    namespace = "de.duovision.app"
    compileSdk = 35
    defaultConfig {
        applicationId = "de.duovision.app"
        minSdk = 23
        targetSdk = 34
        versionCode = 2
        versionName = "0.1.1"
    }
    signingConfigs {
        getByName("debug") {
            enableV1Signing = true
            enableV2Signing = true
        }
    }
    buildTypes {
        getByName("debug") {
            signingConfig = signingConfigs.getByName("debug")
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
    implementation("androidx.core:core-ktx:1.15.0")
    implementation("androidx.appcompat:appcompat:1.7.0")
}
