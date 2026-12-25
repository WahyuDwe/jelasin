plugins {
    `kotlin-dsl`
}

dependencies {
    compileOnly(libs.android.gradle.api)
}

gradlePlugin {
    plugins {
        register("androidApplication") {
            id = "jelasin.android.application"
            implementationClass = "AndroidApplicationPlugin"
        }
        register("androidLibrary") {
            id = "jelasin.android.library"
            implementationClass = "AndroidLibraryPlugin"
        }
        register("compose") {
            id = "jelasin.compose"
            implementationClass = "ComposePlugin"
        }
        register("hilt") {
            id = "jelasin.hilt"
            implementationClass = "HiltPlugin"
        }
        register("feature") {
            id = "jelasin.feature"
            implementationClass = "FeaturePlugin"
        }
    }
}
