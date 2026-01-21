package com.hotel.reservation.service.impl;

import com.hotel.reservation.billing.PricingStrategy;
import com.hotel.reservation.billing.PricingStrategyFactory;
import com.hotel.reservation.config.BillingConfig;
import com.hotel.reservation.exception.NotFoundException;
import com.hotel.reservation.model.Bill;
import com.hotel.reservation.model.Reservation;
import com.hotel.reservation.repository.BillRepository;
import com.hotel.reservation.repository.ReservationRepository;
import com.hotel.reservation.service.BillService;
import org.springframework.stereotype.Service;

@Service
public class BillServiceImpl implements BillService {

    private final ReservationRepository reservationRepository;
    private final BillRepository billRepository;
    private final BillingConfig billingConfig; // singleton bean
    private final PricingStrategyFactory factory;

    public BillServiceImpl(ReservationRepository reservationRepository,
                           BillRepository billRepository,
                           BillingConfig billingConfig,
                           PricingStrategyFactory factory) {
        this.reservationRepository = reservationRepository;
        this.billRepository = billRepository;
        this.billingConfig = billingConfig;
        this.factory = factory;
    }

    @Override
    public Bill generateBill(Integer reservationId) {

        Reservation reservation = reservationRepository.findById(reservationId)
                .orElseThrow(() -> new NotFoundException("Reservation not found: " + reservationId));

        double pricePerNight = reservation.getRoom().getPricePerNight();
        int nights = reservation.getTotalNights();

        PricingStrategy strategy = factory.getStrategy(reservation.getRoom().getRoomType());
        double roomCharges = strategy.calculate(pricePerNight, nights);

        double tax = roomCharges * billingConfig.getTaxRate();
        double total = roomCharges + tax;

        Bill bill = new Bill();
        bill.setReservation(reservation);
        bill.setRoomCharges(roomCharges);
        bill.setTaxAmount(tax);
        bill.setTotalAmount(total);
        bill.setPaymentStatus("PENDING");

        return billRepository.save(bill);
    }
}
