plugins {
    alias(libs.plugins.android.application)
}

android {
    namespace = "ru.kpfu.itis.hkkkkjv.adaptivesync"
    compileSdk {
        version = release(
            libs.versions.compileSdk.get().toInt()
        ) {
            minorApiLevel =
                libs.versions.compileSdkMinor.get().toInt()
        }
    }

    defaultConfig {
        applicationId = "ru.kpfu.itis.hkkkkjv.adaptivesync"
        minSdk = libs.versions.minSdk.get().toInt()
        targetSdk = libs.versions.targetSdk.get().toInt()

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
}

dependencies {
    implementation(project(":android"))

    implementation(libs.androidx.appcompat)
    implementation(libs.androidx.constraintlayout)
    implementation(libs.material)
    implementation(libs.androidx.core.ktx)

    testImplementation(libs.junit)
}