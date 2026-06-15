package com.example.tourwise;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class SingleHotelActivity extends AppCompatActivity {

    ImageView imgHotel;
    TextView hotelName, hotelDetails, hotelServices, hotelRestrictions, hotelTiming;
    Button hotelMapBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_single_hotel);

        // INIT UI
        imgHotel = findViewById(R.id.imgHotel);
        hotelName = findViewById(R.id.hotelName);
        hotelDetails = findViewById(R.id.hotelDetails);
        hotelServices = findViewById(R.id.hotelServices);
        hotelRestrictions = findViewById(R.id.hotelRestrictions);
        hotelTiming = findViewById(R.id.hotelTiming);
        hotelMapBtn = findViewById(R.id.hotelMapBtn);

        // GET DATA
        String name = getIntent().getStringExtra("name");
        String details = getIntent().getStringExtra("details");
        String services = getIntent().getStringExtra("services");
        String restrictions = getIntent().getStringExtra("restrictions");
        String timing = getIntent().getStringExtra("timing");
        int image = getIntent().getIntExtra("image", R.drawable.hotel);

        // SET DATA
        hotelName.setText(name != null ? name : "Hotel Name");
        hotelDetails.setText(details != null ? details : "No Details Available");
        hotelServices.setText("Services Included:\n" +
                (services != null ? services : "- WiFi\n- Room Service"));

        hotelRestrictions.setText("Restrictions:\n" +
                (restrictions != null ? restrictions : "Standard Hotel Rules Apply"));

        hotelTiming.setText("Timings:\n" +
                (timing != null ? timing : "Check-in 12 PM | Check-out 11 AM"));

        imgHotel.setImageResource(image);

        // MAP BUTTON (FIXED NULL ISSUE)
        hotelMapBtn.setOnClickListener(v -> {
            String safeName = (name != null && !name.trim().isEmpty()) ? name : "hotel";

            Uri uri = Uri.parse("geo:0,0?q=" + Uri.encode(safeName));

            Intent mapIntent = new Intent(Intent.ACTION_VIEW, uri);
            mapIntent.setPackage("com.google.android.apps.maps");

            startActivity(mapIntent);
        });
    }
}