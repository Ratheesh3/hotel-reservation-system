package com.hotel.reservation.service;

import com.hotel.reservation.model.Bill;

public interface BillService {
    Bill generateBill(Integer reservationId);
}
