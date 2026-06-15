package com.example.tourwise;

import android.content.Intent;
import android.os.Bundle;
import android.widget.LinearLayout;

import androidx.appcompat.app.AppCompatActivity;

public class ShoppingActivity extends AppCompatActivity {

    LinearLayout street1, street2, street3;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_shopping);

        // INIT UI
        street1 = findViewById(R.id.street1);
        street2 = findViewById(R.id.street2);
        street3 = findViewById(R.id.street3);

        // ================= STREET 1 =================
        street1.setOnClickListener(v -> {
            Intent i = new Intent(this, SingleShoppingActivity.class);
            i.putExtra("name", "Ring Road Market");
            i.putExtra("details", "Famous textile shopping street in Surat");
            i.putExtra("items", "Sarees, Dress Material, Fabrics, Accessories");
            i.putExtra("timing", "10 AM - 10 PM");
            i.putExtra("image", R.drawable.shopping);
            startActivity(i);
        });

        // ================= STREET 2 =================
        street2.setOnClickListener(v -> {
            Intent i = new Intent(this, SingleShoppingActivity.class);
            i.putExtra("name", "Lal Gate Market");
            i.putExtra("details", "Popular local street market for daily shopping");
            i.putExtra("items", "Clothes, Footwear, Electronics, Street Food");
            i.putExtra("timing", "11 AM - 9:30 PM");
            i.putExtra("image", R.drawable.shopping2);
            startActivity(i);
        });

        // ================= STREET 3 =================
        street3.setOnClickListener(v -> {
            Intent i = new Intent(this, SingleShoppingActivity.class);
            i.putExtra("name", "VR Mall Surat");
            i.putExtra("details", "Modern shopping mall with branded stores");
            i.putExtra("items", "Branded Clothes, Food Court, Cinema, Electronics");
            i.putExtra("timing", "10 AM - 11 PM");
            i.putExtra("image", R.drawable.shopping3);
            startActivity(i);
        });
    }
}