package com.atmos.onboarding.presentation.onBoardingDesign.steps.cities

import androidx.compose.foundation.layout.size
import androidx.compose.foundation.selection.toggleable
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp
import com.atmos.core.designsystem.All.AtmosOptionRow
import com.atmos.core.designsystem.components.brand.AtmosIcons
import com.atmos.core.designsystem.theme.extended
import com.atmos.onboarding.presentation.onBoardingDesign.City

@Composable
fun CityOption(
    city: City,
    description: String,
    isSelected: Boolean,
    onToggle: () -> Unit,
    modifier: Modifier = Modifier
) {
    val extended = MaterialTheme.colorScheme.extended

    AtmosOptionRow(
        title = city.name,
        description = description,
        isHighlighted = isSelected,
        modifier = modifier.toggleable(
            value = isSelected,
            role = Role.Checkbox,
            onValueChange = { onToggle() }
        )
    ) {
        Icon(
            imageVector = if (isSelected) AtmosIcons.CheckCircle else AtmosIcons.AddCircle,
            contentDescription = null,
            modifier = Modifier.size(22.dp),
            tint = if (isSelected) extended.onSelectedContainer else extended.textSecondary
        )
    }
}