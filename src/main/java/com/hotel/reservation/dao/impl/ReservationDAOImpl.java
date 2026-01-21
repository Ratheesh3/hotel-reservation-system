package com.hotel.reservation.dao.impl;

import com.hotel.reservation.dao.ReservationDAO;
import com.hotel.reservation.exception.NotFoundException;
import com.hotel.reservation.model.Reservation;
import com.hotel.reservation.repository.ReservationRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public class ReservationDAOImpl implements ReservationDAO {

    private final ReservationRepository reservationRepository;

    public ReservationDAOImpl(ReservationRepository reservationRepository) {
        this.reservationRepository = reservationRepository;
    }

    @Override
    public Reservation save(Reservation reservation) {
        return reservationRepository.save(reservation);
    }

    @Override
    public List<Reservation> findAll() {
        return reservationRepository.findAll();
    }

    @Override
    public List<Reservation> findByDateRange(LocalDate from, LocalDate to) {
        return reservationRepository.findByCheckInDateBetween(from, to);
    }

    @Override
    public Reservation findByIdOrThrow(Integer id) {
        return reservationRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Reservation not found: " + id));
    }
}
