package com.hotel.reservation.billing;

public class SuitePricingStrategy implements PricingStrategy {
    @Override
    public double calculate(double pricePerNight, int nights) {
        double base = pricePerNight * nights;
        return base + (base * 0.05);
    }
}
