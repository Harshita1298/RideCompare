package com.ridecompare;

import android.os.Bundle;
import android.view.View;
import android.widget.RadioGroup;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.ridecompare.adapters.OfferAdapter;
import com.ridecompare.models.Offer;
import com.ridecompare.utils.OffersData;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class OffersActivity extends AppCompatActivity {

    private RecyclerView rvOffers;
    private OfferAdapter adapter;
    private RadioGroup   rgOfferFilter;

    private List<Offer> allOffers;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_offers);

        rvOffers      = findViewById(R.id.rvOffers);
        rgOfferFilter = findViewById(R.id.rgOfferFilter);

        allOffers = OffersData.getAllOffers();

        rvOffers.setLayoutManager(new LinearLayoutManager(this));
        adapter = new OfferAdapter(this, allOffers);
        rvOffers.setAdapter(adapter);

        rgOfferFilter.setOnCheckedChangeListener((group, checkedId) -> {
            List<Offer> filtered;
            if (checkedId == R.id.rbExclusive) {
                filtered = allOffers.stream()
                        .filter(Offer::isExclusive)
                        .collect(Collectors.toList());
            } else if (checkedId == R.id.rbUber) {
                filtered = filterByApp("Uber");
            } else if (checkedId == R.id.rbOla) {
                filtered = filterByApp("Ola");
            } else if (checkedId == R.id.rbRapido) {
                filtered = filterByApp("Rapido");
            } else if (checkedId == R.id.rbInDrive) {
                filtered = filterByApp("inDrive");
            } else {
                filtered = allOffers;
            }
            adapter = new OfferAdapter(this, filtered);
            rvOffers.setAdapter(adapter);
        });
    }

    private List<Offer> filterByApp(String app) {
        List<Offer> result = new ArrayList<>();
        for (Offer o : allOffers) {
            if (o.getAppName().equals(app)) result.add(o);
        }
        return result;
    }
}
