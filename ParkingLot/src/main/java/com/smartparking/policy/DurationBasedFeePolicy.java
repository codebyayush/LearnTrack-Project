package com.smartparking.policy;

import java.time.Duration;

import com.smartparking.model.ParkingTransaction;

public class DurationBasedFeePolicy implements FeePolicy {
    @Override
    public double calculateFee(ParkingTransaction transaction) {
        Duration duration = transaction.getDuration();
        long hours = Math.max(1, duration.toHours());
        return switch (transaction.getVehicleType()) {
            case MOTORCYCLE -> hours * 1.50;
            case CAR -> hours * 3.00;
            case BUS -> hours * 5.00;
        };
    }
}
