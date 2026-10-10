package com.reservationapp.repository;

import com.reservationapp.entity.Reservation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ReservationRepository extends JpaRepository<Reservation, Long> {

    @Query("""
            SELECT r FROM Reservation r
            JOIN FETCH r.trip
            JOIN FETCH r.seat
            WHERE r.user.id = :userId
            ORDER BY r.createdAt DESC
            """)
    List<Reservation> findByUserIdWithTrip(@Param("userId") Long userId);

    @Query("""
            SELECT r FROM Reservation r
            JOIN FETCH r.trip
            JOIN FETCH r.seat
            JOIN FETCH r.user
            ORDER BY r.createdAt DESC
            """)
    List<Reservation> findAllWithDetails();

    Optional<Reservation> findByIdAndUserId(Long id, Long userId);
}
