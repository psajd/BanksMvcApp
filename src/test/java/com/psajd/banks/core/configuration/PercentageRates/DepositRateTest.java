package com.psajd.banks.core.configuration.PercentageRates;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertThrows;
import static org.junit.Assert.assertTrue;

import com.psajd.banks.core.exceptions.PercentageRateException;
import org.junit.Test;

public class DepositRateTest {

    private final DepositRate rate = new DepositRate();

    @Test
    public void countCommissionIsZeroUpToTheLimit() {
        assertEquals(0, rate.countCommission(100000), 0.001);
    }

    @Test
    public void countCommissionRefusesAmountsAboveTheLimit() {
        assertThrows(PercentageRateException.class, () ->
                rate.countCommission(100001));
    }

    @Test
    public void positiveAmountIsInBorders() {
        assertTrue(rate.isInBorders(5000));
    }

    @Test
    public void negativeAmountIsNotInBorders() {
        assertFalse(rate.isInBorders(-100));
    }
}
