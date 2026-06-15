package com.example.tourwise;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.fragment.app.Fragment;

public class HomeFragment extends Fragment {

    TextView cityTitle;

    RelativeLayout exploreCard, hotelCard, shoppingCard, mapCard,
            itineraryCard, translateCard, audioCard, restaurantCard;

    String city = "Surat";

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_home, container, false);

        cityTitle = view.findViewById(R.id.cityTitle);

        exploreCard = view.findViewById(R.id.exploreCard);
        hotelCard = view.findViewById(R.id.hotelCard);
        shoppingCard = view.findViewById(R.id.shoppingCard);
        mapCard = view.findViewById(R.id.mapCard);
        itineraryCard = view.findViewById(R.id.itineraryCard);
        translateCard = view.findViewById(R.id.translateCard);
        audioCard = view.findViewById(R.id.audioCard);
        restaurantCard = view.findViewById(R.id.restaurantCard);

        cityTitle.setText(city + " Travel Dashboard");

        // CLICK EVENTS

        exploreCard.setOnClickListener(v ->
                startActivity(new Intent(getActivity(), PlaceDetailsActivity.class)));

        hotelCard.setOnClickListener(v ->
                startActivity(new Intent(getActivity(), HotelActivity.class)));

        shoppingCard.setOnClickListener(v ->
                startActivity(new Intent(getActivity(), ShoppingActivity.class)));

        mapCard.setOnClickListener(v ->
                startActivity(new Intent(getActivity(), MapActivity.class)));

        itineraryCard.setOnClickListener(v ->
                startActivity(new Intent(getActivity(), ItineraryActivity.class)));

        translateCard.setOnClickListener(v ->
                startActivity(new Intent(getActivity(), TranslateActivity.class)));

        audioCard.setOnClickListener(v ->
                startActivity(new Intent(getActivity(), AudioActivity.class)));

        restaurantCard.setOnClickListener(v -> {
            if (city.equalsIgnoreCase("Surat")) {
                startActivity(new Intent(getActivity(), RestaurantActivity.class));
            } else {
                Toast.makeText(getActivity(),
                        "Restaurants available only for Surat",
                        Toast.LENGTH_SHORT).show();
            }
        });

        return view;
    }
}