package com.hotel.reservation.model;

import jakarta.persistence.*;

@Entity
@Table(name = "bills")
public class Bill {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer billId;

    private Double roomCharges;
    private Double taxAmount;
    private Double totalAmount;
    private String paymentStatus;

    @OneToOne
    @JoinColumn(name = "reservation_id")
    private Reservation reservation;

    // Getters and Setters
    public Integer getBillId() {
        return billId;
    }
     
    public void setBillId(Integer billId) {
        this.billId = billId;
    }

    public Double getRoomCharges() {
        return roomCharges;
    }
     
    public void setRoomCharges(Double roomCharges) {
        this.roomCharges = roomCharges;
    }

    public Double getTaxAmount() {
        return taxAmount;
    }
     
    public void setTaxAmount(Double taxAmount) {
        this.taxAmount = taxAmount;
    }

    public Double getTotalAmount() {
        return totalAmount;
    }
     
    public void setTotalAmount(Double totalAmount) {
        this.totalAmount = totalAmount;
    }

    public String getPaymentStatus() {
        return paymentStatus;
    }
     
    public void setPaymentStatus(String paymentStatus) {
        this.paymentStatus = paymentStatus;
    }

    public Reservation getReservation() {
        return reservation;
    }
     
    public void setReservation(Reservation reservation) {
        this.reservation = reservation;
    }
}