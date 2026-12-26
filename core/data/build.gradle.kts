plugins {
    alias(libs.plugins.jelasin.android.library)
    alias(libs.plugins.jelasin.hilt)
}

android {
    namespace = "com.dwe.jelasin.core.data"
}

dependencies {
    api(libs.kotlinx.coroutines.core)
    implementation(project(":core:database"))
}