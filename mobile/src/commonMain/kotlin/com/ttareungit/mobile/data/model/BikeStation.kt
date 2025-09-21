package com.ttareungit.mobile.data.model

import kotlinx.serialization.Serializable
import kotlinx.datetime.LocalTime

@Serializable
data class BikeStation(
    val stationId: String,
    val stationName: String,
    val availableBikes: Int,
    val totalRacks: Int,
    val latitude: Double,
    val longitude: Double,
    val shared: Double
)

@Serializable
data class FavoriteStation(
    val id: Long,
    val stationId: String,
    val stationName: String,
    val displayOrder: Int,
    val startTime: LocalTime? = null,
    val endTime: LocalTime? = null,
    val isActive: Boolean,
    val bikeCount: Int? = null
)

@Serializable
data class FavoriteStationCreateRequest(
    val stationId: String,
    val stationName: String,
    val displayOrder: Int,
    val startTime: LocalTime? = null,
    val endTime: LocalTime? = null
)

@Serializable
data class FavoriteStationUpdateRequest(
    val stationName: String? = null,
    val displayOrder: Int? = null,
    val startTime: LocalTime? = null,
    val endTime: LocalTime? = null,
    val isActive: Boolean? = null
)