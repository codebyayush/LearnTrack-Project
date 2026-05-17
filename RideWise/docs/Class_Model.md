# Class Model

## Core Entities

- `Rider` - represents a rider with id, name, and location.
- `Driver` - represents a driver with id, name, location, availability, and active ride count.
- `Ride` - represents a ride with id, rider, driver, destination location, status, and fare receipt.
- `FareReceipt` - represents the calculated fare and timestamp for a completed ride.

## Services

- `RiderService` - register and lookup riders.
- `DriverService` - register drivers, update availability, list available drivers.
- `RideService` - request rides, assign drivers via strategy, complete rides, and calculate fare.

## Strategies

- `RideMatchingStrategy` - encapsulates driver selection.
- `FareStrategy` - encapsulates fare calculation.
