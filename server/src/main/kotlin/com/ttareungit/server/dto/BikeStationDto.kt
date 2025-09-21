package com.ttareungit.server.dto

import com.fasterxml.jackson.annotation.JsonProperty

data class SeoulBikeApiResponse(
    @JsonProperty("rentBikeStatus")
    val rentBikeStatus: RentBikeStatus
)

data class RentBikeStatus(
    @JsonProperty("list_total_count")
    val listTotalCount: Int,

    @JsonProperty("RESULT")
    val result: ApiResult,

    @JsonProperty("row")
    val stations: List<BikeStationRaw>
)

data class ApiResult(
    @JsonProperty("CODE")
    val code: String,

    @JsonProperty("MESSAGE")
    val message: String
)

data class BikeStationRaw(
    @JsonProperty("rackTotCnt")
    val rackTotCnt: String,  // 거치대 개수

    @JsonProperty("stationName")
    val stationName: String,  // 보관소명

    @JsonProperty("parkingBikeTotCnt")
    val parkingBikeTotCnt: String,  // 자전거 주차 총건수

    @JsonProperty("shared")
    val shared: String,  // 거치율

    @JsonProperty("stationLatitude")
    val stationLatitude: String,  // 위도

    @JsonProperty("stationLongitude")
    val stationLongitude: String,  // 경도

    @JsonProperty("stationId")
    val stationId: String  // 대여소ID
)

data class BikeStationInfo(
    val stationId: String,
    val stationName: String,
    val availableBikes: Int,
    val totalRacks: Int,
    val latitude: Double,
    val longitude: Double,
    val shared: Double  // 거치율
)