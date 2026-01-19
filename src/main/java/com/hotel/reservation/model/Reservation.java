package com.hotel.reservation.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "reservations")
public class Reservation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer reservationId;

    private String reservationCode;
    private String guestName;
    private String guestAddress;
    private String contactNumber;
    private LocalDate checkInDate;
    private LocalDate checkOutDate;
    private Integer totalNights;
    private String reservationStatus;

    @ManyToOne
    @JoinColumn(name = "room_id")
    private Room room;

    // Getters and Setters
    public Integer getReservationId() {
        return reservationId;
    }
     
    public void setReservationId(Integer reservationId) {
        this.reservationId = reservationId;
    }

    public String getReservationCode() {
        return reservationCode;
    }
     
    public void setReservationCode(String reservationCode) {
        this.reservationCode = reservationCode;
    }

    public String getGuestName() {
        return guestName;
    }
     
    public void setGuestName(String guestName) {
        this.guestName = guestName;
    }

    public String getGuestAddress() {
        return guestAddress;
    }
     
    public void setGuestAddress(String guestAddress) {
        this.guestAddress = guestAddress;
    }

    public String getContactNumber() {
        return contactNumber;
    }
     
    public void setContactNumber(String contactNumber) {
        this.contactNumber = contactNumber;
    }

    public LocalDate getCheckInDate() {
        return checkInDate;
    }
     
    public void setCheckInDate(LocalDate checkInDate) {
        this.checkInDate = checkInDate;
    }

    public LocalDate getCheckOutDate() {
        return checkOutDate;
    }
     
    public void setCheckOutDate(LocalDate checkOutDate) {
        this.checkOutDate = checkOutDate;
    }

    public Integer getTotalNights() {
        return totalNights;
    }
     
    public void setTotalNights(Integer totalNights) {
        this.totalNights = totalNights;
    }

    public String getReservationStatus() {
        return reservationStatus;
    }
     
    public void setReservationStatus(String reservationStatus) {
        this.reservationStatus = reservationStatus;
    }

    public Room getRoom() {
        return room;
    }
     
    public void setRoom(Room room) {
        this.room = room;
    }
}