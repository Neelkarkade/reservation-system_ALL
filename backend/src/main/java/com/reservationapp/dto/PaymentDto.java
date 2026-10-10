package com.reservationapp.dto;

import com.reservationapp.entity.Payment;
import com.reservationapp.entity.PaymentStatus;

import java.math.BigDecimal;

public class PaymentDto {
    private Long id;
    private Long reservationId;
    private BigDecimal amount;
    private String method;
    private PaymentStatus status;
    private String reference;
    private String pnr;

    public static PaymentDto from(Payment p) {
        PaymentDto d = new PaymentDto();
        d.id = p.getId();
        d.reservationId = p.getReservation().getId();
        d.amount = p.getAmount();
        d.method = p.getMethod();
        d.status = p.getStatus();
        d.reference = p.getReference();
        d.pnr = p.getReservation().getPnr();
        return d;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getReservationId() { return reservationId; }
    public void setReservationId(Long reservationId) { this.reservationId = reservationId; }
    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }
    public String getMethod() { return method; }
    public void setMethod(String method) { this.method = method; }
    public PaymentStatus getStatus() { return status; }
    public void setStatus(PaymentStatus status) { this.status = status; }
    public String getReference() { return reference; }
    public void setReference(String reference) { this.reference = reference; }
    public String getPnr() { return pnr; }
    public void setPnr(String pnr) { this.pnr = pnr; }
}
