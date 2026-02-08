package com.ChoudharyBank.repo;

import com.ChoudharyBank.model.TransactionModel;

import java.io.IOException;
import java.time.LocalDate;
import java.util.List;

public interface TransactionRepository {
    void addTransaction(TransactionModel t) throws IOException;
    List<TransactionModel> getTransactionForAccount(String accountId, LocalDate from, LocalDate to) throws IOException;



}
