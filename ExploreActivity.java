package com.example.tourwise;

import android.content.Intent;
import android.os.Bundle;
import android.widget.LinearLayout;

import androidx.appcompat.app.AppCompatActivity;

public class ExploreActivity extends AppCompatActivity {

    LinearLayout goaCard, manaliCard;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_explore);

        goaCard = findViewById(R.id.goaCard);
        manaliCard = findViewById(R.id.manaliCard);

        goaCard.setOnClickListener(v ->
                openDetails("Goa Beach",
                        "Beautiful beaches, nightlife, water sports",
                        "9 AM - 6 PM",
                        "Goa, India"));

        manaliCard.setOnClickListener(v ->
                openDetails("Manali Hills",
                        "Snow mountains, adventure sports, scenic views",
                        "Open 24 Hours",
                        "Manali, Himachal Pradesh"));
    }

    private void openDetails(String name, String desc, String time, String location) {
        Intent i = new Intent(this, PlaceDetailsActivity.class);
        i.putExtra("name", name);
        i.putExtra("desc", desc);
        i.putExtra("time", time);
        i.putExtra("location", location);
        startActivity(i);
    }
}