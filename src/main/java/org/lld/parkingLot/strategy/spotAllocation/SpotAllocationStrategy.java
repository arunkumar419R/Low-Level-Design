package org.lld.parkingLot.strategy.spotAllocation;

import org.lld.parkingLot.core.ParkingFloor;
import org.lld.parkingLot.core.Vehicle;

import java.util.List;
import java.util.Optional;

public interface SpotAllocationStrategy {
    public Optional<Allocation> allocateSpot(List<ParkingFloor> floors, Vehicle vehicle);
}
