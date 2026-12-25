import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.dependencies

/** Apply after jelasin.android.application or jelasin.android.library. */
class HiltPlugin : Plugin<Project> {
    override fun apply(target: Project) = with(target) {
        pluginManager.apply("com.google.devtools.ksp")
        pluginManager.apply("com.google.dagger.hilt.android")

        dependencies {
            "implementation"(lib("hilt-android"))
            "ksp"(lib("hilt-compiler"))
            // Hilt 2.61 bundles 2.3.21, which cannot read Kotlin 2.5 metadata.
            // Remove once https://github.com/google/dagger/issues/5415 is released.
            "ksp"(lib("kotlin-metadata-jvm"))
        }
    }
}
