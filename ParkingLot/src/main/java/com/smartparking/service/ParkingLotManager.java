package com.smartparking.service;

import com.smartparking.exception.SpotNotAvailableException;
import com.smartparking.exception.TransactionNotFoundException;
import com.smartparking.model.*;
import com.smartparking.policy.FeePolicy;
import com.smartparking.policy.DurationBasedFeePolicy;

import java.time.Instant;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import java.util.stream.Collectors;

public class ParkingLotManager {
    private final Map<ParkingSpotSize, Deque<ParkingSpot>> availableSpots;
    private final ConcurrentMap<String, ParkingSpot> occupiedSpots;
    private final ConcurrentMap<String, ParkingTransaction> activeTransactions;
    private final ReadWriteLock lock;
    private final FeePolicy feePolicy;

    public ParkingLotManager(Map<VehicleType, Integer> spotCountsByType, int floors) {
        this.availableSpots = new EnumMap<>(ParkingSpotSize.class);
        this.occupiedSpots = new ConcurrentHashMap<>();
        this.activeTransactions = new ConcurrentHashMap<>();
        this.lock = new ReentrantReadWriteLock();
        this.feePolicy = new DurationBasedFeePolicy();
        initializeSpots(spotCountsByType, floors);
    }

    private void initializeSpots(Map<VehicleType, Integer> spotCountsByType, int floors) {
        for (ParkingSpotSize size : ParkingSpotSize.values()) {
            availableSpots.put(size, new ArrayDeque<>());
        }

        for (int floor = 1; floor <= floors; floor++) {
            for (Map.Entry<VehicleType, Integer> entry : spotCountsByType.entrySet()) {
                ParkingSpotSize spotSize = convertVehicleTypeToSpotSize(entry.getKey());
                for (int slot = 1; slot <= entry.getValue(); slot++) {
                    String spotId = floor + "-" + spotSize.name().charAt(0) + slot;
                    availableSpots.get(spotSize).addLast(new ParkingSpot(spotId, spotSize));
                }
            }
        }
    }

    public ParkingTransaction checkInVehicle(Vehicle vehicle) {
        Objects.requireNonNull(vehicle, "vehicle");
        lock.writeLock().lock();
        try {
            ParkingSpot spot = allocateSpot(vehicle.getType());
            spot.assign();
            occupiedSpots.put(spot.getId(), spot);
            ParkingTransaction transaction = new ParkingTransaction(vehicle.getLicensePlate(), vehicle.getType(), spot.getId(), Instant.now());
            activeTransactions.put(vehicle.getLicensePlate(), transaction);
            return transaction;
        } finally {
            lock.writeLock().unlock();
        }
    }

    public ParkingTransaction checkOutVehicle(String licensePlate) {
        Objects.requireNonNull(licensePlate, "licensePlate");
        lock.writeLock().lock();
        try {
            ParkingTransaction transaction = activeTransactions.remove(licensePlate);
            if (transaction == null) {
                throw new TransactionNotFoundException(licensePlate);
            }

            ParkingSpot spot = occupiedSpots.remove(transaction.getSpotId());
            if (spot != null) {
                spot.release();
                availableSpots.get(spot.getSize()).addLast(spot);
            }

            transaction.complete(Instant.now(), feePolicy.calculateFee(transaction));
            return transaction;
        } finally {
            lock.writeLock().unlock();
        }
    }

    private ParkingSpot allocateSpot(VehicleType vehicleType) {
        for (ParkingSpotSize candidate : preferredSpotSizes(vehicleType)) {
            Deque<ParkingSpot> spots = availableSpots.get(candidate);
            if (spots != null && !spots.isEmpty()) {
                return spots.removeFirst();
            }
        }
        throw new SpotNotAvailableException("No available spot for vehicle type: " + vehicleType);
    }

    private List<ParkingSpotSize> preferredSpotSizes(VehicleType vehicleType) {
        return switch (vehicleType) {
            case MOTORCYCLE -> List.of(ParkingSpotSize.MOTORCYCLE, ParkingSpotSize.CAR, ParkingSpotSize.BUS);
            case CAR -> List.of(ParkingSpotSize.CAR, ParkingSpotSize.BUS);
            case BUS -> List.of(ParkingSpotSize.BUS);
        };
    }

    private ParkingSpotSize convertVehicleTypeToSpotSize(VehicleType vehicleType) {
        return switch (vehicleType) {
            case MOTORCYCLE -> ParkingSpotSize.MOTORCYCLE;
            case CAR -> ParkingSpotSize.CAR;
            case BUS -> ParkingSpotSize.BUS;
        };
    }

    public Map<String, Integer> getAvailability() {
        lock.readLock().lock();
        try {
            return availableSpots.entrySet().stream()
                    .collect(Collectors.toMap(e -> e.getKey().name(), e -> e.getValue().size()));
        } finally {
            lock.readLock().unlock();
        }
    }
}
