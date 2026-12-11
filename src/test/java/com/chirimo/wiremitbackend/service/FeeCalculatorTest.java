package com.chirimo.wiremitbackend.service;

import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import static org.junit.jupiter.api.Assertions.assertEquals;

class FeeCalculatorTest {
    private final FeeCalculator calculator = new FeeCalculator();

    @Test
    void calculatesMinimumFeeForTenDollars() {
        assertEquals(new BigDecimal("2.00"), calculator.calculate(new BigDecimal("10.00")));
    }

    @Test
    void calculatesMinimumFeeForFiftyDollars() {
        assertEquals(new BigDecimal("2.00"), calculator.calculate(new BigDecimal("50.00")));
    }

    @Test
    void calculatesMinimumFeeAtSixtySixDollarsAndSixtySevenCents() {
        assertEquals(new BigDecimal("2.00"), calculator.calculate(new BigDecimal("66.67")));
    }

    @Test
    void calculatesThreePercentForOneHundredDollars() {
        assertEquals(new BigDecimal("3.00"), calculator.calculate(new BigDecimal("100.00")));
    }

    @Test
    void calculatesThreePercentForOneThousandDollars() {
        assertEquals(new BigDecimal("30.00"), calculator.calculate(new BigDecimal("1000.00")));
    }
}
