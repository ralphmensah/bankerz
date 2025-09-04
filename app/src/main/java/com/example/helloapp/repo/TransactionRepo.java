package com.example.helloapp.repo;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.example.helloapp.dbConn.DBAccess;
import com.example.helloapp.util.TransactionType;

import java.util.ArrayList;
import java.util.List;

public class TransactionRepo extends DBAccess {
    public TransactionRepo(Context context) {
        super(context);
    }


    public void addTransaction(int userId, double amount, TransactionType type, String description) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("user_id", userId);
        values.put("amount", amount);
        values.put("transaction_type", type.toValue());
        values.put("description", description);

        db.insert("transactions", null, values);
        db.close();
    }

//    public List<Transaction> getTransactionsByUser(int userId) {
//        List<Transaction> transactions = new ArrayList<>();
//        SQLiteDatabase db = this.getReadableDatabase();
//
//        Cursor cursor = db.rawQuery(
//                "SELECT transaction_type,amount,  description, created_at " +
//                        "FROM transactions WHERE user_id=? ORDER BY created_at DESC",
//                new String[]{String.valueOf(userId)}
//        );
//
//        if (cursor.moveToFirst()) {
//            do {
//                int transactionId= cursor.getInt(0);
//                int _userId = cursor.getInt(1);
//                double amount = cursor.getDouble(2);
//                TransactionType type = TransactionType.fromValue(cursor.getString(3)) ;
//                String desc = cursor.getString(4);
//                String time = cursor.getString(5);
//
//
//                Transaction txn = new Transaction(transactionId,_userId,amount, type, desc, time);
//                transactions.add(txn);
//            } while (cursor.moveToNext());
//        }
//
//        cursor.close();
//        db.close();
//        return transactions;
//    }
//


    public List<Transaction> getLastTransactionsByUser(int userId, int limit) {
        List<Transaction> transactions = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.rawQuery(
                "SELECT transaction_type, amount, description, created_at " +
                        "FROM transactions WHERE user_id=? ORDER BY created_at DESC LIMIT ?",
                new String[]{String.valueOf(userId), String.valueOf(limit)}
        );

        if (cursor.moveToFirst()) {
            do {
                TransactionType type = TransactionType.fromValue(cursor.getString(0)) ;
                double amount = cursor.getDouble(1);
                String desc = cursor.getString(2);
                String time = cursor.getString(3);
                Transaction txn = new Transaction(type, amount,desc, time);
                transactions.add(txn);
            } while (cursor.moveToNext());
        }

        cursor.close();
        db.close();
        return transactions;
    }

    public double getTotalDeposits(int userId) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery(
                "SELECT SUM(amount) FROM transactions WHERE user_id=? AND transaction_type='DEPOSIT'",
                new String[]{String.valueOf(userId)}
        );

        double total = 0;
        if (cursor.moveToFirst()) {
            total = cursor.getDouble(0);
        }
        cursor.close();
        db.close();
        return total;
    }

    public double getTotalWithdrawals(int userId) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery(
                "SELECT SUM(amount) FROM transactions WHERE user_id=? AND transaction_type='WITHDRAW'",
                new String[]{String.valueOf(userId)}
        );

        double total = 0;
        if (cursor.moveToFirst()) {
            total = cursor.getDouble(0);
        }
        cursor.close();
        db.close();
        return total;
    }

}
