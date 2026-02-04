package com.example.evlauncher;

public class CanVehicleSignalProvider implements IVehicleSignalProvider {

    private float speed = 0f;

    @Override
    public synchronized float getSpeedKmph() {
        speed += 1f;
        if (speed > 120f) speed = 0f;
        return speed;
    }

    @Override
    public int getBatteryPercent() {
        return 75;
    }

    @Override
    public int getRangeKm() {
        return 120;
    }
}
