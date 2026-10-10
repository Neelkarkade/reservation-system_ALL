package com.reservationapp.controller;

import com.reservationapp.dto.PaymentDto;
import com.reservationapp.dto.SimulatePaymentRequest;
import com.reservationapp.security.CurrentUserService;
import com.reservationapp.service.ReservationService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/payments")
@Tag(name = "Payments")
public class PaymentController {

    private final ReservationService reservationService;
    private final CurrentUserService currentUserService;

    public PaymentController(ReservationService reservationService, CurrentUserService currentUserService) {
        this.reservationService = reservationService;
        this.currentUserService = currentUserService;
    }

    @Operation(summary = "Simulate card payment and confirm booking")
    @PostMapping("/simulate")
    public PaymentDto simulate(@Valid @RequestBody SimulatePaymentRequest request) {
        return reservationService.simulatePayment(currentUserService.requireUser(), request);
    }
}
