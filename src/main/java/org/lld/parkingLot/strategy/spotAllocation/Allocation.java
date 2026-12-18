package org.lld.parkingLot.strategy.spotAllocation;

import org.lld.parkingLot.core.ParkingFloor;
import org.lld.parkingLot.core.ParkingSpot;

public record Allocation(ParkingFloor floor, ParkingSpot spot) {
}
