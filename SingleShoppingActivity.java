package com.example.tourwise;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class SingleShoppingActivity extends AppCompatActivity {

    ImageView imgShopping;
    TextView shopName, shopDetails, shopItems, shopTiming;
    Button shopMapBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_single_shopping);

        // INIT UI
        imgShopping = findViewById(R.id.imgShopping);
        shopName = findViewById(R.id.shopName);
        shopDetails = findViewById(R.id.shopDetails);
        shopItems = findViewById(R.id.shopItems);
        shopTiming = findViewById(R.id.shopTiming);
        shopMapBtn = findViewById(R.id.shopMapBtn);

        // GET DATA
        String name = getIntent().getStringExtra("name");
        String details = getIntent().getStringExtra("details");
        String items = getIntent().getStringExtra("items");
        String timing = getIntent().getStringExtra("timing");
        int image = getIntent().getIntExtra("image", R.drawable.shopping);

        // SET DATA SAFELY
        shopName.setText(name != null ? name : "Shopping Street");
        shopDetails.setText(details != null ? details : "Popular local market in Surat");

        shopItems.setText("What to Buy:\n" +
                (items != null ? items : "- Clothes\n- Accessories\n- Footwear\n- Local items"));

        shopTiming.setText("Timing:\n" +
                (timing != null ? timing : "10:00 AM - 10:00 PM"));

        imgShopping.setImageResource(image);

        // MAP BUTTON
        shopMapBtn.setOnClickListener(v -> {
            String safeName = (name != null && !name.trim().isEmpty()) ? name : "shopping market";

            Uri uri = Uri.parse("geo:0,0?q=" + Uri.encode(safeName));

            Intent mapIntent = new Intent(Intent.ACTION_VIEW, uri);
            mapIntent.setPackage("com.google.android.apps.maps");

            startActivity(mapIntent);
        });
    }
}