package com.airtribe.ridewise.model;

public class Ride {
    private final String id;
    private final Rider rider;
    private Driver driver;
    private final int destinationLocation;
    private RideStatus status;
    private FareReceipt fareReceipt;

    public Ride(String id, Rider rider, int destinationLocation) {
        this.id = id;
        this.rider = rider;
        this.destinationLocation = destinationLocation;
        this.status = RideStatus.REQUESTED;
    }

    public String getId() {
        return id;
    }

    public Rider getRider() {
        return rider;
    }

    public Driver getDriver() {
        return driver;
    }

    public int getDestinationLocation() {
        return destinationLocation;
    }

    public RideStatus getStatus() {
        return status;
    }

    public FareReceipt getFareReceipt() {
        return fareReceipt;
    }

    public void assignDriver(Driver driver) {
        this.driver = driver;
        this.status = RideStatus.ASSIGNED;
    }

    public void completeRide(double fareAmount) {
        this.status = RideStatus.COMPLETED;
        this.fareReceipt = new FareReceipt(id, fareAmount);
        if (driver != null) {
            driver.setCurrentLocation(destinationLocation);
        }
    }

    public void cancelRide() {
        this.status = RideStatus.CANCELLED;
    }
}
