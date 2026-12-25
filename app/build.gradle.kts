plugins {
    alias(libs.plugins.jelasin.android.application)
    alias(libs.plugins.jelasin.compose)
    alias(libs.plugins.jelasin.hilt)
    alias(libs.plugins.kotlin.serialization)
}

android {
    namespace = "com.dwe.jelasin"

    defaultConfig {
        applicationId = "com.dwe.jelasin"
        targetSdk = 37
        versionCode = 1
        versionName = "1.0"
    }

    buildTypes {
        release {
            optimization {
                enable = true
                packageScope = setOf("androidx.**", "kotlin.**", "kotlinx.**")
            }
        }
    }
}

dependencies {
    implementation(project(":core:designsystem"))
    implementation(project(":feature:home"))

    implementation(libs.androidx.activity.compose)
    implementation(libs.androidx.lifecycle.viewmodel.navigation3)
    implementation(libs.androidx.navigation3.runtime)
    implementation(libs.androidx.navigation3.ui)
    implementation(libs.kotlinx.serialization.core)
}
