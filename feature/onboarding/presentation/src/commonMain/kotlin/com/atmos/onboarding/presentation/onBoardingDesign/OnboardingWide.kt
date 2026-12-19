package com.atmos.onboarding.presentation.onBoardingDesign

import androidx.compose.animation.AnimatedContent
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.atmos.core.designsystem.All.AtmosButton
import com.atmos.core.designsystem.All.AtmosButtonStyle
import com.atmos.core.designsystem.All.AtmosStepIndicator
import com.atmos.core.designsystem.components.brand.AtmosIcons
import com.atmos.core.designsystem.components.layout.StepHeader
import com.atmos.core.designsystem.components.textfields.AtmosSearchField
import com.atmos.core.designsystem.theme.extended
import com.atmos.onboarding.presentation.onBoardingDesign.steps.alert.AlertOptions
import com.atmos.onboarding.presentation.onBoardingDesign.steps.cities.CityOption
import com.atmos.onboarding.presentation.onBoardingDesign.steps.UnitOptions


private val ContentMaxWidth = 1024.dp
private val CardAccent = Color(0xFFC3E5FB)
private val CardTile = Color(0xFF111727)
private val CardDivider = Color(0xFF2B364A)

/** Desktop and web layout. */
@Composable
internal fun WideOnboarding(
    state: OnboardingState,
    isDarkTheme: Boolean,
    onAction: (OnboardingAction) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .safeDrawingPadding()
            .padding(horizontal = 48.dp, vertical = 24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        TopBar(
            isDarkTheme = isDarkTheme,
            onAction = onAction,
            modifier = Modifier.widthIn(max = ContentMaxWidth),
            title = "Atmos Weather",
            skipText = "Skip setup"
        )

        AnimatedContent(
            targetState = state.step,
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),
            label = "wideOnboardingStep"
        ) { step ->
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState()),
                contentAlignment = Alignment.Center
            ) {
                Row(
                    modifier = Modifier
                        .widthIn(max = ContentMaxWidth)
                        .fillMaxWidth()
                        .padding(vertical = 24.dp),
                    horizontalArrangement = Arrangement.spacedBy(32.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(
                        modifier = Modifier.weight(1f),
                        verticalArrangement = Arrangement.spacedBy(20.dp)
                    ) {
                        AtmosStepIndicator(
                            current = step.ordinal + 1,
                            total = OnboardingStep.entries.size
                        )
                        when (step) {
                            OnboardingStep.Units -> WideUnitsStep(state, onAction)
                            OnboardingStep.Cities -> WideCitiesStep(state, onAction)
                            OnboardingStep.Alerts -> WideAlertsStep(state, onAction)
                        }
                    }
                    Box(Modifier.weight(1f)) {
                        when (step) {
                            OnboardingStep.Units -> HomePreviewCard(state.unit)
                            OnboardingStep.Cities -> LocationListCard(state)
                            OnboardingStep.Alerts -> SetupSummaryCard(state)
                        }
                    }
                }
            }
        }

        Footer(state.step)
    }
}

// ---------- Left side ----------

@Composable
private fun WideUnitsStep(state: OnboardingState, onAction: (OnboardingAction) -> Unit) {
    StepHeader(
        title = "Meteorological clarity,\npowered by Open-Meteo.",
        description = "Get hyper-local forecasts, air quality, and multi-model comparisons " +
                "without tracking or clutter. Choose your preferred units and primary location to begin."
    )
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        SmallLabel("Preferred Measurement System")
        UnitOptions(
            state,
            onAction,
            showRainUnit = true
        )
    }
    ButtonRow {
        AtmosButton(
            text = "Enable Location & Continue",
            onClick = { onAction(OnboardingAction.EnableLocation) },
            leadingIcon = AtmosIcons.Location
        )
        AtmosButton(
            text = "Choose City Manually",
            onClick = { onAction(OnboardingAction.Continue) },
            style = AtmosButtonStyle.Secondary
        )
    }
}

@Composable
private fun WideCitiesStep(state: OnboardingState, onAction: (OnboardingAction) -> Unit) {
    StepHeader(
        title = "Choose your primary city and saved places.",
        description = "Search any location worldwide via Open-Meteo Geocoding " +
                "or pick from quick-add cities below."
    )
    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        AtmosSearchField(
            query = state.query,
            onQueryChange = { onAction(OnboardingAction.ChangeQuery(it)) },
            placeholder = "Search city, region, or airport code",
            modifier = Modifier.weight(1f)
        )
        AtmosButton(
            text = "GPS",
            onClick = { onAction(OnboardingAction.UseGps) },
            style = AtmosButtonStyle.Secondary,
            leadingIcon = AtmosIcons.Location
        )
    }
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        SmallLabel("Suggested Cities")
        state.visibleCities.chunked(2).forEach { rowCities ->
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                rowCities.forEach { city ->
                    CityOption(
                        city = city,
                        description = state.wideDescriptionOf(city),
                        isSelected = city.id in state.selectedCityIds,
                        onToggle = { onAction(OnboardingAction.ToggleCity(city.id)) },
                        modifier = Modifier.weight(1f)
                    )
                }
                if (rowCities.size == 1) Spacer(Modifier.weight(1f))
            }
        }
        if (state.visibleCities.isEmpty()) SmallLabel("No cities found")
    }
    ButtonRow {
        BackButton(onAction)
        AtmosButton(
            text = "Continue to Alerts",
            onClick = { onAction(OnboardingAction.Continue) },
            enabled = state.selectedCityIds.isNotEmpty(),
            trailingIcon = AtmosIcons.ArrowRight
        )
    }
}

@Composable
private fun WideAlertsStep(state: OnboardingState, onAction: (OnboardingAction) -> Unit) {
    StepHeader(
        title = "Stay informed with smart\nalerts and offline sync.",
        description = "Choose which notifications matter to you and keep 48-hour forecasts " +
                "cached when you travel offline."
    )
    AlertOptions(state, onAction)
    ButtonRow {
        BackButton(onAction)
        AtmosButton(
            text = "Finish & Open Atmos",
            onClick = { onAction(OnboardingAction.Finish) },
            trailingIcon = AtmosIcons.Check
        )
    }
}

@Composable
private fun BackButton(onAction: (OnboardingAction) -> Unit) {
    AtmosButton(
        text = "Back",
        onClick = { onAction(OnboardingAction.Back) },
        style = AtmosButtonStyle.Secondary,
        leadingIcon = AtmosIcons.ArrowLeft
    )
}

/** Wraps onto a second line if the window is narrow. */
@Composable
private fun ButtonRow(content: @Composable () -> Unit) {
    FlowRow(
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        content()
    }
}

@Composable
private fun SmallLabel(text: String) {
    Text(
        text = text,
        color = MaterialTheme.colorScheme.extended.textSecondary,
        style = MaterialTheme.typography.labelMedium
    )
}

// ---------- Right side: dark in both themes ----------

@Composable
private fun HomePreviewCard(unit: UnitSystem) {
    InfoCard("Sample Home View", "Berlin, Germany", AtmosIcons.PartlyCloudy) {
        Row(
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            verticalAlignment = Alignment.Bottom
        ) {
            Text(
                text = unit.formatTemperature(9),
                color = Color.White,
                style = MaterialTheme.typography.displayMedium,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = "Cloudy · H: ${unit.formatDegrees(11)} / L: ${unit.formatDegrees(5)}",
                modifier = Modifier.padding(bottom = 8.dp),
                color = CardAccent,
                style = MaterialTheme.typography.bodyMedium
            )
        }
        Box(
            Modifier
                .fillMaxWidth()
                .height(1.dp)
                .background(CardDivider)
        )
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            InfoTile("Models", "ICON · ECMWF", Modifier.weight(1f))
            InfoTile("Air Quality", "EAQI 24", Modifier.weight(1f))
            InfoTile("Offline", "Auto-sync", Modifier.weight(1f))
        }
    }
}

@Composable
private fun LocationListCard(state: OnboardingState) {
    val cities = state.selectedCities
    val shownCities = cities.take(4)
    val title = if (cities.size == 1) "1 City Selected" else "${cities.size} Cities Selected"

    InfoCard("Your Location List", title, AtmosIcons.GlobeSearch) {
        if (cities.isNotEmpty()) {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                shownCities.forEachIndexed { index, city ->
                    LocationTile(city, state.unit, isPrimary = index == 0)
                }
                if (cities.size > shownCities.size) {
                    CardNote("+${cities.size - shownCities.size} more")
                }
            }
        }
        CardNote("You can reorder, compare, or add up to 12 saved locations anytime from the Explore tab.")
    }
}

@Composable
private fun LocationTile(city: City, unit: UnitSystem, isPrimary: Boolean) {
    val label = if (isPrimary) "Primary Location" else "Saved Location"

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(CardTile)
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Text(
                text = city.name,
                color = Color.White,
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.SemiBold
            )
            Text(
                text = listOfNotNull(label, city.condition).joinToString(" · "),
                color = CardAccent,
                style = MaterialTheme.typography.bodySmall
            )
        }
        Text(
            text = city.temperatureCelsius?.let { unit.formatTemperature(it) } ?: "–",
            color = Color.White,
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold
        )
    }
}

@Composable
private fun SetupSummaryCard(state: OnboardingState) {
    val cityNames = state.selectedCities.map { it.shortName }
    val alerts = listOfNotNull(
        "Severe".takeIf { AlertOption.SevereWeather in state.enabledAlerts },
        "07:30".takeIf { AlertOption.MorningDigest in state.enabledAlerts }
    ).joinToString(" + ").ifEmpty { "Off" }
    val offline = if (AlertOption.OfflineCache in state.enabledAlerts) "48h Auto-cache" else "Off"

    InfoCard("Setup Summary", "Ready for ${cityNames.firstOrNull() ?: "Atmos"}", AtmosIcons.Verified) {
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                InfoTile("Units", state.unit.details, Modifier.weight(1f))
                InfoTile("Saved Cities", cityNames.joinToString(), Modifier.weight(1f))
            }
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                InfoTile("Alerts", alerts, Modifier.weight(1f))
                InfoTile("Offline Sync", offline, Modifier.weight(1f))
            }
        }
        CardNote("All preferences can be adjusted anytime in Settings.")
    }
}

@Composable
private fun InfoCard(
    label: String,
    title: String,
    icon: ImageVector,
    content: @Composable ColumnScope.() -> Unit
) {
    val shape = RoundedCornerShape(24.dp)

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(shape)
            .background(Brush.linearGradient(listOf(Color(0xFF141D2F), Color(0xFF1A253B))))
            .border(1.dp, Color(0xFF20293A), shape)
            .padding(32.dp),
        verticalArrangement = Arrangement.spacedBy(24.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Column(Modifier.weight(1f)) {
                Text(label, color = CardAccent, style = MaterialTheme.typography.labelMedium)
                Text(
                    text = title,
                    color = Color.White,
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.SemiBold
                )
            }
            Icon(
                imageVector = icon,
                contentDescription = null,
                modifier = Modifier.size(36.dp),
                tint = CardAccent
            )
        }
        content()
    }
}

@Composable
private fun InfoTile(label: String, value: String, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .background(CardTile)
            .padding(horizontal = 12.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        Text(label, color = CardAccent, style = MaterialTheme.typography.bodySmall)
        Text(
            text = value,
            color = Color.White,
            style = MaterialTheme.typography.titleSmall,
            fontWeight = FontWeight.SemiBold,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
    }
}

@Composable
private fun CardNote(text: String) {
    Text(text, color = CardAccent, style = MaterialTheme.typography.bodySmall)
}

// ---------- Footer ----------

@Composable
private fun Footer(step: OnboardingStep) {
    Row(
        modifier = Modifier
            .widthIn(max = ContentMaxWidth)
            .fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        SmallLabel(
            if (step == OnboardingStep.Cities) {
                "Open-Meteo Geocoding API · Worldwide Coverage"
            } else {
                "Open-Meteo Weather, Air Quality, Marine & Flood APIs"
            }
        )
        SmallLabel("Privacy-first · No ad tracking")
    }
}

private fun OnboardingState.wideDescriptionOf(city: City): String {
    if (city.id !in selectedCityIds) return city.coordinates
    val label = if (city.id == selectedCityIds.first()) "Primary" else "Saved"
    return "${city.coordinates.substringBefore(" · ")} · $label"
}

