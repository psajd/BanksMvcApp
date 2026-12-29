package com.psajd.banks.core.accounts;

import com.psajd.banks.core.configuration.BankConfig;
import java.time.LocalDate;
import java.util.UUID;

/** A simple account without rules, so that only the transaction is tested. */
public class StubAccount extends Account {

    public StubAccount(double money) {
        super(UUID.randomUUID(), LocalDate.now(), LocalDate.MAX, money, new
                StubRate(0));
    }

    @Override
    public void updatePercentage(BankConfig config) { }

    @Override
    public void withdrawOperation(double money) { moneyAmount -= money; }

    @Override
    public void replenishmentOperation(double money) { moneyAmount += money; }

    @Override
    public void transferOperation(double money, Account account) { }
}
