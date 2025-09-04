package com.example.helloapp.repo;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.example.helloapp.dbConn.DBAccess;

public class AccountRepo extends DBAccess {
    public AccountRepo(Context context) {
        super(context);
    }


    // Get account number
    public String getAccountNumber(int userId) {
        SQLiteDatabase db = this.getReadableDatabase();
        String accountNumber = null;

        Cursor cursor = db.rawQuery(
                "SELECT account_number FROM accounts WHERE user_id = ?",
                new String[]{String.valueOf(userId)}
        );

        if (cursor != null && cursor.moveToFirst()) {
            accountNumber = cursor.getString(cursor.getColumnIndexOrThrow("account_number"));
            cursor.close();
        }

        return accountNumber;
    }

    public Double getBalance(int userId) {
        SQLiteDatabase db = this.getReadableDatabase();
        Double balance = null;

        Cursor cursor = db.rawQuery(
                "SELECT balance FROM accounts WHERE user_id = ?",
                new String[]{String.valueOf(userId)}
        );

        if (cursor != null && cursor.moveToFirst()) {
            balance = cursor.getDouble(cursor.getColumnIndexOrThrow("balance"));
            cursor.close();
        }

        return balance;
    }

    // Deposit (add to balance)
    public boolean deposit(int userId, double amount) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.execSQL(
                "UPDATE accounts SET balance = balance + ? WHERE user_id = ?",
                new Object[]{amount, userId}
        );
        return true;
    }

    // Credit (subtract from balance if enough funds)
    public boolean credit(int userId, double amount) {
        SQLiteDatabase db = this.getWritableDatabase();

        double balance = 0.0;
        Cursor cursor = db.rawQuery(
                "SELECT balance FROM accounts WHERE user_id = ?",
                new String[]{String.valueOf(userId)}
        );

        if (cursor != null && cursor.moveToFirst()) {
            balance = cursor.getDouble(cursor.getColumnIndexOrThrow("balance"));
            cursor.close();
        }

        if (balance >= amount) {
            db.execSQL(
                    "UPDATE accounts SET balance = balance - ? WHERE user_id = ?",
                    new Object[]{amount, userId}
            );
            return true;
        } else {
            return false; // if insufficient funds
        }
    }


    public double getBalanceFromId(int userId) {
        SQLiteDatabase db = this.getReadableDatabase();
        double balance = 0.0;

        Cursor cursor = db.rawQuery(
                "SELECT balance FROM accounts WHERE user_id = ?",
                new String[]{String.valueOf(userId)}
        );

        if (cursor != null && cursor.moveToFirst()) {
            balance = cursor.getDouble(cursor.getColumnIndexOrThrow("balance"));
            cursor.close();
        }

        return balance;
    }



}
