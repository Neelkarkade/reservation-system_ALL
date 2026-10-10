package com.reservationapp.service;

import com.reservationapp.dto.BookReservationRequest;
import com.reservationapp.dto.PaymentDto;
import com.reservationapp.dto.ReservationDto;
import com.reservationapp.dto.SimulatePaymentRequest;
import com.reservationapp.entity.*;
import com.reservationapp.exception.ApiException;
import com.reservationapp.repository.PaymentRepository;
import com.reservationapp.repository.ReservationRepository;
import com.reservationapp.repository.SeatRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
public class ReservationService {

    private static final Logger log = LoggerFactory.getLogger(ReservationService.class);

    private final ReservationRepository reservationRepository;
    private final SeatRepository seatRepository;
    private final TripService tripService;
    private final PaymentRepository paymentRepository;
    private final NotificationService notificationService;

    public ReservationService(ReservationRepository reservationRepository,
                              SeatRepository seatRepository,
                              TripService tripService,
                              PaymentRepository paymentRepository,
                              NotificationService notificationService) {
        this.reservationRepository = reservationRepository;
        this.seatRepository = seatRepository;
        this.tripService = tripService;
        this.paymentRepository = paymentRepository;
        this.notificationService = notificationService;
    }

    @Transactional
    public ReservationDto book(User user, BookReservationRequest request) {
        Trip trip = tripService.getTrip(request.getTripId());
        if (trip.getStatus() != TripStatus.ACTIVE) {
            throw new ApiException(400, "Trip is not available");
        }
        Seat seat = seatRepository.findByIdForUpdate(request.getSeatId())
                .orElseThrow(() -> new ApiException(404, "Seat not found"));
        if (!seat.getTrip().getId().equals(trip.getId())) {
            throw new ApiException(400, "Seat does not belong to this trip");
        }
        if (seat.getStatus() != SeatStatus.AVAILABLE) {
            throw new ApiException(409, "Seat is already taken");
        }
        seat.setStatus(SeatStatus.HELD);
        seatRepository.save(seat);

        Reservation reservation = new Reservation();
        reservation.setUser(user);
        reservation.setTrip(trip);
        reservation.setSeat(seat);
        reservation.setPassengerName(request.getPassengerName().trim());
        reservation.setStatus(ReservationStatus.PENDING_PAYMENT);
        reservation.setPnr(generatePnr());
        reservation.setTravelDate(trip.getDepartureAt().toLocalDate());
        Reservation saved = reservationRepository.save(reservation);
        notificationService.notify(user, "Seat " + seat.getSeatNumber() + " held for PNR " + saved.getPnr() + ". Complete payment to confirm.");
        log.info("User {} held seat {} on trip {} pnr {}", user.getEmail(), seat.getSeatNumber(), trip.getId(), saved.getPnr());
        return ReservationDto.from(saved);
    }

    @Transactional
    public PaymentDto simulatePayment(User user, SimulatePaymentRequest request) {
        Reservation reservation = reservationRepository.findByIdAndUserId(request.getReservationId(), user.getId())
                .orElseThrow(() -> new ApiException(404, "Reservation not found"));
        if (reservation.getStatus() == ReservationStatus.BOOKED) {
            throw new ApiException(400, "Reservation already paid");
        }
        if (reservation.getStatus() == ReservationStatus.CANCELLED) {
            throw new ApiException(400, "Reservation is cancelled");
        }
        Seat seat = seatRepository.findByIdForUpdate(reservation.getSeat().getId())
                .orElseThrow(() -> new ApiException(404, "Seat not found"));
        seat.setStatus(SeatStatus.BOOKED);
        seatRepository.save(seat);

        reservation.setStatus(ReservationStatus.BOOKED);
        reservationRepository.save(reservation);

        Payment payment = new Payment();
        payment.setReservation(reservation);
        payment.setAmount(reservation.getTrip().getFare());
        payment.setMethod("CARD_SIM");
        payment.setStatus(PaymentStatus.SUCCESS);
        payment.setReference("PAY-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase());
        Payment saved = paymentRepository.save(payment);
        notificationService.notify(user, "Payment successful. Booking confirmed. PNR " + reservation.getPnr());
        log.info("Payment success pnr {} ref {}", reservation.getPnr(), saved.getReference());
        return PaymentDto.from(saved);
    }

    @Transactional
    public ReservationDto cancel(User user, Long reservationId) {
        Reservation reservation;
        if (user.getRole() == UserRole.ADMIN) {
            reservation = reservationRepository.findById(reservationId)
                    .orElseThrow(() -> new ApiException(404, "Reservation not found"));
        } else {
            reservation = reservationRepository.findByIdAndUserId(reservationId, user.getId())
                    .orElseThrow(() -> new ApiException(404, "Reservation not found"));
        }
        if (reservation.getStatus() == ReservationStatus.CANCELLED) {
            throw new ApiException(400, "Already cancelled");
        }
        reservation.setStatus(ReservationStatus.CANCELLED);
        reservationRepository.save(reservation);

        Seat seat = seatRepository.findByIdForUpdate(reservation.getSeat().getId())
                .orElseThrow(() -> new ApiException(404, "Seat not found"));
        seat.setStatus(SeatStatus.AVAILABLE);
        seatRepository.save(seat);
        notificationService.notify(reservation.getUser(), "Reservation " + reservation.getPnr() + " cancelled. Seat released.");
        log.info("Cancelled reservation {} by {}", reservation.getPnr(), user.getEmail());
        return ReservationDto.from(reservation);
    }

    public List<ReservationDto> mine(Long userId) {
        return reservationRepository.findByUserIdWithTrip(userId).stream().map(ReservationDto::from).toList();
    }

    public List<ReservationDto> all() {
        return reservationRepository.findAllWithDetails().stream().map(ReservationDto::from).toList();
    }

    private String generatePnr() {
        return UUID.randomUUID().toString().replace("-", "").substring(0, 8).toUpperCase();
    }
}
