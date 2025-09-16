package com.dhruv.CoreBank.Services;

import com.dhruv.CoreBank.Model.Account;
import jakarta.validation.Valid;

public interface AccountService {
    public Account createAccount(@Valid Account account);

    Account getAccountById(Long accountId);

    Account closeAccount( Long account_id,Account account);

    Account updateAccount(Long account_id , Account account);

    Long checkBalance(Long account_id);
}
