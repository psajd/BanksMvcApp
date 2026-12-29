package com.psajd.banks.core.configuration.PercentageRates;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertThrows;

import com.psajd.banks.core.exceptions.PercentageRateException;
import org.junit.Test;

public class CreditCommissionCoverageTest {

    private final CreditRate rate = new CreditRate();

    @Test
    public void balanceBelowTheLowerLimitIsRefused() {
        assertThrows(PercentageRateException.class, () ->
                rate.countCommission(-20000));
    }

    @Test
    public void positiveBalanceHasNoFee() {
        assertEquals(0, rate.countCommission(500), 0.001);
    }

    @Test
    public void negativeBalanceHasAFee() {
        assertEquals(-10, rate.countCommission(-500), 0.001);
    }

    @Test
    public void balanceAboveTheUpperLimitIsRefused() {
        assertThrows(PercentageRateException.class, () ->
                rate.countCommission(2000000));
    }
}
