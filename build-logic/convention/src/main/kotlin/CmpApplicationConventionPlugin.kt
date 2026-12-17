import com.atmos.convention.configureAndroidTarget
import com.atmos.convention.configureIosTarget
import com.atmos.convention.libs
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.dependencies

class CmpApplicationConventionPlugin : Plugin<Project> {
    override fun apply(target: Project) {
        with(target) {
            with(pluginManager) {
                apply("com.atmos.convention.cmp.base.application")
     //           apply("org.jetbrains.kotlin.multiplatform") //1
       //         apply("com.android.kotlin.multiplatform.library") //2
                apply("org.jetbrains.compose") //3
                apply("org.jetbrains.kotlin.plugin.compose") //4
                apply("org.jetbrains.kotlin.plugin.serialization")
            }

      //      configureAndroidTarget()
            configureIosTarget()

            dependencies {
                "androidRuntimeClasspath"(libs.findLibrary("androidx-compose-ui-tooling").get())
            }

        }
    }
}