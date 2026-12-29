package com.psajd.banks.controllers;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import com.psajd.banks.SampleData;
import com.psajd.banks.core.accounts.Account;
import com.psajd.banks.core.accounts.AccountType;
import com.psajd.banks.core.bankEntities.Bank;
import com.psajd.banks.core.bankEntities.CentralBank;
import com.psajd.banks.core.clients.Client;
import com.psajd.banks.core.time.TimeManager;
import com.psajd.banks.services.AccountService;
import com.psajd.banks.services.TransactionService;
import org.junit.Before;
import org.junit.Test;
import org.springframework.ui.ExtendedModelMap;
import org.springframework.ui.Model;

public class TransactionControllerTest {

    private TransactionController controller;
    private Account first;
    private Account second;

    @Before
    public void setUp() {
        CentralBank centralBank = new CentralBank(new TimeManager());
        Bank bank = centralBank.addBank(SampleData.bank("First Bank"));
        Client client = SampleData.client("Anna");
        centralBank.addClientToBank(bank, client);
        first = centralBank.createAccount(bank, client, AccountType.DEBIT);
        second = centralBank.createAccount(bank, client, AccountType.DEBIT);
        first.setMoneyAmount(1000);
        second.setMoneyAmount(1000);
        controller = new TransactionController(
                new TransactionService(centralBank), new
                        AccountService(centralBank));
    }

    private void checkMoney(double firstMoney, double secondMoney) {
        assertEquals(firstMoney, first.getMoneyAmount(), 0.001);
        assertEquals(secondMoney, second.getMoneyAmount(), 0.001);
    }

    @Test
    public void getTransactionFormShowsTheTransactions() {
        Model model = new ExtendedModelMap();
        assertEquals("transactions/transaction",
                controller.getTransactionForm(model));
        assertTrue(model.containsAttribute("transactions"));
    }

    @Test
    public void doReplenishmentAddsTheMoney() {
        assertEquals("redirect:/transactions",
                controller.doReplenishment(first.getId().toString(), "200"));
        checkMoney(1200, 1000);
    }

    @Test
    public void doWithdrawTakesTheMoney() {
        assertEquals("redirect:/transactions",
                controller.doWithdraw(first.getId().toString(), "200"));
        checkMoney(800, 1000);
    }

    @Test
    public void doTransferMovesTheMoney() {
        assertEquals("redirect:/transactions",
                controller.doTransfer(first.getId().toString(),
                        second.getId().toString(), "200"));
        checkMoney(800, 1200);
    }

    @Test
    public void undoTransactionReturnsTheMoney() {
        controller.doWithdraw(first.getId().toString(), "200");
        controller.undoTransaction(first.getTransactions().get(0).getId().toString());
        checkMoney(1000, 1000);
    }

    @Test
    public void replenishmentFormIsShown() {
        assertEquals("transactions/replenishmentForm",
                controller.doReplenishmentForm());
    }

    @Test
    public void withdrawFormIsShown() {
        assertEquals("transactions/withdrawForm", controller.doWithdrawForm());
    }

    @Test
    public void transferFormIsShown() {
        assertEquals("transactions/transferForm", controller.doTransferForm());
    }
}
