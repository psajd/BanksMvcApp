package com.psajd.banks.core.accounts;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertThrows;

import com.psajd.banks.core.configuration.BankConfig;
import com.psajd.banks.core.exceptions.TransactionException;
import java.time.LocalDate;
import java.util.UUID;
import org.junit.Test;

public class CreditAccountTest {

    private final CreditAccount account = accountWith(100);

    private static CreditAccount accountWith(double money) {
        return new CreditAccount(UUID.randomUUID(), LocalDate.now(),
                LocalDate.MAX, money, new StubRate(0));
    }

    @Test
    public void withdrawalCanGoBelowZero() {
        account.withdrawOperation(500);
        assertEquals(-400, account.getMoneyAmount(), 0.001);
    }

    @Test
    public void negativeWithdrawalIsRefused() {
        assertThrows(TransactionException.class, () ->
                account.withdrawOperation(-1));
    }

    @Test
    public void replenishmentAddsTheMoney() {
        account.replenishmentOperation(200);
        assertEquals(300, account.getMoneyAmount(), 0.001);
    }

    @Test
    public void negativeReplenishmentIsRefused() {
        assertThrows(TransactionException.class, () ->
                account.replenishmentOperation(-1));
    }

    @Test
    public void transferMovesTheMoney() {
        CreditAccount receiver = accountWith(0);
        account.transferOperation(100, receiver);
        assertEquals(0, account.getMoneyAmount(), 0.001);
        assertEquals(100, receiver.getMoneyAmount(), 0.001);
    }

    @Test
    public void negativeTransferIsRefused() {
        assertThrows(TransactionException.class, () ->
                account.transferOperation(-1, accountWith(0)));
    }

    @Test
    public void updatePercentageUsesTheBanksCreditRate() {
        BankConfig config = new BankConfig();
        account.updatePercentage(config);
        assertSame(config.getCreditRate(), account.getRate());
    }
}
