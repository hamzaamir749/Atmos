import com.android.build.api.dsl.KotlinMultiplatformAndroidLibraryTarget
import com.atmos.convention.libs
import com.atmos.convention.pathToPackageName
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.configure
import org.gradle.kotlin.dsl.withType
import org.jetbrains.kotlin.gradle.dsl.JvmTarget
import org.jetbrains.kotlin.gradle.dsl.KotlinMultiplatformExtension

class CmpBaseConventionPlugin : Plugin<Project> {
    override fun apply(target: Project) {
        with(target) {
            with(pluginManager) {
                apply("org.jetbrains.kotlin.multiplatform")
                apply("com.android.kotlin.multiplatform.library")
            }
            val moduleNamespace = "com.atmos" + path.replace(":", ".").replace("-", "_")
            extensions.configure<KotlinMultiplatformExtension> {
                targets.withType<KotlinMultiplatformAndroidLibraryTarget>().configureEach {
                    namespace = pathToPackageName()
                    compileSdk {
                        version = release(libs.findVersion("projectCompileSdkVersion").get().toString().toInt()) {
                            minorApiLevel = libs.findVersion("projectMinorSdkVersion").get().toString().toInt()
                        }
                    }
                    minSdk = libs.findVersion("projectMinSdkVersion").get().toString().toInt()
                    androidResources.enable = true

                    compilerOptions {
                        jvmTarget.set(JvmTarget.JVM_17)
                    }
                }
            }
        }
    }
}