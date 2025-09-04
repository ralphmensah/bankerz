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

public class WithdrawActivity extends AppCompatActivity {

    private TextView withdrawInput;
    private Button withdrawButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_withdraw);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        init();
        int userId = getIntent().getIntExtra("id", -1);

        withdrawButton.setOnClickListener(v->{
            String amountStr = withdrawInput.getText().toString().trim();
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
            boolean success = accountRepo.credit(userId, amount);

            if (success) {
                transaction.addTransaction(userId,amount, TransactionType.WITHDRAWAL,"Withdrawal Successful");
                Toast.makeText(this, "Withdrawal Successful", Toast.LENGTH_SHORT).show();
                finish(); // go back to Dashboard
            } else {
                transaction.addTransaction(userId,amount, TransactionType.FAIL,"Withdrawal Failed");
                Toast.makeText(this, "Withdrawal Failed", Toast.LENGTH_SHORT).show();
            }

        });
    }

    private void init(){
        withdrawInput = findViewById(R.id.withdrawAmountInput);
        withdrawButton= findViewById(R.id.submitWithdrawBtn);
    }
}