package com.airtribe.ridewise.service;

import com.airtribe.ridewise.model.Rider;
import com.airtribe.ridewise.util.IdGenerator;

import java.util.HashMap;
import java.util.Map;

public class RiderService {
    private final Map<String, Rider> riderById = new HashMap<>();

    public Rider registerRider(String name, int location) {
        Rider rider = new Rider(IdGenerator.nextId(), name, location);
        riderById.put(rider.getId(), rider);
        return rider;
    }

    public Rider getRiderById(String riderId) {
        Rider rider = riderById.get(riderId);
        if (rider == null) {
            throw new IllegalArgumentException("Rider not found: " + riderId);
        }
        return rider;
    }
}
