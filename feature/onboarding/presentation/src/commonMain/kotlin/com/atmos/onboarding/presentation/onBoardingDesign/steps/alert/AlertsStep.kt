package com.atmos.onboarding.presentation.onBoardingDesign.steps.alert

import androidx.compose.runtime.Composable
import com.atmos.core.designsystem.components.layout.StepHeader
import com.atmos.onboarding.presentation.onBoardingDesign.OnboardingAction
import com.atmos.onboarding.presentation.onBoardingDesign.OnboardingState

@Composable
fun AlertsStep(state: OnboardingState, onAction: (OnboardingAction) -> Unit) {
    StepHeader(
        title = "Alerts & offline sync.",
        description = "Enable notifications and keep 48h forecasts ready offline."
    )
    AlertOptions(state, onAction)
}