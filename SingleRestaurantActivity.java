package com.example.tourwise;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class SingleRestaurantActivity extends AppCompatActivity {

    ImageView img;
    TextView name, desc, timing, menu;
    Button mapBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_single_restaurant);

        img = findViewById(R.id.img);
        name = findViewById(R.id.name);
        desc = findViewById(R.id.desc);
        timing = findViewById(R.id.timing);
        menu = findViewById(R.id.menu);
        mapBtn = findViewById(R.id.mapBtn);

        String n = getIntent().getStringExtra("name");
        String d = getIntent().getStringExtra("desc");
        String t = getIntent().getStringExtra("timing");
        String m = getIntent().getStringExtra("menu");
        String map = getIntent().getStringExtra("map");
        int image = getIntent().getIntExtra("image", R.drawable.restaurant1);

        name.setText(n);
        desc.setText(d);
        timing.setText(t);
        menu.setText(m);
        img.setImageResource(image);

        mapBtn.setOnClickListener(v -> {
            Uri uri = Uri.parse("geo:0,0?q=" + Uri.encode(map));
            Intent i = new Intent(Intent.ACTION_VIEW, uri);
            i.setPackage("com.google.android.apps.maps");
            startActivity(i);
        });
    }
}