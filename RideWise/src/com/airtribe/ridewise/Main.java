package com.airtribe.ridewise;

import com.airtribe.ridewise.exception.NoDriverAvailableException;
import com.airtribe.ridewise.model.Driver;
import com.airtribe.ridewise.model.Ride;
import com.airtribe.ridewise.model.Rider;
import com.airtribe.ridewise.service.DriverService;
import com.airtribe.ridewise.service.RideService;
import com.airtribe.ridewise.service.RiderService;
import com.airtribe.ridewise.strategy.DefaultFareStrategy;
import com.airtribe.ridewise.strategy.NearestDriverStrategy;
import com.airtribe.ridewise.strategy.PeakHourFareStrategy;

import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        RiderService riderService = new RiderService();
        DriverService driverService = new DriverService();
        RideService rideService = new RideService(
                new NearestDriverStrategy(),
                new DefaultFareStrategy(),
                driverService
        );

        PeakHourFareStrategy peakStrategy = new PeakHourFareStrategy();

        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            printMenu();
            String option = scanner.nextLine().trim();
            try {
                switch (option) {
                    case "1" -> addRider(scanner, riderService);
                    case "2" -> addDriver(scanner, driverService);
                    case "3" -> showAvailableDrivers(driverService);
                    case "4" -> requestRide(scanner, riderService, rideService, peakStrategy);
                    case "5" -> completeRide(scanner, rideService);
                    case "6" -> showRides(rideService);
                    case "7" -> running = false;
                    default -> System.out.println("Please choose a valid option.");
                }
            } catch (NoDriverAvailableException ex) {
                System.out.println("No driver available: " + ex.getMessage());
            } catch (Exception ex) {
                System.out.println("Error: " + ex.getMessage());
            }
            System.out.println();
        }

        System.out.println("Thanks for using RideWise.");
        scanner.close();
    }

    private static void printMenu() {
        System.out.println("=== RideWise Menu ===");
        System.out.println("1. Add Rider");
        System.out.println("2. Add Driver");
        System.out.println("3. View Available Drivers");
        System.out.println("4. Request Ride");
        System.out.println("5. Complete Ride");
        System.out.println("6. View Rides");
        System.out.println("7. Exit");
        System.out.print("Choose an option: ");
    }

    private static void addRider(Scanner scanner, RiderService riderService) {
        System.out.print("Enter rider name: ");
        String name = scanner.nextLine().trim();
        System.out.print("Enter rider location (numeric): ");
        int location = Integer.parseInt(scanner.nextLine().trim());
        Rider rider = riderService.registerRider(name, location);
        System.out.println("Registered rider: " + rider.getId());
    }

    private static void addDriver(Scanner scanner, DriverService driverService) {
        System.out.print("Enter driver name: ");
        String name = scanner.nextLine().trim();
        System.out.print("Enter driver location (numeric): ");
        int location = Integer.parseInt(scanner.nextLine().trim());
        Driver driver = driverService.registerDriver(name, location);
        System.out.println("Registered driver: " + driver.getId());
    }

    private static void showAvailableDrivers(DriverService driverService) {
        List<Driver> availableDrivers = driverService.getAvailableDrivers();
        if (availableDrivers.isEmpty()) {
            System.out.println("No available drivers.");
            return;
        }
        System.out.println("Available drivers:");
        availableDrivers.forEach(driver -> System.out.println("- " + driver.getId() + ": " + driver.getName() + " at " + driver.getCurrentLocation()));
    }

    private static void requestRide(Scanner scanner, RiderService riderService, RideService rideService, PeakHourFareStrategy peakStrategy) {
        System.out.print("Enter rider ID: ");
        String riderId = scanner.nextLine().trim();
        System.out.print("Enter destination location (numeric): ");
        int destination = Integer.parseInt(scanner.nextLine().trim());
        System.out.print("Is it peak hour? (yes/no): ");
        boolean isPeak = scanner.nextLine().trim().equalsIgnoreCase("yes");
        rideService.setFareStrategy(isPeak ? peakStrategy : new DefaultFareStrategy());
        Ride ride = rideService.requestRide(riderService.getRiderById(riderId), destination);
        System.out.println("Ride requested: " + ride.getId() + " assigned to " + ride.getDriver().getName());
        System.out.println("Current ride status: " + ride.getStatus());
    }

    private static void completeRide(Scanner scanner, RideService rideService) {
        System.out.print("Enter ride ID to complete: ");
        String rideId = scanner.nextLine().trim();
        Ride ride = rideService.completeRide(rideId);
        System.out.println("Ride completed: " + ride.getId() + ", status=" + ride.getStatus());
    }

    private static void showRides(RideService rideService) {
        List<Ride> rides = rideService.getAllRides();
        if (rides.isEmpty()) {
            System.out.println("No rides recorded.");
            return;
        }
        System.out.println("Ride history:");
        rides.forEach(ride -> System.out.println("- " + ride.getId() + ": " + ride.getRider().getName() + " -> " + ride.getDriver().getName() + " [" + ride.getStatus() + "] Fare=" + (ride.getFareReceipt() == null ? "N/A" : ride.getFareReceipt().getAmount())));
    }
}
