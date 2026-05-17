package com.airtribe.ridewise.service;

import com.airtribe.ridewise.model.Driver;
import com.airtribe.ridewise.util.IdGenerator;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DriverService {
    private final Map<String, Driver> driverById = new HashMap<>();

    public Driver registerDriver(String name, int currentLocation) {
        Driver driver = new Driver(IdGenerator.nextId(), name, currentLocation);
        driverById.put(driver.getId(), driver);
        return driver;
    }

    public void updateAvailability(String driverId, boolean available) {
        Driver driver = driverById.get(driverId);
        if (driver == null) {
            throw new IllegalArgumentException("Driver not found: " + driverId);
        }
        driver.setAvailable(available);
    }

    public List<Driver> getAvailableDrivers() {
        List<Driver> availableDrivers = new ArrayList<>();
        for (Driver driver : driverById.values()) {
            if (driver.isAvailable()) {
                availableDrivers.add(driver);
            }
        }
        return Collections.unmodifiableList(availableDrivers);
    }

    public List<Driver> getAllDrivers() {
        return new ArrayList<>(driverById.values());
    }
}
