package com.reservationapp.dto;

import jakarta.validation.constraints.NotNull;

public class SimulatePaymentRequest {
    @NotNull
    private Long reservationId;
    private String cardLast4;

    public Long getReservationId() { return reservationId; }
    public void setReservationId(Long reservationId) { this.reservationId = reservationId; }
    public String getCardLast4() { return cardLast4; }
    public void setCardLast4(String cardLast4) { this.cardLast4 = cardLast4; }
}
