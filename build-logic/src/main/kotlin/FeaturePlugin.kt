import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.dependencies

/** Everything a feature/<name> module needs: Android library, Compose, Hilt, design system. */
class FeaturePlugin : Plugin<Project> {
    override fun apply(target: Project) = with(target) {
        pluginManager.apply("jelasin.android.library")
        pluginManager.apply("jelasin.compose")
        pluginManager.apply("jelasin.hilt")

        dependencies {
            "implementation"(project(":core:designsystem"))
            "implementation"(lib("androidx-hilt-lifecycle-viewmodel-compose"))
            "implementation"(lib("androidx-lifecycle-runtime-compose"))
        }
    }
}
