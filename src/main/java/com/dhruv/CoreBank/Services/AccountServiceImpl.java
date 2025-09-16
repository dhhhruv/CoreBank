package com.dhruv.CoreBank.Services;

import com.dhruv.CoreBank.Model.Account;
import com.dhruv.CoreBank.Model.AccountStatus;
import com.dhruv.CoreBank.Repositories.AccountsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;
import java.util.UUID;
@Service
public class AccountServiceImpl implements AccountService{

    @Autowired
    AccountsRepository accountsRepository;

    @Override
    public Account createAccount(Account account) {

        Account newAccount = new Account();

        newAccount.setName(account.getName());
        newAccount.setDob(account.getDob());
        newAccount.setAddress(account.getAddress());
        newAccount.setBalance(0L);

        String cust_identity = account.getIdentity();
        if(accountsRepository.existsByIdentity(cust_identity)){
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT, "An account with identity '" + cust_identity + "' already exists."
            );
        }

        newAccount.setIdentity(account.getIdentity());
        newAccount.setCreatedAt(LocalDate.now());
        String accountNumber = UUID.randomUUID().toString();
        newAccount.setAccount_number(accountNumber);
        newAccount.setNominee_name(account.getNominee_name());
        newAccount.setNominee_age(account.getNominee_age());
        newAccount.setNominee_relationship(account.getNominee_relationship());

        newAccount.setStatus(AccountStatus.ACTIVE);
        return accountsRepository.save(newAccount);

    }

    @Override
    public Account getAccountById(Long accountId) {

        Account account =  accountsRepository.findById(accountId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Account with ID " + accountId + " not found"));

        return account;


    }

    @Override
    public Account closeAccount( Long account_id, Account account) {

        Account myaccount =  accountsRepository.findById(account_id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Account with ID " + account_id + " not found"));

        myaccount.setStatus(AccountStatus.CLOSE);
        Account closeAccount = accountsRepository.save(myaccount);

        return closeAccount;
    }

    @Override
    public Account updateAccount(Long account_id , Account account) {

        Account myaccount =  accountsRepository.findById(account_id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Account with ID " + account_id + " not found"));

        myaccount.setAddress(account.getAddress());
        myaccount.setNominee_name(account.getNominee_name());
        myaccount.setNominee_age(account.getNominee_age());
        myaccount.setNominee_relationship(account.getNominee_relationship());
        Account updatedAccount = accountsRepository.save(myaccount);;
        return updatedAccount;


    }

    @Override
    public Long checkBalance(Long account_id) {

        Account myaccount = accountsRepository.findById(account_id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Account with ID " + account_id + " not found"));


        return myaccount.getBalance();
    }


}
