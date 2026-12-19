package com.atmos.onboarding.presentation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.atmos.core.designsystem.theme.AtmosTheme
import com.atmos.onboarding.presentation.onBoardingDesign.OnboardingAction
import com.atmos.onboarding.presentation.onBoardingDesign.OnboardingState

@Composable
fun OnboardingRoot(
    viewModel: OnboardingViewModel = viewModel()
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    OnboardingScreen(
        state = state,
        onAction = viewModel::onAction
    )
}

@Composable
fun OnboardingScreen(
    state: OnboardingState,
    onAction: (OnboardingAction) -> Unit,
) {

}

@Preview
@Composable
private fun Preview() {
    AtmosTheme {
        OnboardingScreen(
            state = OnboardingState(),
            onAction = {}
        )
    }
}