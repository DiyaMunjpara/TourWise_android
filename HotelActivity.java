package com.example.tourwise;

import android.content.Intent;
import android.os.Bundle;
import android.widget.LinearLayout;

import androidx.appcompat.app.AppCompatActivity;

public class HotelActivity extends AppCompatActivity {

    LinearLayout h1, h2, h3;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_hotel);

        h1 = findViewById(R.id.hotel1);
        h2 = findViewById(R.id.hotel2);
        h3 = findViewById(R.id.hotel3);

        h1.setOnClickListener(v ->
                open("Hotel Orchid",
                        "Luxury 4-star hotel in Surat",
                        "Check-in: 12 PM | Check-out: 11 AM",
                        "Deluxe Room, Suite, AC Rooms",
                        "Hotel Orchid Surat",
                        R.drawable.hotel1));

        h2.setOnClickListener(v ->
                open("Budget Stay Inn",
                        "Affordable stay for travelers",
                        "Check-in: 11 AM | Check-out: 10 AM",
                        "Standard Rooms, Non-AC Rooms",
                        "Budget Stay Surat",
                        R.drawable.hotel2));

        h3.setOnClickListener(v ->
                open("The Grand Bhagwati Hotel",
                        "Premium luxury hotel experience",
                        "Check-in: 2 PM | Check-out: 12 PM",
                        "Suite, Deluxe, Banquet Hall",
                        "TGB Surat",
                        R.drawable.hotel3));
    }

    void open(String name, String desc, String timing, String rooms, String map, int image) {
        Intent i = new Intent(this, SingleHotelActivity.class);
        i.putExtra("name", name);
        i.putExtra("desc", desc);
        i.putExtra("timing", timing);
        i.putExtra("rooms", rooms);
        i.putExtra("map", map);
        i.putExtra("image", image);
        startActivity(i);
    }
}