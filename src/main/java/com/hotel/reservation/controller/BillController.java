package com.hotel.reservation.controller;

import com.hotel.reservation.model.Bill;
import com.hotel.reservation.service.BillService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/bills")
@CrossOrigin
public class BillController {

    @Autowired
    private BillService billService;

    @PostMapping("/generate/{reservationId}")
    public Bill generate(@PathVariable Integer reservationId) {
        return billService.generateBill(reservationId);
    }
}
