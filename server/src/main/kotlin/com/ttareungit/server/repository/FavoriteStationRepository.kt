package com.ttareungit.server.repository

import com.ttareungit.server.entity.FavoriteStation
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.jpa.repository.Query
import org.springframework.stereotype.Repository
import java.time.LocalTime

@Repository
interface FavoriteStationRepository : JpaRepository<FavoriteStation, Long> {
    fun findByUserIdAndIsActiveOrderByDisplayOrder(userId: Long, isActive: Boolean = true): List<FavoriteStation>

    @Query("""
        SELECT f FROM FavoriteStation f
        WHERE f.user.id = :userId
        AND f.isActive = true
        AND (f.startTime IS NULL OR f.startTime <= :currentTime)
        AND (f.endTime IS NULL OR f.endTime >= :currentTime)
        ORDER BY f.displayOrder
    """)
    fun findActiveStationsForCurrentTime(userId: Long, currentTime: LocalTime): List<FavoriteStation>
}