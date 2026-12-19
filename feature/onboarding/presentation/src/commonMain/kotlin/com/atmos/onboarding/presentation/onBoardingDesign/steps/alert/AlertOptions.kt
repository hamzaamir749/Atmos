package com.atmos.onboarding.presentation.onBoardingDesign.steps.alert

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.selection.toggleable
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp
import com.atmos.core.designsystem.All.AtmosOptionRow
import com.atmos.onboarding.presentation.onBoardingDesign.AlertOption
import com.atmos.onboarding.presentation.onBoardingDesign.CheckDot
import com.atmos.onboarding.presentation.onBoardingDesign.OnboardingAction
import com.atmos.onboarding.presentation.onBoardingDesign.OnboardingState

@Composable
internal fun AlertOptions(state: OnboardingState, onAction: (OnboardingAction) -> Unit) {
    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
        AlertOption.entries.forEach { option ->
            val isEnabled = option in state.enabledAlerts
            AtmosOptionRow(
                title = option.title,
                description = option.description,
                isHighlighted = false,
                modifier = Modifier
                    .fillMaxWidth()
                    .toggleable(
                        value = isEnabled,
                        role = Role.Checkbox,
                        onValueChange = { onAction(OnboardingAction.ToggleAlert(option)) }
                    )
            ) {
                CheckDot(isEnabled)
            }
        }
    }
}