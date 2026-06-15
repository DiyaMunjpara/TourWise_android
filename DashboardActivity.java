package com.example.tourwise;

import android.content.Intent;
import android.os.Bundle;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;


import androidx.appcompat.app.AppCompatActivity;

public class DashboardActivity extends AppCompatActivity {

    String country, state, city;

    TextView cityTitle;

    RelativeLayout exploreCard, hotelCard, shoppingCard, mapCard,
            itineraryCard, translateCard, audioCard, restaurantCard;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        // ===================== GET DATA =====================
        country = getIntent().getStringExtra("country");
        state = getIntent().getStringExtra("state");
        city = getIntent().getStringExtra("city");

        if (city == null || city.trim().isEmpty()) {
            city = "Surat";
        }

        // ===================== INIT UI =====================
        cityTitle = findViewById(R.id.cityTitle);

        exploreCard = findViewById(R.id.exploreCard);
        hotelCard = findViewById(R.id.hotelCard);
        shoppingCard = findViewById(R.id.shoppingCard);
        mapCard = findViewById(R.id.mapCard);
        itineraryCard = findViewById(R.id.itineraryCard);
        translateCard = findViewById(R.id.translateCard);
        audioCard = findViewById(R.id.audioCard);
        restaurantCard = findViewById(R.id.restaurantCard);

        // ===================== TITLE =====================
        cityTitle.setText(city + " Travel Dashboard");

        // ===================== EXPLORE =====================
        exploreCard.setOnClickListener(v -> {
            Intent i = new Intent(DashboardActivity.this, PlaceDetailsActivity.class);
            i.putExtra("city", city);
            startActivity(i);
        });

        // ===================== HOTELS =====================
        hotelCard.setOnClickListener(v -> {
            Intent i = new Intent(DashboardActivity.this, HotelActivity.class);
            i.putExtra("city", city);
            startActivity(i);
        });

        // ===================== SHOPPING =====================
        shoppingCard.setOnClickListener(v -> {
            Intent i = new Intent(DashboardActivity.this, ShoppingActivity.class);
            i.putExtra("city", city);
            startActivity(i);
        });

        // ===================== MAP =====================
        mapCard.setOnClickListener(v -> {
            Intent i = new Intent(DashboardActivity.this, MapActivity.class);
            i.putExtra("city", city);
            startActivity(i);
        });

        // ===================== ITINERARY =====================
        itineraryCard.setOnClickListener(v -> {
            Intent i = new Intent(DashboardActivity.this, ItineraryActivity.class);
            i.putExtra("city", city);
            startActivity(i);
        });

        // ===================== TRANSLATE =====================
        translateCard.setOnClickListener(v -> {
            startActivity(new Intent(DashboardActivity.this, TranslateActivity.class));
        });

        // ===================== AUDIO =====================
        audioCard.setOnClickListener(v -> {
            startActivity(new Intent(DashboardActivity.this, AudioActivity.class));
        });

        // ===================== RESTAURANTS (SURAT ONLY SAFE CHECK) =====================
        restaurantCard.setOnClickListener(v -> {
            if (city != null && city.equalsIgnoreCase("Surat")) {
                startActivity(new Intent(DashboardActivity.this, RestaurantActivity.class));
            } else {
                Toast.makeText(DashboardActivity.this,
                        "Restaurants available only for Surat",
                        Toast.LENGTH_SHORT).show();
            }
        });
    }
}