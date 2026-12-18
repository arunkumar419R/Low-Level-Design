package org.lld.parkingLot.core;

import lombok.Data;

import java.time.LocalDateTime;
import java.util.concurrent.atomic.AtomicInteger;

@Data
public class Ticket {
    private static final AtomicInteger counter = new AtomicInteger(0);
    private final String id = "T"+counter.incrementAndGet();
    private int floorNumber;
    private Vehicle vehicle;
    private LocalDateTime entryTime;
    private ParkingSpot parkingSpot;

    public Ticket(Vehicle vehicle, int floorNumber, ParkingSpot parkingSpot) {
        this.vehicle = vehicle;
        this.parkingSpot = parkingSpot;
        this.entryTime = LocalDateTime.now();
        this.floorNumber = floorNumber;
    }

}
