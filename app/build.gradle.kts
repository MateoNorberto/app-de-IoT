plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "com.example.dasboardslg"
    compileSdk = 34

    defaultConfig {
        applicationId = "com.example.dasboardslg"
        minSdk = 26
        targetSdk = 34
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    // ✅ Activa ViewBinding para usar ActivityXBinding sin findViewById()
    buildFeatures {
        viewBinding = true
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
        debug {
            isMinifyEnabled = false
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
    // 🔹 Core y AppCompat
    implementation("androidx.core:core-ktx:1.13.1")
    implementation("androidx.appcompat:appcompat:1.7.0")

    // 🔹 Material Design
    implementation("com.google.android.material:material:1.12.0")

    // 🔹 ConstraintLayout
    implementation("androidx.constraintlayout:constraintlayout:2.2.0")

    // 🔹 MPAndroidChart
    implementation("com.github.PhilJay:MPAndroidChart:v3.1.0")

    // 🔹 RecyclerView
    implementation("androidx.recyclerview:recyclerview:1.3.1")

    // 🔹 CardView
    implementation("androidx.cardview:cardview:1.0.0")

    // 🔹 Testing
    testImplementation("junit:junit:4.13.2")
    androidTestImplementation("androidx.test.ext:junit:1.2.1")
    androidTestImplementation("androidx.test.espresso:espresso-core:3.6.1")
}
