package com.dhruv.CoreBank.Services;

import com.dhruv.CoreBank.Model.Transactions;
import com.dhruv.CoreBank.Payload.TransactionDTO;
import jakarta.validation.Valid;

import java.util.List;

public interface TransactionService {
    List<Transactions> deposit(Long account_id, @Valid TransactionDTO transactionDTO);

    List<Transactions> withdraw(Long accountId, @Valid TransactionDTO transactionDTO);

    List<Transactions> getStatement(Long accountId);

    List<Transactions> fundtransfer(Long accountId1, Long accountId2,TransactionDTO transactionDTO);
}
