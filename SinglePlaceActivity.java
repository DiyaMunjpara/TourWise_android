package com.example.tourwise;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class SinglePlaceActivity extends AppCompatActivity {

    ImageView img;
    TextView name, history, timing;
    Button mapBtn;

    String placeName; // SAFE GLOBAL

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_single_place);

        img = findViewById(R.id.img);
        name = findViewById(R.id.name);
        history = findViewById(R.id.history);
        timing = findViewById(R.id.timing);
        mapBtn = findViewById(R.id.mapBtn);

        // GET DATA SAFELY
        Intent i = getIntent();

        placeName = i.getStringExtra("name");
        String h = i.getStringExtra("history");
        String t = i.getStringExtra("timing");
        int image = i.getIntExtra("image", R.drawable.beach);

        // SET UI (NO CRASH GUARANTEE)
        name.setText(placeName != null ? placeName : "No Name");
        history.setText(h != null ? h : "No Info Available");
        timing.setText("Timing: " + (t != null ? t : "Not Available"));
        img.setImageResource(image);

        // MAP BUTTON (FIXED SAFETY)
        mapBtn.setOnClickListener(v -> {

            if (placeName == null || placeName.trim().isEmpty()) {
                Toast.makeText(this, "Location not available", Toast.LENGTH_SHORT).show();
                return;
            }

            try {
                String query = Uri.encode(placeName);
                Uri uri = Uri.parse("geo:0,0?q=" + query);

                Intent mapIntent = new Intent(Intent.ACTION_VIEW, uri);
                mapIntent.setPackage("com.google.android.apps.maps");

                // fallback if Google Maps not installed
                if (mapIntent.resolveActivity(getPackageManager()) != null) {
                    startActivity(mapIntent);
                } else {
                    startActivity(new Intent(Intent.ACTION_VIEW,
                            Uri.parse("https://www.google.com/maps/search/?api=1&query=" + query)));
                }

            } catch (Exception e) {
                Toast.makeText(this, "Map error", Toast.LENGTH_SHORT).show();
            }
        });
    }
}