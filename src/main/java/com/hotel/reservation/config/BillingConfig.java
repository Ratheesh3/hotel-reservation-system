package com.hotel.reservation.config;

import org.springframework.stereotype.Component;

@Component // singleton bean by default
public class BillingConfig {
    private final double taxRate = 0.10;

    public double getTaxRate() {
        return taxRate;
    }
}
