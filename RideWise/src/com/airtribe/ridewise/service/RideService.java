package com.airtribe.ridewise.service;

import com.airtribe.ridewise.exception.NoDriverAvailableException;
import com.airtribe.ridewise.model.Driver;
import com.airtribe.ridewise.model.Ride;
import com.airtribe.ridewise.model.RideStatus;
import com.airtribe.ridewise.model.Rider;
import com.airtribe.ridewise.strategy.FareStrategy;
import com.airtribe.ridewise.strategy.RideMatchingStrategy;
import com.airtribe.ridewise.util.IdGenerator;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class RideService {
    private RideMatchingStrategy rideMatchingStrategy;
    private FareStrategy fareStrategy;
    private final DriverService driverService;
    private final Map<String, Ride> rideById = new HashMap<>();

    public RideService(RideMatchingStrategy rideMatchingStrategy, FareStrategy fareStrategy, DriverService driverService) {
        this.rideMatchingStrategy = rideMatchingStrategy;
        this.fareStrategy = fareStrategy;
        this.driverService = driverService;
    }

    public Ride requestRide(Rider rider, int destinationLocation) {
        List<Driver> availableDrivers = driverService.getAvailableDrivers();
        Driver selectedDriver = rideMatchingStrategy.findDriver(rider, availableDrivers);
        if (selectedDriver == null) {
            throw new NoDriverAvailableException("Try again later.");
        }

        Ride ride = new Ride(IdGenerator.nextId(), rider, destinationLocation);
        ride.assignDriver(selectedDriver);
        selectedDriver.setAvailable(false);
        selectedDriver.incrementActiveRideCount();

        rideById.put(ride.getId(), ride);
        return ride;
    }

    public Ride completeRide(String rideId) {
        Ride ride = rideById.get(rideId);
        if (ride == null) {
            throw new IllegalArgumentException("Ride not found: " + rideId);
        }
        if (ride.getStatus() == RideStatus.COMPLETED || ride.getStatus() == RideStatus.CANCELLED) {
            return ride;
        }
        if (ride.getDriver() != null) {
            Driver driver = ride.getDriver();
            driver.setAvailable(true);
            driver.decrementActiveRideCount();
        }
        ride.completeRide(ride.getFareReceipt() != null ? ride.getFareReceipt().getAmount() : fareStrategy.calculateFare(ride));
        return ride;
    }

    public List<Ride> getAllRides() {
        return Collections.unmodifiableList(new ArrayList<>(rideById.values()));
    }

    public void setFareStrategy(FareStrategy fareStrategy) {
        this.fareStrategy = fareStrategy;
    }

    public void setRideMatchingStrategy(RideMatchingStrategy rideMatchingStrategy) {
        this.rideMatchingStrategy = rideMatchingStrategy;
    }
}
