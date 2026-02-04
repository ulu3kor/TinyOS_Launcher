package com.example.evlauncher;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private static final String TAG = "EVLauncher";

    private TextView txtSpeed, txtBattery, txtRange;
    private View speedContainer;

    private VehicleDataProvider vehicleDataProvider;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        speedContainer = findViewById(R.id.speedContainer);
        txtSpeed = findViewById(R.id.txtSpeed);
        txtBattery = findViewById(R.id.txtBattery);
        txtRange = findViewById(R.id.txtRange);

        // Optional manual shortcut (HOME UI)
        speedContainer.setOnClickListener(v ->
                startActivity(new Intent(this, AppGridActivity.class))
        );

        try {
            IVehicleSignalProvider provider = new CanVehicleSignalProvider();
            vehicleDataProvider =
                    new VehicleDataProvider(provider, data ->
                            runOnUiThread(() -> {
                                txtSpeed.setText(String.valueOf((int) data.speedKmph));
                                txtBattery.setText(data.batteryPercent + "%");
                                txtRange.setText(data.rangeKm + " km");
                            })
                    );
        } catch (Exception e) {
            Log.e(TAG, "Vehicle provider init failed", e);
        }
    }

    @Override
    protected void onStart() {
        super.onStart();
        if (vehicleDataProvider != null) vehicleDataProvider.start();
    }

    @Override
    protected void onStop() {
        super.onStop();
        if (vehicleDataProvider != null) vehicleDataProvider.stop();
    }
}
