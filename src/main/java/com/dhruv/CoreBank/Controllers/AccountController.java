package com.dhruv.CoreBank.Controllers;

import com.dhruv.CoreBank.Model.Account;
import com.dhruv.CoreBank.Services.AccountService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/accounts")
public class AccountController {

    @Autowired
    AccountService accountService;

    @PostMapping("/createaccount")
    public ResponseEntity<Account> createAccount(@Valid @RequestBody Account account){

        Account newAccount= accountService.createAccount(account);
        return new ResponseEntity<>(newAccount , HttpStatus.CREATED);

    }

    @GetMapping("/getById/{account_id}")
    public ResponseEntity<Account> getAccountbyId(@PathVariable Long account_id){

        Account account_details = accountService.getAccountById(account_id);
        return new ResponseEntity<>(account_details , HttpStatus.FOUND);

    }

    @PutMapping("/closeaccount/{account_id}")
    public ResponseEntity<Account> closeAccount(@PathVariable Long account_id , @RequestBody Account account ){

        Account closeAccount = accountService.closeAccount(account_id , account);
        return new ResponseEntity<>(closeAccount, HttpStatus.OK);

    }

    @PutMapping("/updateAccount/{account_id}")
    public ResponseEntity<Account> updateStatus(@PathVariable Long account_id ,@RequestBody Account account){


        Account updatedAccount = accountService.updateAccount(account_id ,account);
        return new ResponseEntity<>(updatedAccount , HttpStatus.OK);

    }

    @GetMapping("/checkbalance/{account_id}")
    public ResponseEntity<Long> checkBalance(@PathVariable Long account_id){


        Long balance = accountService.checkBalance(account_id);
        return new ResponseEntity<>(balance, HttpStatus.FOUND);

    }






}
