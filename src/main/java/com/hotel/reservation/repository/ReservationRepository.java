package com.hotel.reservation.repository;

import com.hotel.reservation.model.Reservation;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDate; 
import java.util.List;

public interface ReservationRepository extends JpaRepository<Reservation, Integer> {
	List<Reservation> findByCheckInDateBetween(LocalDate from, LocalDate to);

}
