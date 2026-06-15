package com.example.tourwise;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;

import androidx.appcompat.app.AppCompatActivity;

import java.util.HashMap;

public class LocationActivity extends AppCompatActivity {

    // ✅ MUST BE CLASS LEVEL
    String selectedCountry = "";
    String selectedState = "";
    String selectedCity = "";

    Spinner countrySpinner, stateSpinner, citySpinner;
    Button continueBtn;

    HashMap<String, String[]> statesMap = new HashMap<>();
    HashMap<String, String[]> citiesMap = new HashMap<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_location);

        countrySpinner = findViewById(R.id.countrySpinner);
        stateSpinner = findViewById(R.id.stateSpinner);
        citySpinner = findViewById(R.id.citySpinner);
        continueBtn = findViewById(R.id.continueBtn);

        // ---------------- COUNTRIES ----------------
        String[] countries = {"India", "USA", "UK", "Japan", "Australia"};

        // ---------------- STATES ----------------
        statesMap.put("India", new String[]{"Gujarat", "Maharashtra", "Rajasthan", "Punjab", "Kerala"});
        statesMap.put("USA", new String[]{"California", "Texas", "Florida", "New York", "Nevada"});
        statesMap.put("UK", new String[]{"England", "Scotland", "Wales", "Northern Ireland", "Cornwall"});
        statesMap.put("Japan", new String[]{"Tokyo", "Osaka", "Kyoto", "Hokkaido", "Fukuoka"});
        statesMap.put("Australia", new String[]{"NSW", "Victoria", "Queensland", "WA", "Tasmania"});

        // ---------------- CITIES ----------------
        citiesMap.put("Gujarat", new String[]{"Ahmedabad", "Surat", "Vadodara", "Rajkot", "Gandhinagar"});
        citiesMap.put("Maharashtra", new String[]{"Mumbai", "Pune", "Nagpur", "Nashik", "Aurangabad"});
        citiesMap.put("California", new String[]{"Los Angeles", "San Francisco", "San Diego", "San Jose", "Fresno"});
        citiesMap.put("Texas", new String[]{"Houston", "Dallas", "Austin", "San Antonio", "El Paso"});
        citiesMap.put("England", new String[]{"London", "Manchester", "Birmingham", "Liverpool", "Leeds"});
        citiesMap.put("Scotland", new String[]{"Edinburgh", "Glasgow", "Aberdeen", "Dundee", "Inverness"});
        citiesMap.put("Tokyo", new String[]{"Shinjuku", "Shibuya", "Akihabara", "Ueno", "Ginza"});
        citiesMap.put("Osaka", new String[]{"Kita", "Namba", "Tennoji", "Umeda", "Sakai"});
        citiesMap.put("NSW", new String[]{"Sydney", "Newcastle", "Wollongong", "Albury", "Bathurst"});
        citiesMap.put("Victoria", new String[]{"Melbourne", "Geelong", "Ballarat", "Bendigo", "Shepparton"});

        // ---------------- COUNTRY ADAPTER ----------------
        ArrayAdapter<String> countryAdapter =
                new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, countries);
        countrySpinner.setAdapter(countryAdapter);

        // ---------------- COUNTRY SELECT ----------------
        countrySpinner.setOnItemSelectedListener(new android.widget.AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(android.widget.AdapterView<?> parent, View view, int position, long id) {

                selectedCountry = countries[position]; // ✅ FIX ADDED

                String[] states = statesMap.get(selectedCountry);

                ArrayAdapter<String> stateAdapter =
                        new ArrayAdapter<>(LocationActivity.this,
                                android.R.layout.simple_spinner_dropdown_item,
                                states);

                stateSpinner.setAdapter(stateAdapter);
            }

            @Override
            public void onNothingSelected(android.widget.AdapterView<?> parent) {}
        });

        // ---------------- STATE SELECT ----------------
        stateSpinner.setOnItemSelectedListener(new android.widget.AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(android.widget.AdapterView<?> parent, View view, int position, long id) {

                selectedState = stateSpinner.getSelectedItem().toString(); // ✅ FIX ADDED

                String[] cities = citiesMap.get(selectedState);

                if (cities != null) {
                    ArrayAdapter<String> cityAdapter =
                            new ArrayAdapter<>(LocationActivity.this,
                                    android.R.layout.simple_spinner_dropdown_item,
                                    cities);

                    citySpinner.setAdapter(cityAdapter);
                }
            }

            @Override
            public void onNothingSelected(android.widget.AdapterView<?> parent) {}
        });

        // ---------------- CITY SELECT ----------------
        citySpinner.setOnItemSelectedListener(new android.widget.AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(android.widget.AdapterView<?> parent, View view, int position, long id) {

                selectedCity = citySpinner.getSelectedItem().toString(); // ✅ FIX ADDED
            }

            @Override
            public void onNothingSelected(android.widget.AdapterView<?> parent) {}
        });

        // ---------------- CONTINUE ----------------
        continueBtn.setOnClickListener(v -> {
            Intent i = new Intent(LocationActivity.this, DashboardActivity.class);

            i.putExtra("country", selectedCountry);
            i.putExtra("state", selectedState);
            i.putExtra("city", selectedCity);

            startActivity(i);
        });
    }
}