package com.ttareungit.server.service

import com.ttareungit.server.dto.BikeStationInfo
import com.ttareungit.server.dto.SeoulBikeApiResponse
import org.springframework.beans.factory.annotation.Value
import org.springframework.stereotype.Service
import org.springframework.web.client.RestTemplate
import org.springframework.web.client.getForObject

@Service
class BikeStationService(
    private val restTemplate: RestTemplate = RestTemplate()
) {

    @Value("\${seoul.bike.api.key:sample-key}")
    private lateinit var apiKey: String

    private val baseUrl = "http://openapi.seoul.go.kr:8088"

    fun getAllStations(): List<BikeStationInfo> {
        val url = "$baseUrl/$apiKey/json/bikeList/1/1000/"

        return try {
            val response = restTemplate.getForObject<SeoulBikeApiResponse>(url)
            response?.rentBikeStatus?.stations?.map { mapToStationInfo(it) } ?: emptyList()
        } catch (e: Exception) {
            println("Error fetching bike stations: ${e.message}")
            emptyList()
        }
    }

    fun getStationById(stationId: String): BikeStationInfo? {
        return getAllStations().find { it.stationId == stationId }
    }

    fun getStationsByIds(stationIds: List<String>): List<BikeStationInfo> {
        val allStations = getAllStations()
        return stationIds.mapNotNull { id ->
            allStations.find { it.stationId == id }
        }
    }

    private fun mapToStationInfo(raw: com.ttareungit.server.dto.BikeStationRaw): BikeStationInfo {
        return BikeStationInfo(
            stationId = raw.stationId,
            stationName = raw.stationName,
            availableBikes = raw.parkingBikeTotCnt.toIntOrNull() ?: 0,
            totalRacks = raw.rackTotCnt.toIntOrNull() ?: 0,
            latitude = raw.stationLatitude.toDoubleOrNull() ?: 0.0,
            longitude = raw.stationLongitude.toDoubleOrNull() ?: 0.0,
            shared = raw.shared.toDoubleOrNull() ?: 0.0
        )
    }
}