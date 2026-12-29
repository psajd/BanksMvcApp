package com.psajd.banks.core.transactions;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertThrows;

import com.psajd.banks.core.accounts.StubAccount;
import com.psajd.banks.core.exceptions.TransactionException;
import java.util.UUID;
import org.junit.Test;

public class TransferTransactionTest {

    private final StubAccount sender = new StubAccount(1000);
    private final StubAccount receiver = new StubAccount(0);
    private final Transaction transaction =
            new TransferTransaction(sender, receiver, 200, UUID.randomUUID());

    private void checkMoney(double senderMoney, double receiverMoney) {
        assertEquals(senderMoney, sender.getMoneyAmount(), 0.001);
        assertEquals(receiverMoney, receiver.getMoneyAmount(), 0.001);
    }

    @Test
    public void doTransactionMovesTheMoney() {
        transaction.doTransaction();
        checkMoney(800, 200);
        assertEquals(TransactionStatus.ON_DONE, transaction.getStatus());
    }

    @Test
    public void doTransactionTwiceIsRefused() {
        transaction.doTransaction();
        assertThrows(TransactionException.class, transaction::doTransaction);
    }

    @Test
    public void undoMovesTheMoneyBack() {
        transaction.doTransaction();
        transaction.undo();
        checkMoney(1000, 0);
        assertEquals(TransactionStatus.ON_CANCEL, transaction.getStatus());
    }

    @Test
    public void undoTwiceIsRefused() {
        transaction.doTransaction();
        transaction.undo();
        assertThrows(TransactionException.class, transaction::undo);
    }
}
