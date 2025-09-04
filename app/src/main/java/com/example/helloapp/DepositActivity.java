package com.example.helloapp;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.helloapp.repo.AccountRepo;
import com.example.helloapp.repo.TransactionRepo;
import com.example.helloapp.util.TransactionType;

public class DepositActivity extends AppCompatActivity {

    private Button depositButton;
    private TextView amountInput;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_deposit);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        init();
        int userId = getIntent().getIntExtra("id", -1);

        depositButton.setOnClickListener(v->{
            String amountStr = amountInput.getText().toString().trim();

            if (amountStr.isEmpty()) {
                Toast.makeText(this, "Enter amount", Toast.LENGTH_SHORT).show();
                return;
            }

            double amount = Double.parseDouble(amountStr);

            if (amount <= 0) {
                Toast.makeText(this, "Amount must be greater than 0", Toast.LENGTH_SHORT).show();
                return;
            }

            // Use AccountRepo to deposit
            AccountRepo accountRepo = new AccountRepo(this);
            TransactionRepo transaction = new TransactionRepo(this);
            boolean success = accountRepo.deposit(userId, amount);

            if (success) {
                transaction.addTransaction(userId,amount, TransactionType.DEPOSIT,"Deposit Successful");
                Toast.makeText(this, "Deposit Successful", Toast.LENGTH_SHORT).show();
                finish(); // go back to Dashboard
            } else {
                Toast.makeText(this, "Deposit Failed", Toast.LENGTH_SHORT).show();
                transaction.addTransaction(userId,amount, TransactionType.FAIL,"Deposit Failed");
            }
        });

    }

    private void init(){
        depositButton = findViewById(R.id.submitDepositBtn);
        amountInput = findViewById(R.id.amountInput);
    }
}