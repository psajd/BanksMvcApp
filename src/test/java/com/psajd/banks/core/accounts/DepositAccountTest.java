package com.psajd.banks.core.accounts;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertThrows;

import com.psajd.banks.core.configuration.BankConfig;
import com.psajd.banks.core.exceptions.TransactionException;
import java.time.LocalDate;
import java.util.UUID;
import org.junit.Test;

public class DepositAccountTest {

    private final LocalDate today = LocalDate.now();
    private final DepositAccount account = accountEnding(today);

    private DepositAccount accountEnding(LocalDate endOfTerm) {
        return new DepositAccount(UUID.randomUUID(), today, endOfTerm, 1000, new
                StubRate(0));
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
    public void transferAfterTheTermMovesTheMoney() {
        DepositAccount receiver = accountEnding(today);
        account.transferOperation(300, receiver);
        assertEquals(700, account.getMoneyAmount(), 0.001);
        assertEquals(1300, receiver.getMoneyAmount(), 0.001);
    }

    @Test
    public void transferBeforeTheEndOfTheTermIsRefused() {
        DepositAccount running = accountEnding(today.plusYears(1));
        assertThrows(TransactionException.class, () ->
                running.transferOperation(300, account));
    }

    @Test
    public void updatePercentageUsesTheBanksDepositRate() {
        BankConfig config = new BankConfig();
        account.updatePercentage(config);
        assertSame(config.getDepositRate(), account.getRate());
    }
}
