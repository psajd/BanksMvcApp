package com.psajd.banks.core.configuration.PercentageRates;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

public class CreditRateTest {

    private final CreditRate rate = new CreditRate();

    @Test
    public void countInterestIsAlwaysZero() {
        assertEquals(0, rate.countInterest(5000), 0.001);
    }

    @Test
    public void amountInsideTheLimitsIsInBorders() {
        assertTrue(rate.isInBorders(5000));
    }

    @Test
    public void amountsOutsideTheLimitsAreNotInBorders() {
        assertFalse(rate.isInBorders(-20000));
        assertFalse(rate.isInBorders(2000000));
    }
}
