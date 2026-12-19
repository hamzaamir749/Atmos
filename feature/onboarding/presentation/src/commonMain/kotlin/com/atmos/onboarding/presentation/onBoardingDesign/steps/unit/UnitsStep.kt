package com.atmos.onboarding.presentation.onBoardingDesign.steps.unit

import androidx.compose.runtime.Composable
import com.atmos.core.designsystem.components.brand.AtmosIcons
import com.atmos.core.designsystem.components.layout.StepHeader
import com.atmos.onboarding.presentation.onBoardingDesign.OnboardingAction
import com.atmos.onboarding.presentation.onBoardingDesign.OnboardingState
import com.atmos.onboarding.presentation.onBoardingDesign.steps.UnitOptions
import com.atmos.onboarding.presentation.onBoardingDesign.steps.OnBoardingWeatherCard

@Composable
fun UnitsStep(state: OnboardingState, onAction: (OnboardingAction) -> Unit) {
    OnBoardingWeatherCard(
        title = "Berlin · Open-Meteo",
        temperatureInfo = "48°F · Cloudy",
        features = "Multi-model · Air quality · Offline ready",
        icon = AtmosIcons.PartlyCloudy
    )
    StepHeader(
        title = "Meteorological\nclarity, anywhere.",
        description = "Select your preferred units and allow location access for local forecasts and alerts."
    )
    UnitOptions(state, onAction)
}