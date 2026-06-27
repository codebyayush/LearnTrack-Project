package com.smartparking.exception;

public class TransactionNotFoundException extends ParkingException {
    public TransactionNotFoundException(String licensePlate) {
        super("No active transaction found for vehicle: " + licensePlate);
    }
}
