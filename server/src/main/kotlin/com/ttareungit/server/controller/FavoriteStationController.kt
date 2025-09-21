package com.ttareungit.server.controller

import com.ttareungit.server.dto.FavoriteStationCreateRequest
import com.ttareungit.server.dto.FavoriteStationResponse
import com.ttareungit.server.dto.FavoriteStationUpdateRequest
import com.ttareungit.server.service.FavoriteStationService
import jakarta.validation.Valid
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/favorite-stations")
class FavoriteStationController(
    private val favoriteStationService: FavoriteStationService
) {

    @PostMapping
    fun createFavoriteStation(
        @RequestParam userId: Long,
        @Valid @RequestBody request: FavoriteStationCreateRequest
    ): ResponseEntity<FavoriteStationResponse> {
        return try {
            val response = favoriteStationService.createFavoriteStation(userId, request)
            ResponseEntity.status(HttpStatus.CREATED).body(response)
        } catch (e: IllegalArgumentException) {
            ResponseEntity.badRequest().build()
        }
    }

    @GetMapping
    fun getFavoriteStations(@RequestParam userId: Long): ResponseEntity<List<FavoriteStationResponse>> {
        return try {
            val stations = favoriteStationService.getFavoriteStations(userId)
            ResponseEntity.ok(stations)
        } catch (e: IllegalArgumentException) {
            ResponseEntity.badRequest().build()
        }
    }

    @GetMapping("/current-time")
    fun getCurrentTimeFavoriteStations(@RequestParam userId: Long): ResponseEntity<List<FavoriteStationResponse>> {
        return try {
            val stations = favoriteStationService.getCurrentTimeFavoriteStations(userId)
            ResponseEntity.ok(stations)
        } catch (e: IllegalArgumentException) {
            ResponseEntity.badRequest().build()
        }
    }

    @PutMapping("/{stationId}")
    fun updateFavoriteStation(
        @RequestParam userId: Long,
        @PathVariable stationId: Long,
        @Valid @RequestBody request: FavoriteStationUpdateRequest
    ): ResponseEntity<FavoriteStationResponse> {
        return try {
            val response = favoriteStationService.updateFavoriteStation(userId, stationId, request)
            ResponseEntity.ok(response)
        } catch (e: IllegalArgumentException) {
            ResponseEntity.badRequest().build()
        }
    }

    @DeleteMapping("/{stationId}")
    fun deleteFavoriteStation(
        @RequestParam userId: Long,
        @PathVariable stationId: Long
    ): ResponseEntity<Void> {
        return try {
            favoriteStationService.deleteFavoriteStation(userId, stationId)
            ResponseEntity.noContent().build()
        } catch (e: IllegalArgumentException) {
            ResponseEntity.badRequest().build()
        }
    }
}