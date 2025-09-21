package com.ttareungit.server.controller

import com.ttareungit.server.dto.BikeStationInfo
import com.ttareungit.server.service.BikeStationService
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/stations")
class BikeStationController(
    private val bikeStationService: BikeStationService
) {

    @GetMapping("/public/all")
    fun getAllStations(): ResponseEntity<List<BikeStationInfo>> {
        val stations = bikeStationService.getAllStations()
        return ResponseEntity.ok(stations)
    }

    @GetMapping("/public/{stationId}")
    fun getStationById(@PathVariable stationId: String): ResponseEntity<BikeStationInfo> {
        val station = bikeStationService.getStationById(stationId)
        return if (station != null) {
            ResponseEntity.ok(station)
        } else {
            ResponseEntity.notFound().build()
        }
    }

    @PostMapping("/public/by-ids")
    fun getStationsByIds(@RequestBody stationIds: List<String>): ResponseEntity<List<BikeStationInfo>> {
        val stations = bikeStationService.getStationsByIds(stationIds)
        return ResponseEntity.ok(stations)
    }
}