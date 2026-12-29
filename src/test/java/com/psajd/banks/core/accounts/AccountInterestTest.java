package com.psajd.banks.core.accounts;

import static org.junit.Assert.assertEquals;

import com.psajd.banks.core.time.TimeManager;
import java.time.LocalDate;
import java.util.UUID;
import org.junit.Test;

public class AccountInterestTest {

    private final TimeManager timeManager = new TimeManager();
    private final Account account = new DebitAccount(
            UUID.randomUUID(), timeManager.getNow(), LocalDate.MAX, 1000, new
                    StubRate(10));

    @Test
    public void noTimePassedPaysNoInterest() {
        account.update(timeManager);
        assertEquals(1000, account.getMoneyAmount(), 0.001);
    }

    @Test
    public void oneMonthPaysInterestOnce() {
        timeManager.Add(0, 1, 0);
        account.update(timeManager);
        assertEquals(1010, account.getMoneyAmount(), 0.001);
    }
}
