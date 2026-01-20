package com.hotel.reservation.service;

import com.hotel.reservation.model.Bill;
import com.hotel.reservation.service.BillService;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;


@SpringBootTest
public class BillServiceTest {

    @Autowired
    private BillService billService;

    @Test
    void testGenerateBill() {
        Bill bill = billService.generateBill(1); // existing reservation ID
        assertTrue(bill.getTotalAmount() > 0);
    }
}
