package com.reservationapp.repository;

import com.reservationapp.entity.TransportMode;
import com.reservationapp.entity.Trip;
import com.reservationapp.entity.TripStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface TripRepository extends JpaRepository<Trip, Long> {

    @Query("""
            SELECT t FROM Trip t
            WHERE t.status = :status
              AND (:mode IS NULL OR t.mode = :mode)
              AND (:source IS NULL OR LOWER(t.source) = LOWER(:source))
              AND (:destination IS NULL OR LOWER(t.destination) = LOWER(:destination))
              AND (:fromTs IS NULL OR t.departureAt >= :fromTs)
              AND (:toTs IS NULL OR t.departureAt < :toTs)
            ORDER BY t.departureAt
            """)
    List<Trip> search(
            @Param("mode") TransportMode mode,
            @Param("source") String source,
            @Param("destination") String destination,
            @Param("fromTs") LocalDateTime fromTs,
            @Param("toTs") LocalDateTime toTs,
            @Param("status") TripStatus status
    );
}
