package com.reservationapp.service;

import com.reservationapp.dto.SeatDto;
import com.reservationapp.dto.TripDto;
import com.reservationapp.dto.TripRequest;
import com.reservationapp.entity.*;
import com.reservationapp.exception.ApiException;
import com.reservationapp.repository.SeatRepository;
import com.reservationapp.repository.TripRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class TripService {

    private static final Logger log = LoggerFactory.getLogger(TripService.class);

    private final TripRepository tripRepository;
    private final SeatRepository seatRepository;

    public TripService(TripRepository tripRepository, SeatRepository seatRepository) {
        this.tripRepository = tripRepository;
        this.seatRepository = seatRepository;
    }

    public List<TripDto> listAll() {
        return tripRepository.findAll().stream().map(this::toSummary).toList();
    }

    public List<TripDto> search(TransportMode mode, String source, String destination, LocalDate date) {
        String src = blankToNull(source);
        String dest = blankToNull(destination);
        LocalDateTime from = date == null ? null : date.atStartOfDay();
        LocalDateTime to = date == null ? null : date.plusDays(1).atStartOfDay();
        return tripRepository.search(mode, src, dest, from, to, TripStatus.ACTIVE).stream()
                .map(this::toSummary)
                .toList();
    }

    public TripDto getWithSeats(Long id) {
        Trip trip = getTrip(id);
        TripDto dto = toSummary(trip);
        dto.setSeats(seatRepository.findByTripIdOrderBySeatNumberAsc(id).stream().map(SeatDto::from).toList());
        return dto;
    }

    public Trip getTrip(Long id) {
        return tripRepository.findById(id).orElseThrow(() -> new ApiException(404, "Trip not found"));
    }

    @Transactional
    public TripDto create(TripRequest request) {
        Trip trip = apply(new Trip(), request);
        trip.setStatus(request.getStatus() == null ? TripStatus.ACTIVE : request.getStatus());
        Trip saved = tripRepository.save(trip);
        generateSeats(saved);
        log.info("Admin created trip {} {}", saved.getMode(), saved.getTripCode());
        return toSummary(saved);
    }

    @Transactional
    public TripDto update(Long id, TripRequest request) {
        Trip trip = getTrip(id);
        int oldCapacity = trip.getSeatCapacity();
        apply(trip, request);
        if (request.getStatus() != null) {
            trip.setStatus(request.getStatus());
        }
        Trip saved = tripRepository.save(trip);
        if (saved.getSeatCapacity() != oldCapacity) {
            seatRepository.deleteByTripId(saved.getId());
            generateSeats(saved);
        }
        log.info("Admin updated trip {}", saved.getId());
        return toSummary(saved);
    }

    @Transactional
    public void delete(Long id) {
        Trip trip = getTrip(id);
        trip.setStatus(TripStatus.CANCELLED);
        tripRepository.save(trip);
        log.info("Admin cancelled trip {}", id);
    }

    public void generateSeats(Trip trip) {
        SeatClass seatClass = switch (trip.getMode()) {
            case FLIGHT -> SeatClass.BUSINESS;
            case TRAIN -> SeatClass.SLEEPER;
            default -> SeatClass.STANDARD;
        };
        List<Seat> seats = new ArrayList<>();
        for (int i = 1; i <= trip.getSeatCapacity(); i++) {
            Seat seat = new Seat();
            seat.setTrip(trip);
            seat.setSeatNumber(String.valueOf(i));
            seat.setSeatClass(seatClass);
            seat.setStatus(SeatStatus.AVAILABLE);
            seats.add(seat);
        }
        seatRepository.saveAll(seats);
    }

    private TripDto toSummary(Trip trip) {
        long available = seatRepository.countByTripIdAndStatus(trip.getId(), SeatStatus.AVAILABLE);
        return TripDto.from(trip, available);
    }

    private Trip apply(Trip trip, TripRequest request) {
        trip.setMode(request.getMode());
        trip.setOperatorName(request.getOperatorName());
        trip.setTripCode(request.getTripCode());
        trip.setSource(request.getSource());
        trip.setDestination(request.getDestination());
        trip.setDepartureAt(request.getDepartureAt());
        trip.setArrivalAt(request.getArrivalAt());
        trip.setFare(request.getFare());
        trip.setSeatCapacity(request.getSeatCapacity());
        return trip;
    }

    private String blankToNull(String value) {
        if (value == null || value.isBlank()) {
            return null;
        }
        return value.trim();
    }
}
