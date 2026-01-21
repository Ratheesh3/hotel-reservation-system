package com.hotel.reservation.dto;

import java.time.LocalDate;

public class ReservationRequestDTO {

    private String guestName;
    private String guestAddress;
    private String contactNumber;
    private Integer roomId;
    private LocalDate checkInDate;
    private LocalDate checkOutDate;

    public ReservationRequestDTO() {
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

    public Integer getRoomId() {
        return roomId;
    }
 
    public void setRoomId(Integer roomId) {
        this.roomId = roomId;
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
}
