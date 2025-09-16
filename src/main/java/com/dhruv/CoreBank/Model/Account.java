package com.dhruv.CoreBank.Model;

import jakarta.persistence.*;

import lombok.*;


import java.time.LocalDate;
import java.util.Date;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "Accounts")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Account {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long account_id;
    private String account_number;
    private String name;
    private Date dob;
    private String identity;
    private String address;
    private Long balance;
    private AccountStatus Status;
    private Boolean isNominee;
    private String nominee_name;
    private String nominee_relationship;
    private String nominee_age;
    private LocalDate createdAt;

    @OneToMany(mappedBy = "account", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Transactions> transactions;

    public LocalDate getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDate createdAt) {
        this.createdAt = createdAt;
    }

    public String getNominee_age() {
        return nominee_age;
    }

    public void setNominee_age(String nominee_age) {
        this.nominee_age = nominee_age;
    }

    public String getNominee_relationship() {
        return nominee_relationship;
    }

    public void setNominee_relationship(String nominee_relationship) {
        this.nominee_relationship = nominee_relationship;
    }

    public String getNominee_name() {
        return nominee_name;
    }

    public void setNominee_name(String nominee_name) {
        this.nominee_name = nominee_name;
    }

    public AccountStatus getStatus() {
        return Status;
    }

    public void setStatus(AccountStatus status) {
        Status = status;
    }

    public Long getBalance() {
        return balance;
    }

    public void setBalance(Long balance) {
        this.balance = balance;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }


    public String getIdentity() {
        return identity;
    }

    public void setIdentity(String identity) {
        this.identity = identity;
    }

    public Date getDob() {
        return dob;
    }

    public void setDob(Date dob) {
        this.dob = dob;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAccount_number() {
        return account_number;
    }

    public void setAccount_number(String account_number) {
        this.account_number = account_number;
    }

    public Boolean getNominee() {
        return isNominee;
    }

    public void setNominee(Boolean nominee) {
        isNominee = nominee;
    }

    public Long getAccount_id() {
        return account_id;
    }

    public void setAccount_id(Long account_id) {
        this.account_id = account_id;
    }

    public List<Transactions> getTransactions() {
        return transactions;
    }

    public void setTransactions(List<Transactions> transactions) {
        this.transactions = transactions;
    }
}
