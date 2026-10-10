package com.reservationapp.controller;

import com.reservationapp.dto.BookReservationRequest;
import com.reservationapp.dto.ReservationDto;
import com.reservationapp.security.CurrentUserService;
import com.reservationapp.service.ReservationService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/reservations")
@Tag(name = "Reservations")
public class ReservationController {

    private final ReservationService reservationService;
    private final CurrentUserService currentUserService;

    public ReservationController(ReservationService reservationService, CurrentUserService currentUserService) {
        this.reservationService = reservationService;
        this.currentUserService = currentUserService;
    }

    @Operation(summary = "Hold a seat (pending payment)")
    @PostMapping
    public ReservationDto book(@Valid @RequestBody BookReservationRequest request) {
        return reservationService.book(currentUserService.requireUser(), request);
    }

    @Operation(summary = "My reservations")
    @GetMapping("/me")
    public List<ReservationDto> mine() {
        return reservationService.mine(currentUserService.requireUser().getId());
    }

    @Operation(summary = "Cancel a booking and free the seat")
    @PostMapping("/{id}/cancel")
    public ReservationDto cancel(@PathVariable Long id) {
        return reservationService.cancel(currentUserService.requireUser(), id);
    }
}
