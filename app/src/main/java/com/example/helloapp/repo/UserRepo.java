package com.example.helloapp.repo;

import android.annotation.SuppressLint;
import android.app.AlertDialog;
import android.content.ContentValues;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.widget.Toast;

import com.example.helloapp.DashboardActivity;
import com.example.helloapp.LoginActivity;
import com.example.helloapp.R;
import com.example.helloapp.RegisterActivity;
import com.example.helloapp.dbConn.DBAccess;
import com.example.helloapp.util.AccountType;

public class UserRepo extends DBAccess {
    public UserRepo(Context context){
        super(context);
    }

    //user exist
    public boolean userExist(String email){
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(
                "users",
                new String[]{"id"},
                "email=?",
                new String[]{email},
                null, null, null
        );
        boolean exist = cursor.getCount() > 0;
        cursor.close();
        return exist;
    }

    //Register user
    public boolean registerUser(User user){
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("fname", user.getFname());
        values.put("lname", user.getLname());
        values.put("email", user.getEmail());
        values.put("phone", user.getPhone());
        values.put("dob", user.getDob());
        values.put("password", user.getPassword());

        long userId = db.insert("users", null, values);

        if (userId == -1) {
            return false; // user insert failed
        }
        //create account on registration
        ContentValues accountValues = new ContentValues();
        accountValues.put("user_id", userId);
        accountValues.put("account_number", generateAccountNumber());
        accountValues.put("balance", 5000.0);
        accountValues.put("account_type", AccountType.SAVINGS.toValue());

        long accountId = db.insert("accounts", null, accountValues);

        return accountId != -1;
    }


    //Login user
    @SuppressLint("Range")
    public void loginUser(String email, String password, Context context){
        SQLiteDatabase db = this.getReadableDatabase();
        String query = "SELECT u.id, u.fname, u.lname, u.email, u.phone, u.dob, " +
                "a.account_number, a.balance, a.account_type " +
                "FROM users u " +
                "LEFT JOIN accounts a ON u.id = a.user_id " +
                "WHERE u.email = ? AND u.password = ?";


        Cursor cursor = db.rawQuery(query, new String[]{email, password});

        if (cursor != null && cursor.moveToFirst()){

            int db_id = cursor.getInt(cursor.getColumnIndex("id"));
            String db_fname = cursor.getString(cursor.getColumnIndex("fname"));
            String db_lname = cursor.getString(cursor.getColumnIndex("lname"));
            String db_email = cursor.getString(cursor.getColumnIndex("email"));
            String db_phone = cursor.getString(cursor.getColumnIndex("phone"));

            // Account details
            String accountNumber = cursor.getString(cursor.getColumnIndex("account_number"));
            double balance = cursor.getDouble(cursor.getColumnIndex("balance"));
            String accountType = cursor.getString(cursor.getColumnIndex("account_type"));


            cursor.close();

            Intent intent = new Intent(context, DashboardActivity.class);
            intent.putExtra("id", db_id);
            intent.putExtra("fname", db_fname);
            intent.putExtra("lname", db_lname);

            intent.putExtra("account_number", accountNumber);
            intent.putExtra("balance", balance);
            intent.putExtra("account_type", accountType);

            context.startActivity(intent);
            Toast.makeText(context, "Login Successful.", Toast.LENGTH_SHORT).show();

        }else {
            if (cursor != null){
                cursor.close();
            }
            new AlertDialog.Builder(context)
                    .setIcon(R.drawable.welcome_img)
                    .setTitle("Bankers")
                    .setMessage("Login failed, Check email and password and try again.")
                    .setNeutralButton("Try Again", new DialogInterface.OnClickListener() {
                        @Override
                        public void onClick(DialogInterface dialog, int which) {}
                    }).show();
        }
    }

    public double getUserAccountBalance(int userId) {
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


    public double getUserAccountBalanceByEmail(String email) {
        SQLiteDatabase db = this.getReadableDatabase();
        double balance = 0.0;

        Cursor cursor = db.rawQuery(
                "SELECT a.balance " +
                        "FROM accounts a " +
                        "INNER JOIN users u ON a.user_id = u.id " +
                        "WHERE u.email = ?",
                new String[]{email}
        );

        if (cursor != null && cursor.moveToFirst()) {
            balance = cursor.getDouble(cursor.getColumnIndexOrThrow("balance"));
            cursor.close();
        }

        return balance;
    }

     private String generateAccountNumber() {
        return "ACC" + System.currentTimeMillis(); // example: ACC16938564599
    }
}
