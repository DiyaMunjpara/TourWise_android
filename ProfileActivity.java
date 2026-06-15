package com.example.tourwise;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class ProfileActivity extends AppCompatActivity {

    TextView name, email, phone;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        name = findViewById(R.id.nameText);
        email = findViewById(R.id.emailText);
        phone = findViewById(R.id.phoneText);

        // Demo data (you can later connect login data here)
        name.setText("Name: TourWise User");
        email.setText("Email: user@tourwise.com");
        phone.setText("Phone: +91 98765 43210");
    }
}