package com.example.tourwise;

import android.content.Intent;
import android.os.Bundle;
import android.widget.LinearLayout;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class PlaceDetailsActivity extends AppCompatActivity {

    LinearLayout beach, temple, lake;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_place_details);

        beach = findViewById(R.id.beach);
        temple = findViewById(R.id.temple);
        lake = findViewById(R.id.lake);

        // SAFETY CHECK (prevents crash if XML mismatch)
        if (beach == null || temple == null || lake == null) {
            Toast.makeText(this, "UI Error: Check XML IDs", Toast.LENGTH_LONG).show();
            return;
        }

        beach.setOnClickListener(v -> openPlace(
                "Dumas Beach",
                "Famous black sand beach in Surat with beautiful sunset view and street food stalls.",
                "6:00 AM - 9:00 PM",
                R.drawable.beach
        ));

        temple.setOnClickListener(v -> openPlace(
                "ISKCON Temple",
                "Peaceful Krishna temple in Surat known for spiritual atmosphere and evening aarti.",
                "4:30 AM - 9:00 PM",
                R.drawable.temple
        ));

        lake.setOnClickListener(v -> openPlace(
                "Gopi Talav",
                "Historical lake with garden, boating and recreation area for families.",
                "10:00 AM - 10:00 PM",
                R.drawable.lake
        ));
    }

    private void openPlace(String name, String history, String timing, int image) {
        try {
            Intent i = new Intent(PlaceDetailsActivity.this, SinglePlaceActivity.class);

            i.putExtra("name", name);
            i.putExtra("history", history);
            i.putExtra("timing", timing);
            i.putExtra("image", image);

            startActivity(i);

        } catch (Exception e) {
            Toast.makeText(this, "Error opening place details", Toast.LENGTH_SHORT).show();
        }
    }
}