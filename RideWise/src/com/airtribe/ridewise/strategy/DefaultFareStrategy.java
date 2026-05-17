package com.airtribe.ridewise.strategy;

import com.airtribe.ridewise.model.Ride;

public class DefaultFareStrategy implements FareStrategy {
    private static final double BASE_FARE = 15.0;
    private static final double PER_KM_RATE = 8.0;

    @Override
    public double calculateFare(Ride ride) {
        int distance = Math.abs(ride.getDestinationLocation() - ride.getRider().getLocation());
        return BASE_FARE + (distance * PER_KM_RATE);
    }
}
