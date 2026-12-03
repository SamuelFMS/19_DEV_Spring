package com.fms.SalleDeReu.dao;

import com.fms.SalleDeReu.entities.SalleReunion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

public interface SalleReunionRepository extends JpaRepository<SalleReunion, Long> {
    @Query("""
    SELECT sr FROM SalleReunion sr
    WHERE sr.id NOT IN (
        SELECT r.salleReunion.id
        FROM Reservation r
        WHERE r.date = :date
        AND r.startTime < :endTime
        AND r.endTime > :startTime
    )
    """)
    List<SalleReunion> findAvailableRooms(
            @Param("date") LocalDate date,
            @Param("startTime") LocalTime startTime,
            @Param("endTime") LocalTime endTime);
}