package com.hotel.reservation.dao;

import com.hotel.reservation.model.Reservation;

import java.time.LocalDate;
import java.util.List;

public interface ReservationDAO {
    Reservation save(Reservation reservation);
    List<Reservation> findAll();
    List<Reservation> findByDateRange(LocalDate from, LocalDate to);
    Reservation findByIdOrThrow(Integer id);
}
