# Smart Parking Lot Backend

This project implements a backend design for a smart parking lot management system.
It includes automatic spot allocation, check-in/check-out tracking, fee calculation, and real-time availability updates.

## Features

- Vehicle entry and exit management
- Parking spot allocation by vehicle type and availability
- Fee calculation based on duration and vehicle size
- Concurrency-safe check-in/check-out operations
- Real-time availability reporting

## Project Structure

- `src/main/java/com/smartparking/app` - application entry point
- `src/main/java/com/smartparking/model` - domain models for vehicles, spots, and transactions
- `src/main/java/com/smartparking/service` - parking lot management service and concurrency logic
- `src/main/java/com/smartparking/policy` - fee calculation strategy
- `src/main/java/com/smartparking/exception` - domain exceptions
- `src/test/java/com/smartparking/service` - unit tests for allocation and fee logic

## Build and Run

Build the project:

```bash
mvn clean package
```

Run the simulation:

```bash
mvn exec:java -Dexec.mainClass="com.smartparking.app.ParkingLotApplication"
```

## Design Notes

The system uses a `ParkingLotManager` service with a thread-safe allocation algorithm.
It maintains separate spot pools per size and assigns the smallest compatible available spot for each vehicle.
Fee calculation is implemented with a `DurationBasedFeePolicy` that computes a charge based on hours parked.
