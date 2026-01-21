package com.hotel.reservation.billing;

import org.springframework.stereotype.Component;

@Component
public class PricingStrategyFactory {

    public PricingStrategy getStrategy(String roomType) {
        if (roomType == null) return new StandardPricingStrategy();

        return switch (roomType.toUpperCase()) {
            case "SUITE" -> new SuitePricingStrategy();
            default -> new StandardPricingStrategy();
        };
    }
}
