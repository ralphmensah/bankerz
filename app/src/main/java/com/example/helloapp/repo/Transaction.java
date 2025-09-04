package com.example.helloapp.repo;

import com.example.helloapp.util.TransactionType;

import java.time.LocalDateTime;

public class Transaction {
    private int transactionId;
    private int userId;
    private double amount;
    private TransactionType transactionType;
    private String description;
    private String createdAt;

    public Transaction() {
    }

    public Transaction(int transactionId, int userId, double amount, TransactionType transactionType, String description, String createdAt) {
        this.transactionId = transactionId;
        this.userId = userId;
        this.amount = amount;
        this.transactionType = transactionType;
        this.description = description;
        this.createdAt = createdAt;
    }


    //remove


    public Transaction( TransactionType transactionType, double amount, String createdAt) {
        this.transactionId = transactionId;
        this.amount = amount;
        this.transactionType = transactionType;
        this.description = description;
        this.createdAt = createdAt;
    }

    public Transaction(TransactionType transactionType, double amount, String description, String createdAt) {
        this.transactionType = transactionType;
        this.amount = amount;
        this.description = description;
        this.createdAt = createdAt;
    }

    public int getTransactionId() {
        return transactionId;
    }

    public void setTransactionId(int transactionId) {
        this.transactionId = transactionId;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public TransactionType getTransactionType() {
        return transactionType;
    }

    public void setTransactionType(TransactionType transactionType) {
        this.transactionType = transactionType;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(String createdAt) {
        this.createdAt = createdAt;
    }
}
