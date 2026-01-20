package com.hotel.reservation.service.impl;

import com.hotel.reservation.model.Reservation;
import com.hotel.reservation.model.Room;
import com.hotel.reservation.repository.ReservationRepository;
import com.hotel.reservation.service.ReservationService;
import com.hotel.reservation.service.RoomService;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.temporal.ChronoUnit;
import java.util.UUID;


@Service
public class ReservationServiceImpl implements ReservationService {

    @Autowired
    private ReservationRepository reservationRepository;

    @Autowired
    private RoomService roomService;

    @Override
    public Reservation createReservation(Reservation reservation) {

        // Validation
        if(reservation.getGuestName() == null || reservation.getGuestName().isBlank()) {
            throw new RuntimeException("Guest name is required");
        }

        if(reservation.getCheckInDate().isAfter(reservation.getCheckOutDate())) {
            throw new RuntimeException("Check-out date must be after check-in date");
        }

        Room room = roomService.getRoomById(reservation.getRoom().getRoomId());

        // Calculate nights
        long nights = ChronoUnit.DAYS.between(
                reservation.getCheckInDate(),
                reservation.getCheckOutDate()
        );

        reservation.setTotalNights((int) nights);
        reservation.setReservationCode(UUID.randomUUID().toString());
        reservation.setReservationStatus("CONFIRMED");
        reservation.setRoom(room);

        return reservationRepository.save(reservation);
    }

    @Override
    public List<Reservation> getAllReservations() {
        return reservationRepository.findAll();
    }

    @Override
    public Reservation getReservationById(Integer id) {
        return reservationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Reservation not found"));
    }
}
