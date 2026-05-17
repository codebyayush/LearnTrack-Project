package com.airtribe.ridewise.model;

public class Driver {
    private final String id;
    private final String name;
    private int currentLocation;
    private boolean available;
    private int activeRideCount;

    public Driver(String id, String name, int currentLocation) {
        this.id = id;
        this.name = name;
        this.currentLocation = currentLocation;
        this.available = true;
        this.activeRideCount = 0;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getCurrentLocation() {
        return currentLocation;
    }

    public void setCurrentLocation(int currentLocation) {
        this.currentLocation = currentLocation;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public int getActiveRideCount() {
        return activeRideCount;
    }

    public void incrementActiveRideCount() {
        activeRideCount++;
    }

    public void decrementActiveRideCount() {
        if (activeRideCount > 0) {
            activeRideCount--;
        }
    }
}
