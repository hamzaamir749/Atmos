package com.atmos

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.atmos.core.designsystem.theme.AtmosTheme
import com.atmos.onboarding.presentation.onBoardingDesign.OnboardingRoot

@Composable
@Preview
fun App() {
    AtmosTheme(false) {
        OnboardingRoot(
            isDarkTheme = true,
            onToggleTheme = {},
            onSkip = {},
            onRequestLocation = {},
            onFinish = {})

    }
}
