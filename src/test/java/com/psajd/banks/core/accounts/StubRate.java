package com.psajd.banks.core.accounts;

import com.psajd.banks.core.configuration.PercentageRates.IRate;

/** Replaces a real rate, so that only the account is tested. */
public class StubRate implements IRate {

    private final double interest;

    public StubRate(double interest) {
        this.interest = interest;
    }

    @Override
    public double countInterest(double money) { return interest; }

    @Override
    public double countCommission(double money) { return 0; }

    @Override
    public boolean isInBorders(double money) { return true; }
}
