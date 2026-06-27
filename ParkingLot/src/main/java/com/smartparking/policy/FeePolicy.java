package com.smartparking.policy;

import com.smartparking.model.ParkingTransaction;

public interface FeePolicy {
    double calculateFee(ParkingTransaction transaction);
}
