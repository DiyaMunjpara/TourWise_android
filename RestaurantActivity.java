package com.example.tourwise;

import android.content.Intent;
import android.os.Bundle;
import android.widget.LinearLayout;

import androidx.appcompat.app.AppCompatActivity;

public class RestaurantActivity extends AppCompatActivity {

    LinearLayout food1, food2, food3;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_restaurant);

        food1 = findViewById(R.id.food1);
        food2 = findViewById(R.id.food2);
        food3 = findViewById(R.id.food3);

        food1.setOnClickListener(v ->
                open("Ras Vatika",
                        "Famous veg restaurant in Surat",
                        "10 AM - 10 PM",
                        "Thali, Gujarati, North Indian",
                        "Ras Vatika Surat",
                        R.drawable.restaurant1));

        food2.setOnClickListener(v ->
                open("Gopal Locho",
                        "Street food specialty of Surat",
                        "8 AM - 9 PM",
                        "Locho, Snacks, Fast Food",
                        "Gopal Locho Surat",
                        R.drawable.restaurant2));

        food3.setOnClickListener(v ->
                open("The Grand Bhagwati",
                        "Luxury dining experience",
                        "12 PM - 11 PM",
                        "Buffet, Continental, Indian",
                        "The Grand Bhagwati Surat",
                        R.drawable.restaurant3));
    }

    void open(String name, String desc, String timing, String menu, String map, int image) {
        Intent i = new Intent(this, SingleRestaurantActivity.class);
        i.putExtra("name", name);
        i.putExtra("desc", desc);
        i.putExtra("timing", timing);
        i.putExtra("menu", menu);
        i.putExtra("map", map);
        i.putExtra("image", image);
        startActivity(i);
    }
}