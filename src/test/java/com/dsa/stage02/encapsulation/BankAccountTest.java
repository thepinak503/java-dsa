package com.dsa.stage02.encapsulation;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class BankAccountTest {
    @Test
    void constructorStoresAccountNumberAndBalance() {
        BankAccount account = new BankAccount("ACC-1", 100.0);
        assertEquals("ACC-1", account.getAccountNumber());
        assertEquals(100.0, account.getBalance(), 1e-9);
    }

    @Test
    void zeroInitialBalanceIsAllowed() {
        BankAccount account = new BankAccount("ACC-2", 0.0);
        assertEquals(0.0, account.getBalance());
    }

    @Test
    void depositIncreasesBalance() {
        BankAccount account = new BankAccount("ACC-3", 50.0);
        account.deposit(25.5);
        assertEquals(75.5, account.getBalance(), 1e-9);
    }

    @Test
    void withdrawDecreasesBalanceAndAllowsFullWithdrawal() {
        BankAccount account = new BankAccount("ACC-4", 100.0);
        account.withdraw(30.0);
        assertEquals(70.0, account.getBalance(), 1e-9);
        account.withdraw(70.0);
        assertEquals(0.0, account.getBalance(), 1e-9);
    }

    @Test
    void overdraftIsRejectedAndBalanceIsUnchanged() {
        BankAccount account = new BankAccount("ACC-5", 40.0);
        assertThrows(IllegalArgumentException.class, () -> account.withdraw(40.01));
        assertEquals(40.0, account.getBalance(), 1e-9);
    }

    @Test
    void invalidDepositAmountsAreRejected() {
        BankAccount account = new BankAccount("ACC-6", 10.0);
        assertThrows(IllegalArgumentException.class, () -> account.deposit(0));
        assertThrows(IllegalArgumentException.class, () -> account.deposit(-5));
        assertThrows(IllegalArgumentException.class, () -> account.deposit(Double.NaN));
        assertThrows(IllegalArgumentException.class, () -> account.deposit(Double.POSITIVE_INFINITY));
        assertEquals(10.0, account.getBalance(), 1e-9);
    }

    @Test
    void invalidWithdrawalAmountsAreRejected() {
        BankAccount account = new BankAccount("ACC-7", 10.0);
        assertThrows(IllegalArgumentException.class, () -> account.withdraw(0));
        assertThrows(IllegalArgumentException.class, () -> account.withdraw(-1));
        assertThrows(IllegalArgumentException.class, () -> account.withdraw(Double.NaN));
        assertThrows(IllegalArgumentException.class, () -> account.withdraw(Double.NEGATIVE_INFINITY));
        assertEquals(10.0, account.getBalance(), 1e-9);
    }

    @Test
    void invalidConstructorArgumentsAreRejected() {
        assertThrows(IllegalArgumentException.class, () -> new BankAccount(null, 0));
        assertThrows(IllegalArgumentException.class, () -> new BankAccount("   ", 0));
        assertThrows(IllegalArgumentException.class, () -> new BankAccount("ACC-8", -1));
        assertThrows(IllegalArgumentException.class, () -> new BankAccount("ACC-8", Double.NaN));
        assertThrows(IllegalArgumentException.class, () -> new BankAccount("ACC-8", Double.POSITIVE_INFINITY));
    }
}
