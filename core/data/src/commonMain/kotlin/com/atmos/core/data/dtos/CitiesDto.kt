package com.atmos.core.data.dtos

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class CitiesDto(
    val country: String? = null,
    @SerialName("country_code")
    val countryCode: String? = null,
    val state: String? = null,
    val city: String? = null,
    val lon: Double,
    val lat: Double,
    val name: String? = null
)




@Serializable
data class LocationResponse(
    val results: List<LocationResult>,
    val query: LocationQuery? = null
)

@Serializable
data class LocationResult(
    val country: String? = null,

    @SerialName("country_code")
    val countryCode: String? = null,

    val state: String? = null,
    val city: String? = null,
    val lon: Double,
    val lat: Double,
    val name: String? = null
)

@Serializable
data class LocationQuery(
    val text: String? = null
)