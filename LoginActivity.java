package com.example.tourwise;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class LoginActivity extends AppCompatActivity {

    EditText email, password;
    Button loginBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        // CONNECT UI
        email = findViewById(R.id.email);
        password = findViewById(R.id.password);
        loginBtn = findViewById(R.id.loginBtn);

        // LOGIN BUTTON ACTION
        loginBtn.setOnClickListener(v -> {

            String userEmail = email.getText().toString().trim();
            String userPass = password.getText().toString().trim();

            // VALIDATION
            if (userEmail.isEmpty()) {
                email.setError("Enter email");
                return;
            }

            if (userPass.isEmpty()) {
                password.setError("Enter password");
                return;
            }

            // TEMP LOGIN LOGIC (NO DATABASE YET)
            if (userEmail.equals("admin") && userPass.equals("1234")) {

                Toast.makeText(LoginActivity.this,
                        "Login Successful",
                        Toast.LENGTH_SHORT).show();

                // GO TO LOCATION SCREEN
                Intent intent = new Intent(LoginActivity.this, LocationActivity.class);
                startActivity(intent);
                finish();

            } else {
                Toast.makeText(LoginActivity.this,
                        "Invalid email or password",
                        Toast.LENGTH_SHORT).show();
            }
        });
    }
}