package com.example.helloapp.util;

public enum TransactionType {
    DEPOSIT,
    WITHDRAWAL,
    FAIL;


    public String toValue() {
        return this.name();
    }

    // Convert String -> enum
    public static TransactionType fromValue(String value) {
        return TransactionType.valueOf(value);
    }
}
