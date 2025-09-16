package com.dhruv.CoreBank.Repositories;

import com.dhruv.CoreBank.Model.Account;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface AccountsRepository extends JpaRepository<Account,Long> {
    //Optional<Account> findByIdentity(String identity);

    boolean existsByIdentity(String identity);
}
