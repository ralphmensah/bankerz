package com.example.helloapp.dbConn;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DBAccess extends SQLiteOpenHelper {
    private static final String DB_NAME = "users_db";
    private static final int DB_VERSION = 7;

    public DBAccess(Context context){
        super(context, DB_NAME, null, DB_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase sqLiteDatabase){
        String createUsersTable = "CREATE TABLE IF NOT EXISTS users (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "fname TEXT," +
                "lname TEXT," +
                "dob TEXT," +
                "email TEXT UNIQUE," +
                "phone TEXT," +
                "password TEXT);";


        String createAccountsTable = "CREATE TABLE IF NOT EXISTS accounts (" +
                "account_id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "user_id INTEGER," +
                "account_number TEXT UNIQUE," +
                "balance REAL DEFAULT 0.0," +
                "account_type TEXT," +
                "created_at DATETIME DEFAULT CURRENT_TIMESTAMP," +
                "FOREIGN KEY(user_id) REFERENCES users(id) ON DELETE CASCADE);";


        String createTransactionsTable = "CREATE TABLE IF NOT EXISTS transactions (" +
                "transaction_id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "user_id INTEGER," +
                "amount REAL DEFAULT 0.0," +
                "transaction_type TEXT," +
                "description TEXT," +
                "created_at DATETIME DEFAULT CURRENT_TIMESTAMP);";

        sqLiteDatabase.execSQL(createUsersTable);
        sqLiteDatabase.execSQL(createAccountsTable);
        sqLiteDatabase.execSQL(createTransactionsTable);

    }

    @Override
    public void onConfigure(SQLiteDatabase db) {
        super.onConfigure(db);
        db.setForeignKeyConstraintsEnabled(true);
    }

    @Override
    public void onUpgrade(SQLiteDatabase sqLiteDatabase, int i, int i1){

        sqLiteDatabase.execSQL("DROP TABLE IF EXISTS transactions");
        sqLiteDatabase.execSQL("DROP TABLE IF EXISTS accounts");
        sqLiteDatabase.execSQL("DROP TABLE IF EXISTS users");
        onCreate(sqLiteDatabase);
    }
}
