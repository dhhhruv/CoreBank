package com.dhruv.CoreBank.Repositories;


import com.dhruv.CoreBank.Model.Transactions;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TransactionRepository extends JpaRepository<Transactions,Long > {

}
