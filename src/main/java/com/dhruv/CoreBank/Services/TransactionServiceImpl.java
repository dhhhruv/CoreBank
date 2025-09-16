package com.dhruv.CoreBank.Services;

import com.dhruv.CoreBank.Model.Account;
import com.dhruv.CoreBank.Model.AccountStatus;
import com.dhruv.CoreBank.Model.TransactionType;
import com.dhruv.CoreBank.Model.Transactions;
import com.dhruv.CoreBank.Payload.TransactionDTO;
import com.dhruv.CoreBank.Repositories.AccountsRepository;
import com.dhruv.CoreBank.Repositories.TransactionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.List;

@Transactional
@Service
public class TransactionServiceImpl implements TransactionService{

    @Autowired
    TransactionRepository transactionRepository;

    @Autowired
    AccountsRepository accountsRepository;

    @Override
    public List<Transactions> deposit(Long account_id, TransactionDTO transactionDTO) {

        Long depositAmt= transactionDTO.getAmount();
        Transactions newtransaction = new Transactions();


        Account myaccount =  accountsRepository.findById(account_id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Account with ID " + account_id + " not found"));

        if(myaccount.getStatus() != AccountStatus.ACTIVE){
            throw new IllegalStateException("Deposits can only be made to active accounts.");
        }

        Long balance = myaccount.getBalance();
        balance+=depositAmt;
        myaccount.setBalance(balance);

        newtransaction.setAccount(myaccount);
        newtransaction.setTransactionType(TransactionType.DEPOSIT);
        newtransaction.setTransaction_amt(depositAmt);
        newtransaction.setBalance(myaccount.getBalance());
        newtransaction.setTransactionDateTime(LocalDateTime.now());
        accountsRepository.save(myaccount);
        transactionRepository.save(newtransaction);

        return myaccount.getTransactions();


    }

    @Override
    public List<Transactions> withdraw(Long account_id, TransactionDTO transactionDTO) {

        Long withdrawAmt= transactionDTO.getAmount();
        Transactions newtransaction = new Transactions();


        Account myaccount =  accountsRepository.findById(account_id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Account with ID " + account_id + " not found"));

        if(myaccount.getStatus() != AccountStatus.ACTIVE){
            throw new IllegalStateException("Deposits can only be made to active accounts.");
        }

        Long balance = myaccount.getBalance();
        balance-=withdrawAmt;
        myaccount.setBalance(balance);

        newtransaction.setAccount(myaccount);
        newtransaction.setTransactionType(TransactionType.WITHDRAW);
        newtransaction.setTransaction_amt(withdrawAmt);
        newtransaction.setBalance(myaccount.getBalance());
        newtransaction.setTransactionDateTime(LocalDateTime.now());
        accountsRepository.save(myaccount);
        transactionRepository.save(newtransaction);
        return myaccount.getTransactions();


    }

    @Override
    public List<Transactions> getStatement(Long account_id) {

        Account myaccount = accountsRepository.findById(account_id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Account with ID " + account_id + " not found"));

        return myaccount.getTransactions();



    }

    @Override
    public List<Transactions> fundtransfer(Long account_id1, Long account_id2 , TransactionDTO transactionDTO) {


        Account myaccount1= accountsRepository.findById(account_id1)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Account with ID " + account_id1 + " not found"));
        Account myaccount2=accountsRepository.findById(account_id2)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Account with ID " + account_id2 + " not found"));

        Long transferAmt= transactionDTO.getAmount();
        Transactions newtransaction1 = new Transactions();
        Transactions newtransaction2 = new Transactions();


        Long balance1 = myaccount1.getBalance();
        balance1-=transferAmt;
        myaccount1.setBalance(balance1);

        Long balance2 = myaccount2.getBalance();
        balance2+=transferAmt;
        myaccount2.setBalance(balance2);

        newtransaction1.setAccount(myaccount1);
        newtransaction1.setTransactionType(TransactionType.TRANSFER);
        newtransaction1.setTransaction_amt(transferAmt);
        newtransaction1.setBalance(myaccount1.getBalance());
        newtransaction1.setTransactionDateTime(LocalDateTime.now());
        accountsRepository.save(myaccount1);
        transactionRepository.save(newtransaction1);

        newtransaction2.setAccount(myaccount2);
        newtransaction2.setTransactionType(TransactionType.DEPOSIT);
        newtransaction2.setTransaction_amt(transferAmt);
        newtransaction2.setBalance(myaccount2.getBalance());
        newtransaction2.setTransactionDateTime(LocalDateTime.now());
        accountsRepository.save(myaccount2);
        transactionRepository.save(newtransaction2);


        return myaccount1.getTransactions();
    }


}
