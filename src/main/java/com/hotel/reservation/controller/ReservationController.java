package com.hotel.reservation.controller;

import com.hotel.reservation.dto.ReservationRequestDTO;
import com.hotel.reservation.model.Reservation;
import com.hotel.reservation.model.Room;
import com.hotel.reservation.service.ReservationService;
import com.hotel.reservation.service.RoomService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/reservations")
@CrossOrigin
public class ReservationController {

    @Autowired
    private ReservationService reservationService;

    @Autowired
    private RoomService roomService;

    @PostMapping
    public Reservation create(@Valid @RequestBody ReservationRequestDTO dto) {

        Room room = roomService.getRoomById(dto.getRoomId());

        Reservation reservation = new Reservation();
        reservation.setGuestName(dto.getGuestName());
        reservation.setGuestAddress(dto.getGuestAddress());
        reservation.setContactNumber(dto.getContactNumber());
        reservation.setRoom(room);
        reservation.setCheckInDate(dto.getCheckInDate());
        reservation.setCheckOutDate(dto.getCheckOutDate());

        return reservationService.createReservation(reservation);
    }

    @GetMapping
    public List<Reservation> getAll() {
        return reservationService.getAllReservations();
    }
}
