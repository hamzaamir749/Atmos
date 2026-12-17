import com.android.build.api.dsl.KotlinMultiplatformAndroidLibraryTarget
import com.atmos.convention.libs
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.configure
import org.gradle.kotlin.dsl.dependencies
import org.gradle.kotlin.dsl.withType
import org.jetbrains.kotlin.gradle.dsl.KotlinMultiplatformExtension

class KmpDeviceTestConventionPlugin : Plugin<Project> {
    override fun apply(target: Project) {
        with(target) {
            pluginManager.apply("com.atmos.convention.cmp.base.application")

            extensions.configure<KotlinMultiplatformExtension> {
                targets.withType<KotlinMultiplatformAndroidLibraryTarget>().forEach { androidTarget ->
                    androidTarget.withDeviceTest {
                        instrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
                    }
                }
            }

            dependencies {
                // use the names from your version catalog
                "androidDeviceTestImplementation"(libs.findLibrary("androidx-runner").get())
                "androidDeviceTestImplementation"(libs.findLibrary("androidx-junit").get())
            }
        }
    }
}