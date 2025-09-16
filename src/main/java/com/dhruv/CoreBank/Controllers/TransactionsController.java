package com.dhruv.CoreBank.Controllers;


import com.dhruv.CoreBank.Model.Transactions;
import com.dhruv.CoreBank.Payload.TransactionDTO;
import com.dhruv.CoreBank.Services.TransactionService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/transactions")
public class TransactionsController {

    @Autowired
    TransactionService transactionService;

    @PostMapping("/deposit/{account_id}")
    public ResponseEntity<List<Transactions>> deposit(@PathVariable Long account_id, @Valid @RequestBody TransactionDTO transactionDTO){



        List<Transactions> deposit = transactionService.deposit(account_id, transactionDTO);
        return new ResponseEntity<>(deposit,HttpStatus.OK);

    }

    @PostMapping("/withdraw/{account_id}")
    public ResponseEntity<List<Transactions>> withdraw(@PathVariable Long account_id, @Valid @RequestBody TransactionDTO transactionDTO){



        List<Transactions> withdraw = transactionService.withdraw(account_id, transactionDTO);
        return new ResponseEntity<>(withdraw,HttpStatus.OK);

    }
    @GetMapping("/viewstatement/{account_id}")
    public ResponseEntity<List<Transactions>> getStatement(@PathVariable Long account_id){

        List<Transactions> getStatement = transactionService.getStatement(account_id);
        return new ResponseEntity<>(getStatement , HttpStatus.FOUND);


    }

    @PostMapping("/fundtransfer/{account_id1}/{account_id2}")
    public ResponseEntity<List<Transactions>> transferAmt(@PathVariable Long account_id1 ,@PathVariable Long account_id2 , @Valid @RequestBody TransactionDTO transactionDTO){

        List<Transactions> fundtransfer = transactionService.fundtransfer(account_id1,account_id2,transactionDTO);
        return new ResponseEntity<>(fundtransfer , HttpStatus.OK);

    }





}
