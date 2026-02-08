package com.ChoudharyBank.service;

import com.ChoudharyBank.model.TransactionModel;
import com.ChoudharyBank.model.TransactionType;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public interface TransactionService {
    void addTransaction(String accountId, TransactionType type, double amount, String note);
    List<TransactionModel> getTransactionForAccount(String accountId, LocalDate from, LocalDate to);
}
