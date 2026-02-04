package com.example.evlauncher;

public interface IVehicleSignalProvider {
    float getSpeedKmph();
    int getBatteryPercent();
    int getRangeKm();
}