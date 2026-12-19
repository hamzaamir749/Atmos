package com.atmos.onboarding.presentation.onBoardingDesign

import kotlin.collections.copy
import kotlin.ranges.step
import kotlin.math.roundToInt


data class OnboardingState(
    val step: OnboardingStep = OnboardingStep.Units,
    val unit: UnitSystem = UnitSystem.Metric,
    val query: String = "",
    val cities: List<City> = sampleCities,
    // The first selected city is the primary one
    val selectedCityIds: List<String> = listOf("berlin", "munich"),
    val enabledAlerts: Set<AlertOption> = AlertOption.entries.toSet()
) {
    val visibleCities: List<City>
        get() {
            val text = query.trim()
            return cities.filter {
                it.name.contains(text, ignoreCase = true) ||
                        it.coordinates.contains(text, ignoreCase = true)
            }
        }

    val selectedCities: List<City>
        get() = selectedCityIds.mapNotNull { id -> cities.find { it.id == id } }
}
fun OnboardingState.descriptionOf(city: City): String {
    if (city.id !in selectedCityIds) return city.coordinates
    val label = if (city.id == selectedCityIds.first()) "Primary" else "Saved"
    val temperature = city.temperatureCelsius?.let { unit.formatTemperature(it) }
    return listOfNotNull(label, temperature).joinToString(" · ")
}




enum class OnboardingStep {
    Units, Cities, Alerts;

    fun next(): OnboardingStep = entries.getOrElse(ordinal + 1) { this }
    fun previous(): OnboardingStep = entries.getOrElse(ordinal - 1) { this }
}

enum class UnitSystem(val title: String, val details: String, val rainUnit: String) {
    Metric("Metric", "°C · km/h · hPa", "mm"),
    Imperial("Imperial", "°F · mph · inHg", "in");

    fun formatTemperature(celsius: Int): String =
        formatDegrees(celsius) + if (this == Metric) "C" else "F"

    fun formatDegrees(celsius: Int): String = when (this) {
        Metric -> "$celsius°"
        Imperial -> "${(celsius * 9 / 5.0 + 32).roundToInt()}°"
    }
}

enum class AlertOption(val title: String, val description: String) {
    SevereWeather("Severe Weather Advisories", "Official DWD & regional alerts"),
    MorningDigest("Morning Forecast Digest", "Daily 07:30 CET summary"),
    OfflineCache("Offline Forecast Cache", "Auto-sync 48h data")
}

data class City(
    val id: String,
    val name: String,
    val coordinates: String,
    val temperatureCelsius: Int? = null,
    val condition: String? = null
) {
    val shortName: String get() = name.substringBefore(",")
}


fun OnboardingState.reduce(action: OnboardingAction): OnboardingState = when (action) {
    is OnboardingAction.SelectUnit -> copy(unit = action.unit)
    is OnboardingAction.ChangeQuery -> copy(query = action.query)
    is OnboardingAction.ToggleCity -> copy(
        selectedCityIds = if (action.cityId in selectedCityIds) {
            selectedCityIds - action.cityId
        } else {
            selectedCityIds + action.cityId
        }
    )

    is OnboardingAction.ToggleAlert -> copy(
        enabledAlerts = if (action.option in enabledAlerts) {
            enabledAlerts - action.option
        } else {
            enabledAlerts + action.option
        }
    )

    OnboardingAction.EnableLocation,
    OnboardingAction.Continue -> copy(step = step.next())

    OnboardingAction.Back -> copy(step = step.previous())
    OnboardingAction.UseGps,
    OnboardingAction.Skip,
    OnboardingAction.Finish,
    OnboardingAction.ToggleTheme -> this
}

// Sample data: replace with your repository
val sampleCities = listOf(
    City("berlin", "Berlin, Germany", "52.52°N · 13.41°E", 9, "Cloudy"),
    City("munich", "Munich, Germany", "48.14°N · 11.58°E", 6, "Light Rain"),
    City("hamburg", "Hamburg, Germany", "53.55°N · 10.00°E"),
    City("tokyo", "Tokyo, Japan", "35.68°N · 139.65°E")
)