package com.hotel.reservation.repository;

import com.hotel.reservation.model.Bill;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDateTime;

public interface BillRepository extends JpaRepository<Bill, Integer> {

    @Query("SELECT COALESCE(SUM(b.totalAmount), 0) FROM Bill b WHERE b.generatedDate BETWEEN :from AND :to")
    double sumRevenue(LocalDateTime from, LocalDateTime to);

    @Query("SELECT COUNT(b) FROM Bill b WHERE b.generatedDate BETWEEN :from AND :to")
    long countBills(LocalDateTime from, LocalDateTime to);
}
