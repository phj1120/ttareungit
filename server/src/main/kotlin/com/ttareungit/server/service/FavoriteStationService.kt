package com.ttareungit.server.service

import com.ttareungit.server.dto.FavoriteStationCreateRequest
import com.ttareungit.server.dto.FavoriteStationResponse
import com.ttareungit.server.dto.FavoriteStationUpdateRequest
import com.ttareungit.server.entity.FavoriteStation
import com.ttareungit.server.repository.FavoriteStationRepository
import com.ttareungit.server.repository.UserRepository
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import java.time.LocalTime

@Service
@Transactional
class FavoriteStationService(
    private val favoriteStationRepository: FavoriteStationRepository,
    private val userRepository: UserRepository,
    private val bikeStationService: BikeStationService
) {

    fun createFavoriteStation(userId: Long, request: FavoriteStationCreateRequest): FavoriteStationResponse {
        val user = userRepository.findById(userId)
            .orElseThrow { IllegalArgumentException("존재하지 않는 사용자입니다") }

        val favoriteStation = FavoriteStation(
            stationId = request.stationId,
            stationName = request.stationName,
            displayOrder = request.displayOrder,
            startTime = request.startTime,
            endTime = request.endTime,
            user = user
        )

        val saved = favoriteStationRepository.save(favoriteStation)
        return mapToResponse(saved)
    }

    @Transactional(readOnly = true)
    fun getFavoriteStations(userId: Long): List<FavoriteStationResponse> {
        val favoriteStations = favoriteStationRepository.findByUserIdAndIsActiveOrderByDisplayOrder(userId)
        return enrichWithBikeData(favoriteStations)
    }

    @Transactional(readOnly = true)
    fun getCurrentTimeFavoriteStations(userId: Long): List<FavoriteStationResponse> {
        val currentTime = LocalTime.now()
        val favoriteStations = favoriteStationRepository.findActiveStationsForCurrentTime(userId, currentTime)
        return enrichWithBikeData(favoriteStations)
    }

    private fun enrichWithBikeData(favoriteStations: List<FavoriteStation>): List<FavoriteStationResponse> {
        val stationIds = favoriteStations.map { it.stationId }
        val bikeStations = bikeStationService.getStationsByIds(stationIds)

        return favoriteStations.map { favorite ->
            val bikeStation = bikeStations.find { it.stationId == favorite.stationId }
            mapToResponse(favorite, bikeStation?.availableBikes)
        }
    }

    fun updateFavoriteStation(
        userId: Long,
        stationId: Long,
        request: FavoriteStationUpdateRequest
    ): FavoriteStationResponse {
        val station = favoriteStationRepository.findById(stationId)
            .orElseThrow { IllegalArgumentException("존재하지 않는 즐겨찾기 보관소입니다") }

        if (station.user.id != userId) {
            throw IllegalArgumentException("권한이 없습니다")
        }

        val updated = station.copy(
            stationName = request.stationName ?: station.stationName,
            displayOrder = request.displayOrder ?: station.displayOrder,
            startTime = request.startTime ?: station.startTime,
            endTime = request.endTime ?: station.endTime,
            isActive = request.isActive ?: station.isActive
        )

        val saved = favoriteStationRepository.save(updated)
        return mapToResponse(saved)
    }

    fun deleteFavoriteStation(userId: Long, stationId: Long) {
        val station = favoriteStationRepository.findById(stationId)
            .orElseThrow { IllegalArgumentException("존재하지 않는 즐겨찾기 보관소입니다") }

        if (station.user.id != userId) {
            throw IllegalArgumentException("권한이 없습니다")
        }

        favoriteStationRepository.delete(station)
    }

    private fun mapToResponse(station: FavoriteStation, bikeCount: Int? = null): FavoriteStationResponse {
        return FavoriteStationResponse(
            id = station.id,
            stationId = station.stationId,
            stationName = station.stationName,
            displayOrder = station.displayOrder,
            startTime = station.startTime,
            endTime = station.endTime,
            isActive = station.isActive,
            bikeCount = bikeCount
        )
    }
}