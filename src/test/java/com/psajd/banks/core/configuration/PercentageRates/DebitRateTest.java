package com.psajd.banks.core.configuration.PercentageRates;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

public class DebitRateTest {

    private final DebitRate rate = new DebitRate();

    @Test
    public void countCommissionIsAlwaysZero() {
        assertEquals(0, rate.countCommission(5000), 0.001);
    }

    @Test
    public void amountInsideTheLimitsIsInBorders() {
        assertTrue(rate.isInBorders(5000));
    }

    @Test
    public void amountsOutsideTheLimitsAreNotInBorders() {
        assertFalse(rate.isInBorders(-100));
        assertFalse(rate.isInBorders(200000));
    }
}
