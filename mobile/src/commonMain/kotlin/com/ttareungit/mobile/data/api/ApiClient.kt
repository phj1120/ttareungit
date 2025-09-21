package com.ttareungit.mobile.data.api

import com.ttareungit.mobile.data.model.*
import io.ktor.client.*
import io.ktor.client.call.*
import io.ktor.client.plugins.contentnegotiation.*
import io.ktor.client.request.*
import io.ktor.http.*
import io.ktor.serialization.kotlinx.json.*
import kotlinx.serialization.json.Json

class ApiClient {
    private val baseUrl = "http://localhost:8080/api"

    private val httpClient = HttpClient {
        install(ContentNegotiation) {
            json(Json {
                ignoreUnknownKeys = true
                isLenient = true
            })
        }
    }

    // Auth APIs
    suspend fun register(request: UserRegisterRequest): Result<User> = runCatching {
        httpClient.post("$baseUrl/auth/register") {
            contentType(ContentType.Application.Json)
            setBody(request)
        }.body()
    }

    suspend fun login(request: UserLoginRequest): Result<User> = runCatching {
        httpClient.post("$baseUrl/auth/login") {
            contentType(ContentType.Application.Json)
            setBody(request)
        }.body()
    }

    // Favorite Station APIs
    suspend fun getFavoriteStations(userId: Long): Result<List<FavoriteStation>> = runCatching {
        httpClient.get("$baseUrl/favorite-stations") {
            parameter("userId", userId)
        }.body()
    }

    suspend fun getCurrentTimeFavoriteStations(userId: Long): Result<List<FavoriteStation>> = runCatching {
        httpClient.get("$baseUrl/favorite-stations/current-time") {
            parameter("userId", userId)
        }.body()
    }

    suspend fun createFavoriteStation(
        userId: Long,
        request: FavoriteStationCreateRequest
    ): Result<FavoriteStation> = runCatching {
        httpClient.post("$baseUrl/favorite-stations") {
            parameter("userId", userId)
            contentType(ContentType.Application.Json)
            setBody(request)
        }.body()
    }

    suspend fun updateFavoriteStation(
        userId: Long,
        stationId: Long,
        request: FavoriteStationUpdateRequest
    ): Result<FavoriteStation> = runCatching {
        httpClient.put("$baseUrl/favorite-stations/$stationId") {
            parameter("userId", userId)
            contentType(ContentType.Application.Json)
            setBody(request)
        }.body()
    }

    suspend fun deleteFavoriteStation(userId: Long, stationId: Long): Result<Unit> = runCatching {
        httpClient.delete("$baseUrl/favorite-stations/$stationId") {
            parameter("userId", userId)
        }
    }

    // Bike Station APIs
    suspend fun getAllStations(): Result<List<BikeStation>> = runCatching {
        httpClient.get("$baseUrl/stations/public/all").body()
    }

    suspend fun getStationById(stationId: String): Result<BikeStation> = runCatching {
        httpClient.get("$baseUrl/stations/public/$stationId").body()
    }

    suspend fun getStationsByIds(stationIds: List<String>): Result<List<BikeStation>> = runCatching {
        httpClient.post("$baseUrl/stations/public/by-ids") {
            contentType(ContentType.Application.Json)
            setBody(stationIds)
        }.body()
    }
}