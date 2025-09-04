package com.example.helloapp;

import android.app.AlertDialog;
import android.content.DialogInterface;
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

import com.example.helloapp.repo.User;
import com.example.helloapp.repo.UserRepo;

public class RegisterActivity extends AppCompatActivity {

    private EditText firstName, lastName, dateOfBirth, email, phone, password, cPassword;
    private Button registerBtn;
    private TextView loginBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_register);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        init();
        loginBtn.setOnClickListener(v->{
            Intent intent = new Intent(RegisterActivity.this, LoginActivity.class);
            startActivity(intent);
            finish();
        });

        registerBtn.setOnClickListener(v->{
            String myFirstName = firstName.getText().toString();
            String myLastName = lastName.getText().toString();
            String myDateOfBirth = dateOfBirth.getText().toString();
            String myEmail = email.getText().toString();
            String myPhone = phone.getText().toString();
            String myPassword = password.getText().toString();
            String myConfirmPassword = cPassword.getText().toString();

            if(myFirstName.isEmpty()||myLastName.isEmpty() || myEmail.isEmpty() || myPhone.isEmpty() || myPassword.isEmpty() || myDateOfBirth.isEmpty()){
                Toast.makeText(this, "All inputs are required to register", Toast.LENGTH_SHORT).show();
            } else if (myPhone.length() != 10) {
                Toast.makeText(this, "Enter a valid phone number", Toast.LENGTH_SHORT).show();
            } else if (myPassword.length() < 6) {
                Toast.makeText(this, "Password must have more than 6 charters.", Toast.LENGTH_SHORT).show();
            } else if (!myPassword.equals(myConfirmPassword)) {
                Toast.makeText(this, "Password and confirm password not matching", Toast.LENGTH_SHORT).show();
            }else {
                User user = new User();
                UserRepo userRepo = new UserRepo(this);
                boolean userExist = userRepo.userExist(myEmail);
                if (userExist){
                    Toast.makeText(this, "User with this email already exist.", Toast.LENGTH_SHORT).show();
                }else {
                    user.setFname(myFirstName);
                    user.setLname(myLastName);
                    user.setEmail(myEmail);
                    user.setPhone(myPhone);
                    user.setDob(myDateOfBirth);
                    user.setPassword(myPassword);

                    if (userRepo.registerUser(user)){
                        lastName.setText("");
                        firstName.setText("");
                        email.setText("");
                        phone.setText("");
                        dateOfBirth.setText("");
                        password.setText("");
                        cPassword.setText("");

                        new AlertDialog.Builder(this)
                                .setIcon(R.drawable.welcome_img)
                                .setTitle("Bankerz   ")
                                .setMessage("Registration Successful.")
                                .setNeutralButton("OK", new DialogInterface.OnClickListener() {
                                    @Override
                                    public void onClick(DialogInterface dialog, int which) {}
                                })
                                .setPositiveButton("LOGIN", new DialogInterface.OnClickListener() {
                                    @Override
                                    public void onClick(DialogInterface dialog, int which) {
                                        startActivity(new Intent(RegisterActivity.this, LoginActivity.class));
                                        finish();
                                    }
                                }).show();
                    }else {
                        Toast.makeText(this, "Error creating user.", Toast.LENGTH_SHORT).show();
                    }
                }
            }
        });


    }

    public void init(){
        firstName = findViewById(R.id.firstNameInput);
        lastName = findViewById(R.id.lastNameInput);
        dateOfBirth = findViewById(R.id.dobInput);
        email = findViewById(R.id.emailInput);
        phone = findViewById(R.id.phoneInput);
        password = findViewById(R.id.passwordInput);
        cPassword = findViewById(R.id.confirmPasswordInput);
        registerBtn = findViewById(R.id.signupBtn);
        loginBtn = findViewById(R.id.loginLink);
    }
}