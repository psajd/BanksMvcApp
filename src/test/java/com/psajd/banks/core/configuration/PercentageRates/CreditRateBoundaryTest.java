package com.psajd.banks.core.configuration.PercentageRates;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertThrows;

import com.psajd.banks.core.exceptions.PercentageRateException;
import org.junit.Test;

public class CreditRateBoundaryTest {

    private final CreditRate rate = new CreditRate();

    private void checkFee(double balance, double expected) {
        assertEquals(expected, rate.countCommission(balance), 0.001);
    }

    private void checkRefused(double balance) {
        assertThrows(PercentageRateException.class, () ->
                rate.countCommission(balance));
    }

    @Test
    public void belowMinimumIsRefused() { checkRefused(-10001); }

    @Test
    public void minimum() { checkFee(-10000, -10); }

    @Test
    public void justAboveMinimum() { checkFee(-9999, -10); }

    @Test
    public void lastBalanceWithAFee() { checkFee(-1, -10); }

    @Test
    public void firstBalanceWithoutAFee() { checkFee(0, 0); }

    @Test
    public void justAboveZero() { checkFee(1, 0); }

    @Test
    public void normalBalance() { checkFee(500000, 0); }

    @Test
    public void justBelowMaximum() { checkFee(999999, 0); }

    @Test
    public void maximum() { checkFee(1000000, 0); }

    @Test
    public void aboveMaximumIsRefused() { checkRefused(1000001); }
}
