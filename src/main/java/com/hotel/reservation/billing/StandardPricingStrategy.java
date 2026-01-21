package com.hotel.reservation.billing;

public class StandardPricingStrategy implements PricingStrategy {
    @Override
    public double calculate(double pricePerNight, int nights) {
        return pricePerNight * nights;
    }
}
