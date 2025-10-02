package com.banking;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
//Unit tests to ensure functionality, including depositing, withdrawing, and testing invalid actions.
public class BankTest {

    @Test
    void testDepositIncreasesBalance() {
        Bank bank = new Bank();
        Account account = bank.createAccount("A123");
        account.deposit(200.0);
        assertEquals(200.0, account.getBalance());
    }

    @Test
    void testWithdrawDecreasesBalance() {
        Bank bank = new Bank();
        Account account = bank.createAccount("A456");
        account.deposit(300.0);
        account.withdraw(100.0);
        assertEquals(200.0, account.getBalance());
    }

    @Test
    void testOverdraftThrowsException() {
        Bank bank = new Bank();
        Account account = bank.createAccount("A789");
        account.deposit(50.0);
        Exception exception = assertThrows(IllegalStateException.class, () -> {
            account.withdraw(100.0);
        });
        assertEquals("Insufficient funds.", exception.getMessage());
    }
}
