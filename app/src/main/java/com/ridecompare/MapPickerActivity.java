package com.ridecompare;

import android.content.Context;
import android.content.Intent;
import android.location.Address;
import android.location.Geocoder;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import org.osmdroid.api.IMapController;
import org.osmdroid.config.Configuration;
import org.osmdroid.events.DelayedMapListener;
import org.osmdroid.events.MapListener;
import android.view.MotionEvent;
import org.osmdroid.events.ScrollEvent;
import org.osmdroid.events.ZoomEvent;
import org.osmdroid.tileprovider.tilesource.TileSourceFactory;
import org.osmdroid.util.GeoPoint;
import org.osmdroid.views.MapView;

import java.io.IOException;
import java.util.List;
import java.util.Locale;

public class MapPickerActivity extends AppCompatActivity {

    private MapView map = null;
    private TextView tvAddress;
    private Button btnConfirm;
    private GeoPoint selectedPoint;
    private String selectedAddress = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // OSMDroid configuration
        Context ctx = getApplicationContext();
        Configuration.getInstance().load(ctx, PreferenceManager.getDefaultSharedPreferences(ctx));

        setContentView(R.layout.activity_map_picker);

        map = findViewById(R.id.mapview);
        map.setTileSource(TileSourceFactory.MAPNIK);
        map.setMultiTouchControls(true);

        tvAddress = findViewById(R.id.tvSelectedAddress);
        btnConfirm = findViewById(R.id.btnConfirmLocation);

        IMapController mapController = map.getController();
        mapController.setZoom(15.0);
        GeoPoint startPoint = new GeoPoint(28.6139, 77.2090); // Delhi
        mapController.setCenter(startPoint);

        map.addMapListener(new DelayedMapListener(new MapListener() {
            @Override
            public boolean onScroll(ScrollEvent event) {
                updateSelectedLocation();
                return true;
            }

            @Override
            public boolean onZoom(ZoomEvent event) {
                updateSelectedLocation();
                return true;
            }
        }, 500));

        btnConfirm.setOnClickListener(v -> {
            if (selectedPoint != null) {
                Intent resultIntent = new Intent();
                resultIntent.putExtra("lat", selectedPoint.getLatitude());
                resultIntent.putExtra("lng", selectedPoint.getLongitude());
                resultIntent.putExtra("address", selectedAddress);
                setResult(RESULT_OK, resultIntent);
                finish();
            }
        });
    }

    private void updateSelectedLocation() {
        selectedPoint = (GeoPoint) map.getMapCenter();
        updateAddress(selectedPoint.getLatitude(), selectedPoint.getLongitude());
    }

    private void updateAddress(double lat, double lng) {
        new Thread(() -> {
            try {
                Geocoder geocoder = new Geocoder(this, Locale.getDefault());
                List<Address> addresses = geocoder.getFromLocation(lat, lng, 1);
                if (addresses != null && !addresses.isEmpty()) {
                    Address address = addresses.get(0);
                    selectedAddress = address.getAddressLine(0);
                    runOnUiThread(() -> tvAddress.setText(selectedAddress));
                } else {
                    selectedAddress = "Unknown Location";
                    runOnUiThread(() -> tvAddress.setText(selectedAddress));
                }
            } catch (IOException e) {
                selectedAddress = "Error fetching address";
                runOnUiThread(() -> tvAddress.setText(selectedAddress));
            }
        }).start();
    }

    @Override
    public void onResume() {
        super.onResume();
        map.onResume();
    }

    @Override
    public void onPause() {
        super.onPause();
        map.onPause();
    }
}
