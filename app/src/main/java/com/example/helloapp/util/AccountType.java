package com.example.helloapp.util;

public enum AccountType {
    SAVINGS,
    CURRENT;


    // Convert enum → String
    public String toValue() {
        return this.name(); // "SAVINGS" or "CURRENT"
    }

    // Convert String → enum
    public static AccountType fromValue(String value) {
        return AccountType.valueOf(value);
    }
}
