package com.smartparking.model;

import java.time.Duration;
import java.time.Instant;
import java.util.Objects;

public class ParkingTransaction {
    private final String licensePlate;
    private final VehicleType vehicleType;
    private final String spotId;
    private final Instant entryTime;
    private Instant exitTime;
    private Duration duration;
    private double fee;

    public ParkingTransaction(String licensePlate, VehicleType vehicleType, String spotId, Instant entryTime) {
        this.licensePlate = Objects.requireNonNull(licensePlate, "licensePlate");
        this.vehicleType = Objects.requireNonNull(vehicleType, "vehicleType");
        this.spotId = Objects.requireNonNull(spotId, "spotId");
        this.entryTime = Objects.requireNonNull(entryTime, "entryTime");
    }

    public String getLicensePlate() {
        return licensePlate;
    }

    public VehicleType getVehicleType() {
        return vehicleType;
    }

    public String getSpotId() {
        return spotId;
    }

    public Instant getEntryTime() {
        return entryTime;
    }

    public Instant getExitTime() {
        return exitTime;
    }

    public Duration getDuration() {
        return duration;
    }

    public double getFee() {
        return fee;
    }

    public void complete(Instant exitTime, double fee) {
        this.exitTime = Objects.requireNonNull(exitTime, "exitTime");
        this.duration = Duration.between(entryTime, this.exitTime);
        this.fee = fee;
    }
}
