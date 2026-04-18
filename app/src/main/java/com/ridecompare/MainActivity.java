package com.ridecompare;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.location.Address;
import android.location.Geocoder;
import android.location.Location;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ProgressBar;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;

import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationServices;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    private static final int REQUEST_LOCATION = 100;
    private static final int REQUEST_PICK_LOCATION = 101;
    private static final int REQUEST_PICK_DROP = 102;

    private AutoCompleteTextView etPickup, etDrop;
    private Button   btnCompare, btnOffers;
    private ImageButton btnMyLocation, btnMapPickup, btnMapDrop;
    private ProgressBar progressBar;

    private FusedLocationProviderClient fusedLocationClient;

    // Coordinates stored after lookup
    private double pickupLat = 0, pickupLng = 0;
    private double dropLat   = 0, dropLng   = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Bind views
        etPickup      = findViewById(R.id.etPickup);
        etDrop        = findViewById(R.id.etDrop);
        btnCompare    = findViewById(R.id.btnCompare);
        btnOffers     = findViewById(R.id.btnOffers);
        btnMyLocation = findViewById(R.id.btnMyLocation);
        btnMapPickup  = findViewById(R.id.btnMapPickup);
        btnMapDrop    = findViewById(R.id.btnMapDrop);
        progressBar   = findViewById(R.id.progressBar);
        ImageButton btnProfile = findViewById(R.id.btnProfile);

        fusedLocationClient = LocationServices.getFusedLocationProviderClient(this);

        setupAutocomplete(etPickup);
        setupAutocomplete(etDrop);

        // ── Listeners ─────────────────────────────────────────────────────────

        // Profile button
        btnProfile.setOnClickListener(v -> {
            if (com.ridecompare.utils.PrefsManager.isLoggedIn(this)) {
                startActivity(new Intent(this, ProfileActivity.class));
            } else {
                startActivity(new Intent(this, LoginActivity.class));
            }
        });

        // Use current location as pickup
        btnMyLocation.setOnClickListener(v -> requestCurrentLocation());

        // Map picker for pickup
        btnMapPickup.setOnClickListener(v -> {
            Intent intent = new Intent(this, MapPickerActivity.class);
            startActivityForResult(intent, REQUEST_PICK_LOCATION);
        });

        // Map picker for drop
        btnMapDrop.setOnClickListener(v -> {
            Intent intent = new Intent(this, MapPickerActivity.class);
            startActivityForResult(intent, REQUEST_PICK_DROP);
        });

        // Compare button
        btnCompare.setOnClickListener(v -> {
            String pickup = etPickup.getText().toString().trim();
            String drop   = etDrop.getText().toString().trim();

            if (pickup.isEmpty()) {
                etPickup.setError("Please enter pickup location");
                return;
            }
            if (drop.isEmpty()) {
                etDrop.setError("Please enter drop location");
                return;
            }

            // Geocode addresses and open CompareActivity
            progressBar.setVisibility(View.VISIBLE);
            btnCompare.setEnabled(false);
            geocodeAndCompare(pickup, drop);
        });

        // Offers button
        btnOffers.setOnClickListener(v -> {
            if (com.ridecompare.utils.PrefsManager.isLoggedIn(this)) {
                startActivity(new Intent(this, OffersActivity.class));
            } else {
                Toast.makeText(this, "Please Login to view exclusive offers!", Toast.LENGTH_LONG).show();
                startActivity(new Intent(this, LoginActivity.class));
            }
        });
    }

    private void setupAutocomplete(AutoCompleteTextView textView) {
        // Simple mock autocomplete for demonstration. 
        // In a real app, this would use Google Places SDK.
        String[] commonPlaces = {"Gorakhpur Railway Station", "Maharaja Hotel", "City Mall", "Airport", "Park Road"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_dropdown_item_1line, commonPlaces);
        textView.setAdapter(adapter);
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode == RESULT_OK && data != null) {
            double lat = data.getDoubleExtra("lat", 0);
            double lng = data.getDoubleExtra("lng", 0);
            String addr = data.getStringExtra("address");

            if (requestCode == REQUEST_PICK_LOCATION) {
                pickupLat = lat;
                pickupLng = lng;
                etPickup.setText(addr);
            } else if (requestCode == REQUEST_PICK_DROP) {
                dropLat = lat;
                dropLng = lng;
                etDrop.setText(addr);
            }
        }
    }

    // ── Location helpers ──────────────────────────────────────────────────────

    private void requestCurrentLocation() {
        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION)
                != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(this,
                    new String[]{Manifest.permission.ACCESS_FINE_LOCATION}, REQUEST_LOCATION);
            return;
        }
        fetchCurrentLocation();
    }

    private void fetchCurrentLocation() {
        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION)
                != PackageManager.PERMISSION_GRANTED) return;

        fusedLocationClient.getLastLocation().addOnSuccessListener(this, location -> {
            if (location != null) {
                pickupLat = location.getLatitude();
                pickupLng = location.getLongitude();
                etPickup.setText(reverseGeocode(pickupLat, pickupLng));
            } else {
                Toast.makeText(this, "Could not fetch location. Try again.", Toast.LENGTH_SHORT).show();
            }
        });
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions,
                                           @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == REQUEST_LOCATION &&
                grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
            fetchCurrentLocation();
        }
    }

    // ── Geocoding ─────────────────────────────────────────────────────────────

    private void geocodeAndCompare(String pickup, String drop) {
        new Thread(() -> {
            try {
                Geocoder geocoder = new Geocoder(this, new Locale("en", "IN"));

                List<Address> pickupAddresses = geocoder.getFromLocationName(pickup + ", India", 1);
                List<Address> dropAddresses   = geocoder.getFromLocationName(drop   + ", India", 1);

                if (pickupAddresses != null && !pickupAddresses.isEmpty()) {
                    pickupLat = pickupAddresses.get(0).getLatitude();
                    pickupLng = pickupAddresses.get(0).getLongitude();
                }
                if (dropAddresses != null && !dropAddresses.isEmpty()) {
                    dropLat = dropAddresses.get(0).getLatitude();
                    dropLng = dropAddresses.get(0).getLongitude();
                }

                runOnUiThread(() -> {
                    progressBar.setVisibility(View.GONE);
                    btnCompare.setEnabled(true);
                    openCompareActivity(pickup, drop);
                });

            } catch (IOException e) {
                runOnUiThread(() -> {
                    progressBar.setVisibility(View.GONE);
                    btnCompare.setEnabled(true);
                    openCompareActivity(pickup, drop);
                });
            }
        }).start();
    }

    private void openCompareActivity(String pickup, String drop) {
        float distance = 5.0f;
        if (pickupLat != 0 && dropLat != 0) {
            float[] results = new float[1];
            Location.distanceBetween(pickupLat, pickupLng, dropLat, dropLng, results);
            distance = results[0] / 1000f;
        }

        Intent intent = new Intent(this, CompareActivity.class);
        intent.putExtra("pickup",      pickup);
        intent.putExtra("drop",        drop);
        intent.putExtra("pickupLat",   pickupLat);
        intent.putExtra("pickupLng",   pickupLng);
        intent.putExtra("dropLat",     dropLat);
        intent.putExtra("dropLng",     dropLng);
        intent.putExtra("distanceKm",  distance);
        startActivity(intent);
    }

    private String reverseGeocode(double lat, double lng) {
        try {
            Geocoder geocoder = new Geocoder(this, Locale.getDefault());
            List<Address> addresses = geocoder.getFromLocation(lat, lng, 1);
            if (addresses != null && !addresses.isEmpty()) {
                Address address = addresses.get(0);
                String line = address.getAddressLine(0);
                return line != null ? line : "Current Location";
            }
        } catch (IOException ignored) {}
        return "Current Location";
    }
}
