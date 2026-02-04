plugins {
    id("com.android.application")
}

android {
    namespace = "com.example.evlauncher"
    compileSdk = 34   // Android 15

    defaultConfig {
        applicationId = "com.example.evlauncher"
        minSdk = 31
        targetSdk = 34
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

    buildFeatures {
        viewBinding = false
        dataBinding = false
    }
}

dependencies {
    implementation("androidx.appcompat:appcompat:1.7.0")
    implementation("androidx.activity:activity:1.9.3")
    implementation(libs.constraintlayout)

    testImplementation("junit:junit:4.13.2")
    implementation("com.google.android.material:material:1.11.0")

    // ADD THIS LINE FOR THE ANDROIDX CORE LIBRARIES
    implementation("androidx.core:core-ktx:1.12.0")

    androidTestImplementation("androidx.test.ext:junit:1.1.5")
    androidTestImplementation("androidx.test.espresso:espresso-core:3.5.1")
}
