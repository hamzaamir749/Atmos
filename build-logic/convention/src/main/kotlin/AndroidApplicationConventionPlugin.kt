import com.android.build.api.dsl.ApplicationExtension
import com.atmos.convention.configureKotlinAndroid
import com.atmos.convention.libs
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.configure

class AndroidApplicationConventionPlugin: Plugin<Project> {
    override fun apply(target: Project) {
        with(target){
            with(pluginManager){
                apply("com.atmos.convention.android.base.application")
            }

        }
    }
}