package com.psajd.banks.core.transactions;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertThrows;

import com.psajd.banks.core.accounts.StubAccount;
import com.psajd.banks.core.exceptions.TransactionException;
import java.util.UUID;
import org.junit.Test;

public class WithdrawTransactionTest {

    private final StubAccount account = new StubAccount(1000);
    private final Transaction transaction = new WithdrawTransaction(account, 200,
            UUID.randomUUID());

    @Test
    public void doTransactionTakesTheMoneyAndSavesTheTransaction() {
        transaction.doTransaction();
        assertEquals(800, account.getMoneyAmount(), 0.001);
        assertEquals(TransactionStatus.ON_DONE, transaction.getStatus());
        assertEquals(1, account.getTransactions().size());
    }

    @Test
    public void doTransactionTwiceIsRefused() {
        transaction.doTransaction();
        assertThrows(TransactionException.class, transaction::doTransaction);
    }

    @Test
    public void undoReturnsTheMoney() {
        transaction.doTransaction();
        transaction.undo();
        assertEquals(1000, account.getMoneyAmount(), 0.001);
        assertEquals(TransactionStatus.ON_CANCEL, transaction.getStatus());
    }

    @Test
    public void undoTwiceIsRefused() {
        transaction.doTransaction();
        transaction.undo();
        assertThrows(TransactionException.class, transaction::undo);
    }
}
