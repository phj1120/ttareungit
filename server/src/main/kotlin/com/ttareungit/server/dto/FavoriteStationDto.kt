package com.ttareungit.server.dto

import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.NotNull
import jakarta.validation.constraints.PositiveOrZero
import java.time.LocalTime

data class FavoriteStationCreateRequest(
    @field:NotBlank(message = "보관소 ID는 필수입니다")
    val stationId: String,

    @field:NotBlank(message = "보관소 이름은 필수입니다")
    val stationName: String,

    @field:NotNull(message = "표시 순서는 필수입니다")
    @field:PositiveOrZero(message = "표시 순서는 0 이상이어야 합니다")
    val displayOrder: Int,

    val startTime: LocalTime? = null,

    val endTime: LocalTime? = null
)

data class FavoriteStationUpdateRequest(
    val stationName: String? = null,
    val displayOrder: Int? = null,
    val startTime: LocalTime? = null,
    val endTime: LocalTime? = null,
    val isActive: Boolean? = null
)

data class FavoriteStationResponse(
    val id: Long,
    val stationId: String,
    val stationName: String,
    val displayOrder: Int,
    val startTime: LocalTime?,
    val endTime: LocalTime?,
    val isActive: Boolean,
    val bikeCount: Int? = null // 실시간 따릉이 개수 (API에서 가져올 데이터)
)