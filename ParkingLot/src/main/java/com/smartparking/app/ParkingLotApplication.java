package com.smartparking.app;

import java.util.Map;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

import com.smartparking.model.Vehicle;
import com.smartparking.model.VehicleType;
import com.smartparking.service.ParkingLotManager;

public class ParkingLotApplication {

    public static void main(String[] args) throws InterruptedException {
        ParkingLotManager parkingLot = new ParkingLotManager(Map.of(
                VehicleType.MOTORCYCLE, 10,
                VehicleType.CAR, 20,
                VehicleType.BUS, 5
        ), 3);

        System.out.println("=== Smart Parking Lot Simulation ===");
        System.out.println("Initial availability: " + parkingLot.getAvailability());

        var executor = Executors.newFixedThreadPool(4);

        executor.submit(() -> checkIn(parkingLot, new Vehicle("MC-101", VehicleType.MOTORCYCLE)));
        executor.submit(() -> checkIn(parkingLot, new Vehicle("CAR-202", VehicleType.CAR)));
        executor.submit(() -> checkIn(parkingLot, new Vehicle("BUS-303", VehicleType.BUS)));
        executor.submit(() -> checkOut(parkingLot, "CAR-202", 2));

        executor.shutdown();
        executor.awaitTermination(10, TimeUnit.SECONDS);

        System.out.println("Final availability: " + parkingLot.getAvailability());
    }

    private static void checkIn(ParkingLotManager parkingLot, Vehicle vehicle) {
        try {
            var transaction = parkingLot.checkInVehicle(vehicle);
            System.out.println("Checked in: " + transaction.getLicensePlate() + " -> " + transaction.getSpotId());
        } catch (Exception e) {
            System.err.println("Check-in failed for " + vehicle.getLicensePlate() + ": " + e.getMessage());
        }
    }

    private static void checkOut(ParkingLotManager parkingLot, String licensePlate, int hoursParked) {
        try {
            Thread.sleep(hoursParked * 100L);
            var transaction = parkingLot.checkOutVehicle(licensePlate);
            System.out.println("Checked out: " + transaction.getLicensePlate() + " fee=" + transaction.getFee());
        } catch (Exception e) {
            System.err.println("Check-out failed for " + licensePlate + ": " + e.getMessage());
        }
    }
}
