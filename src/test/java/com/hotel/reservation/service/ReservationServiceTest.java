package com.hotel.reservation.service;

import com.hotel.reservation.model.Reservation;
import com.hotel.reservation.model.Room;
import com.hotel.reservation.repository.RoomRepository;
import com.hotel.reservation.service.ReservationService;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;


@SpringBootTest
public class ReservationServiceTest {

    @Autowired
    private ReservationService reservationService;

    @Autowired
    private RoomRepository roomRepository;

    @Test
    void testCreateReservation() {

        Room room = roomRepository.findAll().get(0);

        Reservation reservation = new Reservation();
        reservation.setGuestName("Test Guest");
        reservation.setGuestAddress("Colombo");
        reservation.setContactNumber("0771234567");
        reservation.setRoom(room);
        reservation.setCheckInDate(LocalDate.now());
        reservation.setCheckOutDate(LocalDate.now().plusDays(2));

        Reservation saved = reservationService.createReservation(reservation);

        assertNotNull(saved.getReservationId());
    }
}
