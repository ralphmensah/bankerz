package com.example.helloapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.helloapp.repo.UserRepo;

public class LoginActivity extends AppCompatActivity {

    private EditText email, password;
    private Button login;
    private TextView register;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_login);

        init();

        register.setOnClickListener(view -> {
            Intent registerIntent = new Intent(LoginActivity.this, RegisterActivity.class);
            startActivity(registerIntent);
        });

        login.setOnClickListener(view -> {
            String myEmail = email.getText().toString();
            String myPassword = password.getText().toString();

            if (myEmail.isEmpty() || myPassword.isEmpty()){
                Toast.makeText(this, "Enter email and password to login.", Toast.LENGTH_SHORT).show();
            }else {
                UserRepo userRepo = new UserRepo(this);
                userRepo.loginUser(myEmail, myPassword, this);
            }
        });

    }

    public void init(){
        email = findViewById(R.id.emailInput);
        password = findViewById(R.id.passwordInput);
        login = findViewById(R.id.loginBtn);
        register = findViewById(R.id.signupLink);
    }
}