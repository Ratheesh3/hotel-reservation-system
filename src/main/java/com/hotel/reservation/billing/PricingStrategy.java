package com.hotel.reservation.billing;

public interface PricingStrategy {
    double calculate(double pricePerNight, int nights);
}
