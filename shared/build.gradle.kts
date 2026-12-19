plugins {
    alias(libs.plugins.convention.cmp.application)
    alias(libs.plugins.convention.kmp.test)
    alias(libs.plugins.compose.hot.reload)
}

kotlin {

    sourceSets {
        androidMain.dependencies {
            implementation(libs.androidx.uiToolingPreview)
            implementation(libs.androidx.activity.compose)
            implementation(libs.koin.android)

        }
        commonMain.dependencies {
            implementation(projects.core.data)
            implementation(projects.core.domain)
            implementation(projects.core.designsystem)
            implementation(projects.core.presentation)

            implementation(projects.feature.onboarding.data)
            implementation(projects.feature.onboarding.domain)
            implementation(projects.feature.onboarding.presentation)


            implementation(libs.jetbrains.compose.runtime)
            implementation(libs.jetbrains.compose.foundation)
            implementation(libs.jetbrains.compose.material3)
            implementation(libs.material3.adaptive)
            implementation(libs.material3.adaptive.layout)
            implementation(libs.jetbrains.compose.ui)
            implementation(libs.jetbrains.compose.components.resources)
            implementation(libs.jetbrains.compose.components.uiToolingPreview)

            implementation(libs.jetbrains.compose.viewmodel)
            implementation(libs.jetbrains.lifecycle.compose)

            implementation(libs.jetbrains.compose.navigation)


            implementation(libs.bundles.koin.common)
        }

    }
}

dependencies {
    //  androidRuntimeClasspath(libs.compose.uiTooling)
}
