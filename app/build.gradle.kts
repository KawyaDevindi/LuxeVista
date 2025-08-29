plugins {
    alias(libs.plugins.android.application)
}

android {
    namespace = "com.luxevista.resort"
    compileSdk = 35   // ← change from 34 to 35

    defaultConfig {
        applicationId = "com.luxevista.resort"
        minSdk = 26
        //noinspection OldTargetApi
        targetSdk = 35 // optional but recommended (you can leave 34 if you want)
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
        sourceCompatibility = JavaVersion.VERSION_1_8
        targetCompatibility = JavaVersion.VERSION_1_8
    }
}

dependencies {

    implementation(libs.appcompat)
    implementation(libs.material)
    implementation(libs.activity)
    implementation(libs.constraintlayout)
    implementation(libs.gridlayout)
    testImplementation(libs.junit)
    androidTestImplementation(libs.ext.junit)
    androidTestImplementation(libs.espresso.core)

}