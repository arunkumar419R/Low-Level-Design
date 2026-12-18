package org.lld.parkingLot.strategy.spotAllocation;

import org.lld.parkingLot.core.ParkingFloor;
import org.lld.parkingLot.core.Vehicle;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class LeastFilledStrategy implements SpotAllocationStrategy{

    @Override
    public Optional<Allocation> allocateSpot(List<ParkingFloor> floors, Vehicle vehicle) {
        return floors.stream().filter(f->f.findParkingSpot(vehicle).isPresent())
                .max(Comparator.comparingInt(ParkingFloor::freeSpotCount))
                .map(f-> new Allocation(f,f.findParkingSpot(vehicle).get()));
    }
}
