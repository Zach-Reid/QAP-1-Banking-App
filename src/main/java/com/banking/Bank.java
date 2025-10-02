package com.banking;

import java.util.HashMap;
import java.util.Map;

public class Bank {
    private final Map<String, Account> accounts = new HashMap<>();

    public Account createAccount(String accountId) {
        if (accounts.containsKey(accountId)) {
            throw new IllegalArgumentException("Account already exists with ID: " + accountId);
        }
        Account account = new Account(accountId);
        accounts.put(accountId, account);
        return account;
    }

    public Account getAccount(String accountId) {
        Account account = accounts.get(accountId);
        if (account == null) {
            throw new IllegalArgumentException("No account found with ID: " + accountId);
        }
        return account;
    }
}
