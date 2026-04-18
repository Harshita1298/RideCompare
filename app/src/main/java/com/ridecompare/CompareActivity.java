package com.ridecompare;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.ridecompare.adapters.RideAdapter;
import com.ridecompare.models.RideOption;
import com.ridecompare.utils.AppDeepLink;
import com.ridecompare.utils.PriceCalculator;

import java.util.List;

public class CompareActivity extends AppCompatActivity {

    private RecyclerView rvRides;
    private RideAdapter  adapter;
    private RadioGroup   rgVehicleFilter, rgSort;
    private TextView     tvRoute, tvDistance;
    private Button       btnRefresh, btnViewOffers;

    private PriceCalculator calculator;
    private float distanceKm;
    private int   durationMin;

    private String pickupName, dropName;
    private double pickupLat, pickupLng, dropLat, dropLng;

    private String currentFilter = "ALL";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_compare);

        // ── Retrieve intent data ──────────────────────────────────────────────
        pickupName  = getIntent().getStringExtra("pickup");
        dropName    = getIntent().getStringExtra("drop");
        pickupLat   = getIntent().getDoubleExtra("pickupLat", 28.6139);
        pickupLng   = getIntent().getDoubleExtra("pickupLng", 77.2090);
        dropLat     = getIntent().getDoubleExtra("dropLat",   28.6304);
        dropLng     = getIntent().getDoubleExtra("dropLng",   77.2177);
        distanceKm  = getIntent().getFloatExtra("distanceKm", 5.0f);

        // Estimate travel time (assume ~25 km/h average in city traffic)
        durationMin = Math.max(5, (int) ((distanceKm / 25f) * 60));

        // ── Bind views ────────────────────────────────────────────────────────
        tvRoute       = findViewById(R.id.tvRoute);
        tvDistance    = findViewById(R.id.tvDistance);
        rgVehicleFilter = findViewById(R.id.rgVehicleFilter);
        rgSort        = findViewById(R.id.rgSort);
        rvRides       = findViewById(R.id.rvRides);
        btnRefresh    = findViewById(R.id.btnRefresh);
        btnViewOffers = findViewById(R.id.btnViewOffers);

        // ── Route info ────────────────────────────────────────────────────────
        tvRoute.setText(pickupName + "  →  " + dropName);
        tvDistance.setText(String.format("%.1f km  •  ~%d min", distanceKm, durationMin));

        // ── RecyclerView ──────────────────────────────────────────────────────
        calculator = new PriceCalculator();
        rvRides.setLayoutManager(new LinearLayoutManager(this));

        List<RideOption> initial = calculator.getRideOptions(distanceKm, durationMin, "ALL");
        adapter = new RideAdapter(this, initial, this::onBookClicked);
        rvRides.setAdapter(adapter);

        // ── Vehicle filter chips ──────────────────────────────────────────────
        rgVehicleFilter.setOnCheckedChangeListener((group, checkedId) -> {
            if      (checkedId == R.id.rbAll)   currentFilter = "ALL";
            else if (checkedId == R.id.rbBike)  currentFilter = PriceCalculator.BIKE;
            else if (checkedId == R.id.rbAuto)  currentFilter = PriceCalculator.AUTO;
            else if (checkedId == R.id.rbMini)  currentFilter = PriceCalculator.MINI;
            else if (checkedId == R.id.rbSedan) currentFilter = PriceCalculator.SEDAN;
            else if (checkedId == R.id.rbSUV)   currentFilter = PriceCalculator.SUV;
            loadRides();
        });

        // ── Sort ──────────────────────────────────────────────────────────────
        rgSort.setOnCheckedChangeListener((group, checkedId) -> loadRides());

        // ── Refresh ───────────────────────────────────────────────────────────
        btnRefresh.setOnClickListener(v -> {
            Toast.makeText(this, "Refreshing prices…", Toast.LENGTH_SHORT).show();
            loadRides();
        });

        // ── Offers shortcut ───────────────────────────────────────────────────
        btnViewOffers.setOnClickListener(v ->
                startActivity(new Intent(this, OffersActivity.class)));
    }

    private void loadRides() {
        List<RideOption> options = calculator.getRideOptions(distanceKm, durationMin, currentFilter);

        // Secondary sort: by ETA if "Fastest" is selected
        int sortId = rgSort.getCheckedRadioButtonId();
        if (sortId == R.id.rbSortFastest) {
            options.sort((a, b) -> a.getEta() - b.getEta());
        }
        // Default sort (cheapest first) is already done inside PriceCalculator

        adapter.updateList(options);
        rvRides.smoothScrollToPosition(0);
    }

    private void onBookClicked(RideOption option) {
        Toast.makeText(this, "Opening " + option.getAppName() + "…", Toast.LENGTH_SHORT).show();
        AppDeepLink.openApp(
                this,
                option.getAppName(),
                String.valueOf(pickupLat), String.valueOf(pickupLng),
                String.valueOf(dropLat),   String.valueOf(dropLng)
        );
    }
}
