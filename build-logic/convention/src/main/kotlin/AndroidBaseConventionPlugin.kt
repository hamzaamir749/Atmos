import com.android.build.api.dsl.ApplicationExtension
import com.atmos.convention.configureKotlinAndroid
import com.atmos.convention.libs
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.configure

class AndroidBaseConventionPlugin : Plugin<Project> {
    override fun apply(target: Project) {
        with(target) {
            with(pluginManager) {
                apply("com.android.application")
            }
            extensions.configure<ApplicationExtension> {
                configureKotlinAndroid(this)
                namespace = "com.atmos"
                compileSdk {
                    version = release(
                        libs.findVersion("projectCompileSdkVersion").get().toString().toInt()
                    ) {
                        minorApiLevel =
                            libs.findVersion("projectMinorSdkVersion").get().toString().toInt()
                    }
                }

                defaultConfig {
                    applicationId = libs.findVersion("projectApplicationId").get().toString()
                    targetSdk = libs.findVersion("projectTargetSdkVersion").get().toString().toInt()
                    versionCode = libs.findVersion("projectVersionCode").get().toString().toInt()
                    versionName = libs.findVersion("projectVersionName").get().toString()
                }
                packaging {
                    resources {
                        excludes += "/META-INF/{AL2.0,LGPL2.1}"
                    }
                }
                buildTypes {
                    getByName("release") {
                        isMinifyEnabled = false
                    }
                }



            }
        }
    }
}