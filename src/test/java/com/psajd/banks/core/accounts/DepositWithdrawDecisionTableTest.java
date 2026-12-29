package com.psajd.banks.core.accounts;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertThrows;

import com.psajd.banks.core.configuration.PercentageRates.DepositRate;
import java.time.LocalDate;
import java.util.UUID;
import org.junit.Test;

public class DepositWithdrawDecisionTableTest {

    private final LocalDate today = LocalDate.now();

    private DepositAccount account(LocalDate endOfTerm, double money) {
        return new DepositAccount(UUID.randomUUID(), today, endOfTerm, money, new
                DepositRate());
    }

    private void checkRefused(DepositAccount account, double amount) {
        double before = account.getMoneyAmount();
        assertThrows(RuntimeException.class, () ->
                account.withdrawOperation(amount));
        assertEquals(before, account.getMoneyAmount(), 0.001);
    }

    @Test
    public void rule1BeforeTheEndOfTheTermIsRefused() {
        checkRefused(account(today.plusYears(1), 1000), 100);
    }

    @Test
    public void rule2NegativeAmountIsRefused() {
        checkRefused(account(today, 1000), -100);
    }

    @Test
    public void rule3AmountAboveTheBalanceIsRefused() {
        checkRefused(account(today, 1000), 1500);
    }

    @Test
    public void rule4AmountAboveTheBanksLimitIsRefused() {
        checkRefused(account(today, 200000), 150000);
    }

    @Test
    public void rule5NormalWithdrawalTakesTheMoney() {
        DepositAccount account = account(today, 1000);
        account.withdrawOperation(100);
        assertEquals(900, account.getMoneyAmount(), 0.001);
    }
}
