package com.ttareungit.mobile.data.repository

import com.ttareungit.mobile.data.api.ApiClient
import com.ttareungit.mobile.data.model.BikeStation
import com.ttareungit.mobile.data.model.FavoriteStation
import com.ttareungit.mobile.data.model.FavoriteStationCreateRequest
import com.ttareungit.mobile.data.model.FavoriteStationUpdateRequest
import kotlinx.datetime.LocalTime

class BikeStationRepository(
    private val apiClient: ApiClient
) {
    suspend fun getAllStations(): Result<List<BikeStation>> {
        return apiClient.getAllStations()
    }

    suspend fun getStationById(stationId: String): Result<BikeStation> {
        return apiClient.getStationById(stationId)
    }

    suspend fun getFavoriteStations(userId: Long): Result<List<FavoriteStation>> {
        return apiClient.getFavoriteStations(userId)
    }

    suspend fun getCurrentTimeFavoriteStations(userId: Long): Result<List<FavoriteStation>> {
        return apiClient.getCurrentTimeFavoriteStations(userId)
    }

    suspend fun addFavoriteStation(
        userId: Long,
        stationId: String,
        stationName: String,
        displayOrder: Int,
        startTime: LocalTime? = null,
        endTime: LocalTime? = null
    ): Result<FavoriteStation> {
        return apiClient.createFavoriteStation(
            userId = userId,
            request = FavoriteStationCreateRequest(
                stationId = stationId,
                stationName = stationName,
                displayOrder = displayOrder,
                startTime = startTime,
                endTime = endTime
            )
        )
    }

    suspend fun updateFavoriteStation(
        userId: Long,
        stationId: Long,
        request: FavoriteStationUpdateRequest
    ): Result<FavoriteStation> {
        return apiClient.updateFavoriteStation(userId, stationId, request)
    }

    suspend fun deleteFavoriteStation(userId: Long, stationId: Long): Result<Unit> {
        return apiClient.deleteFavoriteStation(userId, stationId)
    }
}