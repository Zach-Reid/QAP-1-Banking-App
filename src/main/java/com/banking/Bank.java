package com.banking;

import java.util.HashMap;
import java.util.Map;
//Manages multiple accounts, creating accounts, and retrieving existing accounts via the account number.
public class Bank {
    private final Map<String, Account> accounts = new HashMap<>();
    //Create an account in the bank, ensure it has a new ID.
    public Account createAccount(String accountId) {
        if (accounts.containsKey(accountId)) {
            throw new IllegalArgumentException("Account already exists with ID: " + accountId);
        }
        Account account = new Account(accountId);
        accounts.put(accountId, account);
        return account;
    }
    //Find an account using an ID.
    public Account getAccount(String accountId) {
        Account account = accounts.get(accountId);
        if (account == null) {
            throw new IllegalArgumentException("No account found with ID: " + accountId);
        }
        return account;
    }
}
