package com.atmos.onboarding.presentation.onBoardingDesign

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.atmos.core.designsystem.components.layout.StepHeader
import com.atmos.core.designsystem.components.textfields.AtmosSearchField
import com.atmos.core.designsystem.theme.extended
import com.atmos.onboarding.presentation.onBoardingDesign.steps.cities.CityOption

@Composable
fun CitiesStep(state: OnboardingState, onAction: (OnboardingAction) -> Unit) {
    StepHeader(
        title = "Choose your saved cities.",
        description = "Search any city worldwide or select quick-add locations below."
    )
    AtmosSearchField(
        query = state.query,
        onQueryChange = { onAction(OnboardingAction.ChangeQuery(it)) },
        placeholder = "Search city or coordinates"
    )
    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
        state.visibleCities.forEach { city ->
            CityOption(
                city = city,
                description = state.descriptionOf(city),
                isSelected = city.id in state.selectedCityIds,
                onToggle = { onAction(OnboardingAction.ToggleCity(city.id)) },
                modifier = Modifier.fillMaxWidth()
            )
        }
        if (state.visibleCities.isEmpty()) {
            Text(
                text = "No cities found",
                color = MaterialTheme.colorScheme.extended.textSecondary,
                style = MaterialTheme.typography.bodyMedium
            )
        }
    }
}