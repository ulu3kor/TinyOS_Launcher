package com.example.evlauncher;

import android.os.Handler;
import android.os.Looper;

public class VehicleDataProvider {

    public static class Data {
        public float speedKmph;
        public int batteryPercent;
        public int rangeKm;
    }

    public interface Listener {
        void onUpdate(Data data);
    }

    private final IVehicleSignalProvider provider;
    private final Listener listener;
    private final Handler handler = new Handler(Looper.getMainLooper());
    private boolean running = false;

    public VehicleDataProvider(
            IVehicleSignalProvider provider,
            Listener listener
    ) {
        this.provider = provider;
        this.listener = listener;
    }

    public void start() {
        running = true;
        handler.post(updateRunnable);
    }

    public void stop() {
        running = false;
        handler.removeCallbacks(updateRunnable);
    }

    private final Runnable updateRunnable = new Runnable() {
        @Override
        public void run() {
            if (!running) return;

            Data data = new Data();
            data.speedKmph = provider.getSpeedKmph();
            data.batteryPercent = provider.getBatteryPercent();
            data.rangeKm = provider.getRangeKm();

            listener.onUpdate(data);
            handler.postDelayed(this, 1000);
        }
    };
}