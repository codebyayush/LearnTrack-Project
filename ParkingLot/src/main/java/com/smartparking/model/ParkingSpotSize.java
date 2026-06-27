package com.smartparking.model;

public enum ParkingSpotSize {
    MOTORCYCLE,
    CAR,
    BUS;

    public boolean canFit(VehicleType vehicleType) {
        return switch (this) {
            case MOTORCYCLE -> vehicleType == VehicleType.MOTORCYCLE;
            case CAR -> vehicleType == VehicleType.MOTORCYCLE || vehicleType == VehicleType.CAR;
            case BUS -> true;
        };
    }
}
