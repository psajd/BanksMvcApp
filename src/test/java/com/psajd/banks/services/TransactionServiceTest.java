package com.psajd.banks.services;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;

import com.psajd.banks.SampleData;
import com.psajd.banks.core.accounts.Account;
import com.psajd.banks.core.accounts.AccountType;
import com.psajd.banks.core.bankEntities.Bank;
import com.psajd.banks.core.bankEntities.CentralBank;
import com.psajd.banks.core.clients.Client;
import com.psajd.banks.core.time.TimeManager;
import com.psajd.banks.core.transactions.ReplenishmentTransaction;
import com.psajd.banks.core.transactions.Transaction;
import java.util.UUID;
import org.junit.Before;
import org.junit.Test;

public class TransactionServiceTest {

    private TransactionService service;
    private Transaction transaction;

    @Before
    public void setUp() {
        CentralBank centralBank = new CentralBank(new TimeManager());
        Bank bank = centralBank.addBank(SampleData.bank("First Bank"));
        Client client = SampleData.client("Anna");
        centralBank.addClientToBank(bank, client);
        Account account = centralBank.createAccount(bank, client,
                AccountType.DEBIT);
        transaction = new ReplenishmentTransaction(account, 100,
                UUID.randomUUID()).doTransaction();
        service = new TransactionService(centralBank);
    }

    @Test
    public void getAllTransactionsReturnsEveryTransaction() {
        assertEquals(1, service.getAllTransactions().size());
    }

    @Test
    public void findTransactionFindsItByItsId() {
        assertSame(transaction, service.findTransaction(transaction.getId()));
    }

    @Test
    public void findTransactionReturnsNullForAnUnknownId() {
        assertNull(service.findTransaction(UUID.randomUUID()));
    }
}
