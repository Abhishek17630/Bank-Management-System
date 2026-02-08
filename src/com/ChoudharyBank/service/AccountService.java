package com.ChoudharyBank.service;

import com.ChoudharyBank.model.AccountModel;
import com.ChoudharyBank.model.AccountType;

import java.util.List;

public interface AccountService {

    boolean createAccount(String customerId, AccountType type, double initialDeposit);
    boolean createAccount(String customerId, AccountType type, double initialDeposit, double extraParam);
    AccountModel getAccountById(String accountId);
    List<AccountModel> findAll();
    boolean closedAccount(String accountId);
    boolean deposit(String accountId, double amount);
    boolean withdraw(String accountId, double amount);
    boolean transfer(String fromAccountId, String toAccountId, double amount);
    void applyMonthlyInterest();

}
