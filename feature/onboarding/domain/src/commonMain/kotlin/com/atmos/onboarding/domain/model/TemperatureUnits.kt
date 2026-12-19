package com.atmos.onboarding.domain.model

import kotlin.math.roundToInt

data class TemperatureUnits(
    val title: String,
    val symbol: String,
    val wind: String,
    val atmosphericPressure: String,
    val visibility: String,
    val precipitation: String
) {
    fun formatTemperature(celsius: Int): String =
        formatDegrees(celsius) + if (this.title == "Metric") "C" else "F"

    fun formatDegrees(celsius: Int): String = when (this.title) {
        "Metric" -> "$celsius°"
        "Imperial" -> "${(celsius * 9 / 5.0 + 32).roundToInt()}°"
        else -> ""
    }
}

val temperatureUnitsList = listOf(
    TemperatureUnits(
        title = "Metric",
        symbol = "°C",
        wind = "km/h",
        atmosphericPressure = "hPa",
        visibility = "km",
        precipitation = "mm"
    ),
    TemperatureUnits(
        title = "Imperial",
        symbol = "°F",
        wind = "mp/h",
        atmosphericPressure = "inHg",
        visibility = "miles",
        precipitation = "in"
    )
)
