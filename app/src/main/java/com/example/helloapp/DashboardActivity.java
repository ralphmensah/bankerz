package com.example.helloapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.helloapp.repo.AccountRepo;
import com.example.helloapp.repo.Transaction;
import com.example.helloapp.repo.TransactionRepo;
import com.example.helloapp.util.TransactionAdapter;
import com.example.helloapp.util.Util;

import java.util.List;

public class DashboardActivity extends AppCompatActivity {

    private TextView  welcomeText,balanceAmount;
    private Button depositButton,withdrawButton;

    private int userId;
    private String data_name;
    private double balance;
    private RecyclerView transactionList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_dashboard);



        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        init();
        transactionList.setLayoutManager(new LinearLayoutManager(this));

        TransactionRepo transactionRepo = new TransactionRepo(this);
        List<Transaction> transactions = transactionRepo.getLastTransactionsByUser(userId, 8);



        TransactionAdapter adapter = new TransactionAdapter(transactions);
        transactionList.setAdapter(adapter);

        data_name = getIntent().getStringExtra("lname");
        balance = getIntent().getDoubleExtra("balance", 0.0);
        userId =  getIntent().getIntExtra("id", -1);
        String accountType = getIntent().getStringExtra("account_type");
        String accountNumber = getIntent().getStringExtra("account_number");


        welcomeText.setText("Welcome, "+ Util.toTitleCase(data_name)+"\uD83D\uDC4B");
        balanceAmount.setText(String.format("%s%s", getString(R.string.ghs), balance));


        withdrawButton.setOnClickListener(view -> {
            Intent withdrawIntent = new Intent(DashboardActivity.this, WithdrawActivity.class);
            withdrawIntent.putExtra("id", userId);
            startActivity(withdrawIntent);
        });

        depositButton.setOnClickListener(view -> {
            Intent depositIntent = new Intent(DashboardActivity.this, DepositActivity.class);
            depositIntent.putExtra("id", userId);
            startActivity(depositIntent);
        });

    }

    public void init(){
        welcomeText =  findViewById(R.id.welcomeText);
        balanceAmount = findViewById(R.id.balanceAmount);
        depositButton = findViewById(R.id.depositBtn);
        withdrawButton = findViewById(R.id.withdrawBtn);
        transactionList = findViewById(R.id.recentTransactionList);

    }

    @Override
    protected void onResume() {
        super.onResume();

        if (userId != -1) {
            AccountRepo accountRepo = new AccountRepo(this);
            double updatedBalance = accountRepo.getBalance(userId);

            balanceAmount.setText(String.format("%s %.2f", getString(R.string.ghs), updatedBalance));

            // Update transactions
            TransactionRepo transactionRepo = new TransactionRepo(this);
            List<Transaction> updatedTransactions = transactionRepo.getLastTransactionsByUser(userId, 8);

            TransactionAdapter adapter = new TransactionAdapter(updatedTransactions);
            transactionList.setAdapter(adapter);
        }
    }
}