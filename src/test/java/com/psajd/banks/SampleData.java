package com.psajd.banks;

import com.psajd.banks.core.bankEntities.Bank;
import com.psajd.banks.core.clients.Client;
import com.psajd.banks.core.configuration.BankConfig;
import java.util.UUID;

/** Creates the banks and clients that many tests need. */
public class SampleData {

    public static Bank bank(String name) {
        return new Bank(new BankConfig(), UUID.randomUUID(), name);
    }

    public static Client client(String name) {
        return new Client(UUID.randomUUID(), "Main Street 1", name, "AB123456", "123456789");
    }
}