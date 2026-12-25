import com.android.build.api.dsl.CommonExtension
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.dependencies
import org.gradle.kotlin.dsl.getByType

/** Apply after jelasin.android.application or jelasin.android.library. */
class ComposePlugin : Plugin<Project> {
    override fun apply(target: Project) = with(target) {
        pluginManager.apply("org.jetbrains.kotlin.plugin.compose")
        extensions.getByType<CommonExtension>().buildFeatures.compose = true

        dependencies {
            val bom = platform(lib("androidx-compose-bom"))
            "implementation"(bom)
            "implementation"(lib("androidx-compose-material3"))
            "implementation"(lib("androidx-compose-ui"))
            "implementation"(lib("androidx-compose-ui-tooling-preview"))
            "debugImplementation"(lib("androidx-compose-ui-tooling"))

            "androidTestImplementation"(bom)
            "androidTestImplementation"(lib("androidx-compose-ui-test-junit4"))
            "androidTestImplementation"(lib("androidx-test-junit"))
            "debugImplementation"(lib("androidx-compose-ui-test-manifest"))
        }
    }
}
