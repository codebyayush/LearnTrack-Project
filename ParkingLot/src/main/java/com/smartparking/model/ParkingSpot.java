package com.smartparking.model;

import java.util.Objects;

public class ParkingSpot {
    private final String id;
    private final ParkingSpotSize size;
    private volatile boolean occupied;

    public ParkingSpot(String id, ParkingSpotSize size) {
        this.id = Objects.requireNonNull(id, "id");
        this.size = Objects.requireNonNull(size, "size");
        this.occupied = false;
    }

    public String getId() {
        return id;
    }

    public ParkingSpotSize getSize() {
        return size;
    }

    public boolean isOccupied() {
        return occupied;
    }

    public void assign() {
        this.occupied = true;
    }

    public void release() {
        this.occupied = false;
    }
}
