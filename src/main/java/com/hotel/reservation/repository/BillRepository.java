package com.hotel.reservation.repository;

import com.hotel.reservation.model.Bill;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BillRepository extends JpaRepository<Bill, Integer> {
}