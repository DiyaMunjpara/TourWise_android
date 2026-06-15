package com.example.tourwise;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class ItineraryActivity extends AppCompatActivity {

    EditText cityInput, dayInput;
    TextView resultText;
    Button generateBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_itinerary);

        cityInput = findViewById(R.id.cityInput);
        dayInput = findViewById(R.id.dayInput);
        resultText = findViewById(R.id.resultText);
        generateBtn = findViewById(R.id.generateBtn);

        generateBtn.setOnClickListener(v -> {

            String city = cityInput.getText().toString().trim();
            String daysStr = dayInput.getText().toString().trim();

            if (city.isEmpty()) city = "Surat";
            int days = 1;

            try {
                days = Integer.parseInt(daysStr);
            } catch (Exception e) {
                days = 1;
            }

            resultText.setText(generatePlan(city, days));
        });
    }

    private String generatePlan(String city, int days) {

        StringBuilder plan = new StringBuilder();

        plan.append("📍 Travel Plan for ").append(city).append("\n\n");

        if (days >= 1) {
            plan.append("🗓 Day 1\n")
                    .append("🌅 Morning: Dumas Beach\n")
                    .append("🍽 Breakfast: Local Street Food\n")
                    .append("🏛 Afternoon: ISKCON Temple\n")
                    .append("🛍 Evening: City Market\n")
                    .append("🍛 Dinner: Famous Restaurant\n\n");
        }

        if (days >= 2) {
            plan.append("🗓 Day 2\n")
                    .append("🌅 Morning: Riverfront Walk\n")
                    .append("🏛 Afternoon: Science Centre\n")
                    .append("🛍 Evening: VR Mall\n")
                    .append("🍛 Dinner: Food Court\n\n");
        }

        if (days >= 3) {
            plan.append("🗓 Day 3\n")
                    .append("🌅 Morning: Park Visit\n")
                    .append("🏛 Afternoon: Museum\n")
                    .append("🛍 Evening: Shopping Street\n")
                    .append("🍛 Dinner: Rooftop Cafe\n");
        }

        return plan.toString();
    }
}