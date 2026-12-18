package org.lld.parkingLot.strategy.spotAllocation;

import org.lld.parkingLot.core.ParkingFloor;
import org.lld.parkingLot.core.ParkingSpot;
import org.lld.parkingLot.core.Vehicle;

import java.util.List;
import java.util.Optional;

public class FirstFitStrategy implements SpotAllocationStrategy {
    @Override
    public Optional<Allocation> allocateSpot(List<ParkingFloor> floors, Vehicle vehicle) {
        for (ParkingFloor parkingFloor : floors) {
            Optional<ParkingSpot> spot = parkingFloor.findParkingSpot(vehicle);
            if(spot.isPresent()){
                return Optional.of( new  Allocation(parkingFloor, spot.get()));
            }
        }
        return Optional.empty();
    }
}
