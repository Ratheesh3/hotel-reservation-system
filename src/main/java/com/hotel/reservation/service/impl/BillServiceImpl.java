package com.hotel.reservation.service.impl;

import com.hotel.reservation.model.Bill;
import com.hotel.reservation.model.Reservation;
import com.hotel.reservation.repository.BillRepository;
import com.hotel.reservation.repository.ReservationRepository;
import com.hotel.reservation.service.BillService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


@Service
public class BillServiceImpl implements BillService {

    private static final double TAX_PERCENTAGE = 0.10;

    @Autowired
    private ReservationRepository reservationRepository;

    @Autowired
    private BillRepository billRepository;

    @Override
    public Bill generateBill(Integer reservationId) {

        Reservation reservation = reservationRepository.findById(reservationId)
                .orElseThrow(() -> new RuntimeException("Reservation not found"));

        double roomPrice = reservation.getRoom().getPricePerNight();
        int nights = reservation.getTotalNights();

        double roomCharges = roomPrice * nights;
        double taxAmount = roomCharges * TAX_PERCENTAGE;
        double totalAmount = roomCharges + taxAmount;

        Bill bill = new Bill();
        bill.setReservation(reservation);
        bill.setRoomCharges(roomCharges);
        bill.setTaxAmount(taxAmount);
        bill.setTotalAmount(totalAmount);
        bill.setPaymentStatus("PENDING");

        return billRepository.save(bill);
    }
}
