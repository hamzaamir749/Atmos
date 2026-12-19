package com.atmos.onboarding.presentation.onBoardingDesign.steps

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp
import com.atmos.core.designsystem.All.AtmosOptionRow
import com.atmos.onboarding.presentation.onBoardingDesign.OnboardingAction
import com.atmos.onboarding.presentation.onBoardingDesign.OnboardingState
import com.atmos.onboarding.presentation.onBoardingDesign.UnitSystem

@Composable
internal fun UnitOptions(
    state: OnboardingState,
    onAction: (OnboardingAction) -> Unit,
    showRainUnit: Boolean = false
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .selectableGroup(),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        UnitSystem.entries.forEach { unit ->
            AtmosOptionRow(
                title = unit.title,
                description = if (showRainUnit) "${unit.details} · ${unit.rainUnit}" else unit.details,
                isHighlighted = unit == state.unit,
                modifier = Modifier
                    .weight(1f)
                    .selectable(
                        selected = unit == state.unit,
                        role = Role.RadioButton,
                        onClick = { onAction(OnboardingAction.SelectUnit(unit)) }
                    )
            )
        }
    }
}