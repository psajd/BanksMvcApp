package com.psajd.banks.core.accounts;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertThrows;

import com.psajd.banks.core.configuration.BankConfig;
import com.psajd.banks.core.exceptions.TransactionException;
import java.time.LocalDate;
import java.util.UUID;
import org.junit.Test;

public class DebitAccountTest {

    private final DebitAccount account = new DebitAccount(
            UUID.randomUUID(), LocalDate.now(), LocalDate.MAX, 1000, new
                    StubRate(0));

    @Test
    public void withdrawalTakesTheMoney() {
        account.withdrawOperation(200);
        assertEquals(800, account.getMoneyAmount(), 0.001);
    }

    @Test
    public void withdrawalAboveTheBalanceIsRefused() {
        assertThrows(TransactionException.class, () ->
                account.withdrawOperation(1500));
    }

    @Test
    public void negativeWithdrawalIsRefused() {
        assertThrows(TransactionException.class, () ->
                account.withdrawOperation(-1));
    }

    @Test
    public void replenishmentAddsTheMoney() {
        account.replenishmentOperation(200);
        assertEquals(1200, account.getMoneyAmount(), 0.001);
    }

    @Test
    public void negativeReplenishmentIsRefused() {
        assertThrows(TransactionException.class, () ->
                account.replenishmentOperation(-1));
    }

    @Test
    public void updatePercentageUsesTheBanksDebitRate() {
        BankConfig config = new BankConfig();
        account.updatePercentage(config);
        assertSame(config.getDebitRate(), account.getRate());
    }
}
