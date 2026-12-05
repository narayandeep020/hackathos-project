package com.homedelivery;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.function.BiFunction;

public class FareEngine {
    private static final BigDecimal BASE_FARE = BigDecimal.valueOf(20);
    private static final BigDecimal RATE_PER_KM = BigDecimal.valueOf(8);
    private static final double FREE_WEIGHT_KG = 3.0;
    private static final BigDecimal EXTRA_WEIGHT_RATE = BigDecimal.valueOf(10);

    private static final BiFunction<Double, Double, BigDecimal> CALCULATOR = (distanceKm, weightKg) -> {
        BigDecimal distCost = RATE_PER_KM.multiply(BigDecimal.valueOf(Math.max(0.0, distanceKm)));
        double extraKg = Math.max(0.0, weightKg - FREE_WEIGHT_KG);
        BigDecimal weightCost = EXTRA_WEIGHT_RATE.multiply(BigDecimal.valueOf(extraKg));
        return BASE_FARE.add(distCost).add(weightCost).setScale(2, RoundingMode.HALF_UP);
    };

    public static BigDecimal compute(double distanceKm, double weightKg) {
        return CALCULATOR.apply(distanceKm, weightKg);
    }
}
