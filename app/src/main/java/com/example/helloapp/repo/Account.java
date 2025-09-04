package com.example.helloapp.repo;

import com.example.helloapp.util.AccountType;

public class Account {
    private Integer accoundId,userId;
    private String accountNumber;
    private Double balance;
    private AccountType accountType;
    private  String created_at;

    public  Account(){}
    public Account(Integer accoundId, Integer userId, String accountNumber, Double balance, AccountType accountType, String created_at) {
        this.accoundId = accoundId;
        this.userId = userId;
        this.accountNumber = accountNumber;
        this.balance = balance;
        this.accountType = accountType;
        this.created_at = created_at;
    }

    public Integer getAccoundId() {
        return accoundId;
    }

    public void setAccoundId(Integer accoundId) {
        this.accoundId = accoundId;
    }

    public Integer getUserId() {
        return userId;
    }

    public void setUserId(Integer userId) {
        this.userId = userId;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public Double getBalance() {
        return balance;
    }

    public void setBalance(Double balance) {
        this.balance = balance;
    }

    public AccountType getAccountType() {
        return accountType;
    }

    public void setAccountType(AccountType accountType) {
        this.accountType = accountType;
    }

    public String getCreated_at() {
        return created_at;
    }

    public void setCreated_at(String created_at) {
        this.created_at = created_at;
    }
}
